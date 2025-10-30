package com.nauru.vehicle.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import org.thymeleaf.context.Context;

import com.lowagie.text.DocumentException;
import com.nauru.vehicle.configuration.MediaPath;
import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.CustomPaymentInfo;
import com.nauru.vehicle.model.InsuranceMeta;
import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.LicenseInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.Settings;
import com.nauru.vehicle.model.User;
import com.nauru.vehicle.model.ownerDetails;
import com.nauru.vehicle.repository.InvoiceRepositoryPage;
import com.nauru.vehicle.repository.ownerDetailsRepository;
import com.nauru.vehicle.service.Adminservice;
import com.nauru.vehicle.service.ApplicationService;
import com.nauru.vehicle.service.GeneratePdfReport;
import com.nauru.vehicle.service.InsuranceService;
import com.nauru.vehicle.service.InvoiceService;
import com.nauru.vehicle.service.NumberToWordsConverter;
import com.nauru.vehicle.service.RentalEditService;
import com.nauru.vehicle.service.SearchService;
import com.nauru.vehicle.service.UserService;
import com.nauru.vehicle.service.UtilsService;

@Controller
public class InvoiceController {

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	InvoiceRepositoryPage InvoiceRepositoryPage;

	@Autowired
	private SearchService searchservice;

	@Autowired
	private GeneratePdfReport generatePdfReport;

	@Autowired
	private InvoiceService invoiceservice;

	@Autowired
	private InsuranceService insuranceservice;

	@Autowired
	private ApplicationService appservice;

	@Autowired
	ServletContext servletContext;

	@Autowired
	private UserService userService;

	@Autowired
	private ownerDetailsRepository ownerDetailsRepository;

	@Autowired
	private Adminservice adminservice;

	@Autowired
	UtilsService utilsService;

	@Autowired
	private RentalEditService rentalServe;

	@RequestMapping(value = "/application/invoice/list", method = RequestMethod.GET)
	public ModelAndView getAllInvoices(
			@PageableDefault(sort = "id", direction = Sort.Direction.DESC, size = 20) Pageable pageable,
			@RequestParam(value = "status", required = false, defaultValue = "10") int filterby) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView modelview = new ModelAndView();
		if (filterby == 10) {
			Page<InvoiceInfo> allinvoices = InvoiceRepositoryPage.findAll(pageable);
			modelview.addObject("allInvoices", allinvoices);
		} else {
			Page<InvoiceInfo> filter = InvoiceRepositoryPage.filterby(filterby, pageable);
			modelview.addObject("allInvoices", filter);

		}
		/*
		 * else if(filterby==2) { Page<InvoiceInfo>
		 * filter=InvoiceRepositoryPage.filterbyCancel(pageable);
		 * modelview.addObject("allInvoices", filter); }
		 */

		// List<InvoiceInfo> allinvoices = invoiceservice.getAllInvoices();
		// Collections.reverse(allinvoices);
		modelview.addObject("searchmodeOFF", "searchmodeOFF");
		modelview.addObject("userName", userName);
		modelview.addObject("filter", filterby);
		// modelview.addObject("allInvoices", allinvoices);
		modelview.setViewName("invoicing/ListInvoices");
		return modelview;
	}

	@RequestMapping(value = "/application/invoice/view/{id}", method = RequestMethod.GET)
	public ModelAndView getInvoiceView(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView modelview = new ModelAndView();
		InvoiceInfo invoiceInfo = invoiceservice.getInvoiceInfo(id);
		modelview.addObject("userName", userName);
		modelview.addObject("Invoice", invoiceInfo);
		modelview.setViewName("invoicing/viewInvoice");
		return modelview;

	}

	@RequestMapping(value = "/application/invoice/edit/{id}", method = RequestMethod.GET)
	public ModelAndView getInvoiceedit(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView modelview = new ModelAndView();
		InvoiceInfo invoiceInfo = invoiceservice.getInvoiceInfo(id);
		modelview.addObject("userName", userName);
		modelview.addObject("Invoice", invoiceInfo);
		modelview.setViewName("invoicing/editInvoice");
		return modelview;

	}

	@RequestMapping(value = "/application/invoice/edit", method = RequestMethod.POST)
	public ModelAndView getInvoiceedit(@Valid @ModelAttribute("Invoice") InvoiceInfo invoice,
			MultipartHttpServletRequest request, BindingResult result) throws ParseException {
		ModelAndView modelview = new ModelAndView();
		String type = invoice.getType();
		// --- invoice.setWriteDate(new Date());
		if (invoice.getReceiptNum().isEmpty() && invoice.getStatus() == 1) {
			result.rejectValue("receiptNum", "error.Invoice", "* Provide a Receipt Number");
		}

		if (result.hasErrors()) {
			modelview.addObject("Invoice", invoice);
			modelview.setViewName("invoicing/editInvoice");
		} else {
			MultipartFile multipartFile = request.getFile("file");
			String filename = multipartFile.getOriginalFilename();
			if (filename.length() > 0) {
				String webappRoot = servletContext.getRealPath("/resources/static/images/");
				String path = MediaPath.ReceiptPath;
				try {
					multipartFile.transferTo(new File(path + filename));
				} catch (IllegalStateException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				String name = multipartFile.getOriginalFilename();
				invoice.setReceipt(name);
			}

			// if(invoice.getStatus()==0) {
			// invoice.setReceiptNum(null);
			// }
			if (invoice.getType().equals("registration")) {
				if (invoice.getStatus() == 1) {
					List<AppMeta> allMeta = appservice.listByInvoiceId(invoice.getId().intValue());
					for (AppMeta appmeta : allMeta) {
						Date now = new Date();
						Date validupto = appservice.getEnddate();

						if (appmeta.getStatus() != 6 && appmeta.getIsInActive() == 0) {
							appmeta.setStatus(5);
							if (appmeta.getType().equals("newapplication") && appmeta.getType().equals("renewal")) {
								appmeta.setStartDate(now);
								appmeta.setEnddate(validupto);
							}

						}
						appservice.SaveApplicationMeta(appmeta);
					}
				}

				else if (invoice.getStatus() == 3) {
					List<AppMeta> allMeta = appservice.listByInvoiceId(invoice.getId().intValue());
					for (AppMeta appmeta : allMeta) {
						if (appmeta.getIsInActive() == 0) {
							appmeta.setStatus(5);

							appservice.SaveApplicationMeta(appmeta);
						}
					}
				}

				if (invoice.getStatus() == 2) {
					List<AppMeta> allMeta = appservice.listByInvoiceId(invoice.getId().intValue());
					for (AppMeta appmeta : allMeta) {
						invoice.setInvoiceLetter(null);
						appmeta.setInvoiceId(0);
						appmeta.getPaymentId().setInvoiceId(0);
						appmeta.getPaymentId().setInvoicenum(null);
						appmeta.setStatus(3);
						appservice.SaveApplicationMeta(appmeta);

					}
				}
			}
			// rental invoice Code....................>>!

			else if (invoice.getType().equals("rental")) {

				if (invoice.getStatus() == 1) {
					List<RentalInfo> rentals = appservice.listRenalInfoByInvoiceId(invoice);
					for (RentalInfo rental : rentals) {
						if (rental.getIsInActive() == 0 && rental.getStatus() != 6) {
							rental.setStatus(5);
							rental.setFee_paid(1);
							appservice.SaveApplicationRentalInfo(rental);
						}
					}
				} else if (invoice.getStatus() == 2) {
					List<RentalInfo> rentals = appservice.listRenalInfoByInvoiceId(invoice);
					for (RentalInfo rental : rentals) {
//				 invoice.setInvoiceLetter(null);
//				 rental.setInvoice(null);
//				 rental.setStatus(3);
//				 appservice.SaveApplicationRentalInfo(rental);
						Authentication auth = SecurityContextHolder.getContext().getAuthentication();
						User user = userService.findUserByEmail(auth.getName());
						// RentalInfo rental=appservice.ViewRental(appid);
						appservice.setRentalPermitInactiveInvoice(rental.getId(),
								user.getName() + " " + user.getLastName());
						if (rental.getIsrenewable() == 1) {
							RentalInfo latestapp = appservice.findLatestRentalPermit(rental.getRentalNumber());
							if (latestapp != null) {
								latestapp.setIsrenewable(1);
								latestapp.setIsTransferred(0);
								appservice.saveRental(latestapp);
							}
						}
					}
				} else if (invoice.getStatus() == 3) {
					List<RentalInfo> rentals = appservice.listRenalInfoByInvoiceId(invoice);
					for (RentalInfo rental : rentals) {
						if (rental.getIsInActive() == 0) {
							rental.setStatus(5);
							appservice.SaveApplicationRentalInfo(rental);
						}
					}
				}
			}
			invoiceservice.save(invoice);
			modelview.setViewName("redirect:/application/invoice/list");
		}
		return modelview;
	}

	@RequestMapping(value = "/application/invoice/submit", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> submitGeneratedInvoice(@RequestParam(value = "ids[]") Integer[] ids,
			@RequestParam String invoiceNum, @RequestParam String grandTotal, @RequestParam String invoiceLetter) {

		// Create and Save invoice
		Map<String, String> response = new HashMap<String, String>();

		List<InvoiceInfo> getinvoioce = invoiceservice.checkInvoiceDuplicates(invoiceNum);
		response.put("size", String.valueOf(getinvoioce.size()));

		if (getinvoioce.size() > 0) {
			response.put("status", "error");
			response.put("message", "Invoice Number-" + invoiceNum + " already exists");
		} else {

			int ownerid = 0;
			for (int i = 0; i < ids.length; i++) {
				AppMeta appmeta = appservice.getAppMetabyId(ids[i]);
				ownerid = appmeta.getOwnerId().getId();
			}
			InvoiceInfo invoice = new InvoiceInfo();
			invoice.setInvoiceNum(invoiceNum);
			invoice.setType("registration");
			invoice.setTotalAmount(Double.parseDouble(grandTotal));
			invoice.setInvoiceLetter(invoiceLetter);
			invoice.setOwnerDetails(ownerDetailsRepository.findOne(ownerid));
			Long invoiceId = invoiceservice.save(invoice);
			for (int i = 0; i < ids.length; i++) {
				AppMeta appmeta = appservice.getAppMetabyId(ids[i]);
				appmeta.setStatus(4);
				appmeta.getPaymentId().setInvoicenum(invoiceNum);
				appmeta.getPaymentId().setInvoiceId(invoiceId.intValue());
				appmeta.setInvoiceId(invoiceId.intValue());
				appservice.SaveApplicationMeta(appmeta);
				/*
				 * RegistrationMeta rMeta =
				 * registerservice.getRegistrationMetabyId((long)ids[i]); rMeta.setStatus(4);
				 * rMeta.setInvoiceId(invoiceId.intValue());
				 * rMeta.getPaymentId().setInvoicenum(invoiceNum);
				 * rMeta.getPaymentId().setInvoiceId(invoiceId.intValue());
				 * registerservice.SaveRegistrationMeta(rMeta);
				 */

			}
			Settings settings = adminservice.getsettings();
			settings.setInvoiceNumber(settings.getInvoiceNumber() + 1);
			adminservice.saveSettings(settings);
			response.put("status", "done");
		}
		return response;
	}

	@RequestMapping(value = "/application/generate/invoice", method = RequestMethod.GET)
	public ModelAndView generateInvoice() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.setViewName("invoicing/searchapplications");
		return mv;
	}

	@RequestMapping(value = "/application/generate/invoice", method = RequestMethod.POST)
	public ModelAndView genInvoice(@RequestParam String name) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		// if(rd1.equals("registration")){
		// List<RegistrationMeta> searchResults = searchservice.getOwnernameLike(name);
		List<AppMeta> searchResults = searchservice.searchbyOwnerName(name);
		if (searchResults.size() > 0) {
			mv.addObject("userName", userName);
			mv.addObject("applications", searchResults);
			mv.setViewName("invoicing/geninvoice");
		} else {
			mv.addObject("errorInvoice", "* No Invoice on this Name/Organization Name");
			mv.setViewName("invoicing/searchapplications");
		}
		return mv;
	}

	@RequestMapping(value = "/application/generate/invoice/searchresults", method = RequestMethod.GET)
	public ModelAndView invoiceSearchresults() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView mv = new ModelAndView();
		mv.addObject("userName", userName);
		mv.setViewName("invoicing/geninvoice");
		return mv;
	}

	@RequestMapping(value = "/application/prepare/invoice", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> prepareInvoiceTemplate(@RequestParam(value = "app_id[]") int[] app_id) {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		// List<InvoiceInfo> invoiceInfo = invoiceservice.getAllInvoices();
		Settings settings = adminservice.getsettings();
		Long totalInvoices = settings.getInvoiceNumber(); // =invoiceservice.getInvoiceCount(); count changes from db
		Long count = totalInvoices + 1;
		// int count = invoiceInfo.size() + 1;
		String counts = String.format("%04d", count);
		double total = 0;
		double otherFeeTotal = 0;
		String ownerName = null;
		String ownerAddress = "";
		String table_body = "";
		String row_registration = "";
		String row_otherFee = "";
		int rowCount = 0;
		// DateFormat dateFormat = new SimpleDateFormat("yy");
		// Date date = new Date();
		String invoiceYear = settings.getInvoiceYear();
		String inv_format = "DOT/VRID";

		SimpleDateFormat dt = new SimpleDateFormat("yyyy");
		Date date = null;
		try {
			date = dt.parse(invoiceYear);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		SimpleDateFormat dt1s = new SimpleDateFormat("yy");
//		Current Year--jeen
		String currentYearInYY = utilsService.getCurrrntFinancialYear();
//		--------------------Update Function-------------------
		rentalServe.updateSettings(currentYearInYY);
//		----------------------------------------------------
		String invoice_num_Year = inv_format + " " + dt1s.format(date) + "-" + counts;
		AppMeta appmeta = appservice.getAppMetabyId(app_id[0]);
		ownerName = appmeta.getOwnerId().getName();
		ownerAddress = appmeta.getOwnerId().getAddress();
		SimpleDateFormat dt1 = new SimpleDateFormat("dd-MMM-yyyy");
		Map<String, Object> invoiceContent = invoiceservice.prepareInvoiceContent(app_id);
		table_body = (String) invoiceContent.get("invoiceContent"); // +"<tr><td
		Map<String, String> response = new HashMap<String, String>();
		double totalAmount = (double) invoiceContent.get("TotalAmount");
		int total1 = (int) totalAmount;
		double total2 = (totalAmount - total1) * 100;
		String AmountinWords = NumberToWordsConverter.convert(total1);
		String AmountinWords1 = NumberToWordsConverter.convert((int) total2);
		String totalanountinWords = AmountinWords + " " + (totalAmount == 0.0 ? "" : "Dollars")
				+ (AmountinWords1.equals("") ? "" : " and " + AmountinWords1 + " Cents");
		String header = " <div class=\"content\">\n" + "  <div class='header'>            " + "        <header>\n" +

				"            <h5 style=\"margin-left:10px;\">\n" + "                <b>DEPARTMENT OF TRANSPORT</b>\n"
				+ "            <h5>\n" + "            <h5 style=\"margin-left:10px;\">\n"
				+ "                <b>VEHICLE REGISTRATION AND INSURANCE DIVISION</b>\n" + "            </h5>\n"
				+ "            <h5 style=\"margin-left:10px;\">\n" + "                <b>Republic of Nauru</b>\n"
				+ "            </h5>\n" + "        </header>\n" +

				"\n" +

				"        <img src=\"/images/preview_logo.png\" style=\"margin-left:10px;\" class=\"logo-img\">\n"
				+ "  </div>            " + "        <div class=\"row doc_header\">\n"
				+ "            <div class=\"col-md-8\">\n" + "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-2\" style=\"margin-left:10px;\">Customer </div><div class=\"col-md-1\"> :</div>\n"
				+ "                    <div class=\"col-md-3\">" + ownerName + "</div>\n" + "                </div>\n"
				+ "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-2\" style=\"margin-left:10px;\">Address </div>  <div class=\"col-md-1\"> :</div>\n"
				+ "                    <div class=\"col-md-3\">" + ownerAddress + "</div>\n"
				+ "                </div>\n" + "            </div>\n" + "            <div class=\"col-md-4\">\n"
				+ "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-4\">Invoice&nbsp:</div>\n"
				/*
				 * + "               <div class=\"col-md-1\"> :</div>\n"
				 */ + "                    <div class=\"col\" id=\"invno\">" + invoice_num_Year + "</div>\n"
				+ "                </div>\n" + "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-4\">Date&nbsp&nbsp&nbsp &nbsp:</div>\n"
				/*
				 * + "<div class=\"col-md-1\"> :</div>\n"
				 */ + "                    <div class=\"col\">" + dt1.format(new Date()) + "</div>\n"
				+ "                </div>\n" + "            </div>\n" + "        </div>\n" + "        <div>";

		String Tablehead = " <table class=\"table table-bordered \">\n"
				+ "                <thead style='border-top: 2px solid #000 !important;'>\n"
				+ "                    <tr>\n" + "                        <th width=\"15%\">SI No.</th>\n"
				+ "                        <th width=\"40%\">DESCRIPTION</th>\n"
				+ "                        <th>NO OF VEHICLES</th>\n"
				+ "                        <th>REGISTRATION FEES</th>\n"
				+ "                        <th width=\"20%\">TOTAL AMOUNT</th>\n" + "                    </tr>\n"
				+ "                </thead>\n"
				+ "                <tbody style='border-bottom: 2px solid #000 !important;'>";

		String Tablefooter = "</tbody style='border-top: 2px solid #000 !important;'><tr>\n"
				+ "                        <td colspan=\"4\">TOTAL BILLING</td>\n"
				+ "                        <td > </td>\n" + "                    </tr>\n" + "                    <tr>\n"
				+ "\n" + "                        <td class=\"lastTable\" colspan=\"4\">Amount in words:  <b>"
				+ totalanountinWords + (totalAmount == 0.0 ? "" : " Only") + "</b></td>\n"
				+ "                        <td id='grandTotal'>" + (double) invoiceContent.get("TotalAmount")
				+ "</td>\n" + "                    </tr>\n" + "                </tbody>\n" + "            </table>\n"
				+ "        </div>\n" + "";

		String footer = "        <div class=\"ftrForm\">\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Account Name</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">Department of Finance Treasury Operating Account(Nauru)</div>\n" + "            </div>\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">BSB Number</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">064 – 036</div>\n" + "            </div>\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Account Number</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">10192034</div>\n" + "            </div>\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\"> Bank Name</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">Commonwealth Bank of Australia</div>\n"
				+ "            </div>\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Swift Code</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">CTBAAU2S</div>\n"
//				+ "            </div>\n"

				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Bank Address</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">Ground Floor, Civic Centre Aiwo District Nauru</div>\n"
				
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Email</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">nauruvrid@gmail.com</div>\n" + "             </div>\n"

				+ "        </div><br></br><br></br>\n"
				+ "        <p style=\"margin-left:10px;\">Thanks for your support.</p>\n" + "\n"
				+ "        <h5  style=\"margin-left:60px;\" class=\"off\">ROAD TRANSPORT OFFICER</h5>\n" + "\n"
				+ "        <div class=\"ftr\">\n" + "\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-5\" style=\"margin-left:60px;\" class=\"off\">Invoice received by : "
				+ ownerName + "</div>\n" + "                <div class=\"col\"></div>\n" + "            </div>\n" + "\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-5\" style=\"margin-left:60px;\" class=\"off\">Date received in : "
				+ dt1.format(new Date()) + "</div>\n" + "                <div class=\"col\"></div>\n"
				+ "            </div>\n" + "\n" + "        </div>\n" + "    </div>";

		String html = header + Tablehead + table_body + Tablefooter + footer;

		response.put("invoice_table", html);
		response.put("ownerName", ownerName);
		// response.put("invoicenum", arg1)
		return response;

	}

	// Insurance Invoice Generation
	@RequestMapping(value = "/application/prepare/insuranceinvoice", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> prepareinsuInvoiceTemplate(
			@RequestParam(value = "app_id[]") int[] app_id) {

		List<InvoiceInfo> invoiceInfo = invoiceservice.getAllInvoices();
		int count = invoiceInfo.size() + 1;
		String counts = String.format("%04d", count);
		double total = 0;
		double amount = 0;
		String ownerName = null;
		String ownerAddress = "";
		String table_body = "";
		String row_registration = "";
		String row_otherFee = "";
		double otherFeeTotal = 0;
		int rowCount = 0;
		DateFormat dateFormat = new SimpleDateFormat("yy");
		Date date = new Date();
		String inv_format = "DOT/VRID";
		String policyNumber = inv_format + " " + dateFormat.format(date) + "-" + counts;

		SimpleDateFormat dt1 = new SimpleDateFormat("dd-MMM-yyyy");

		for (int i = 0; i < app_id.length; i++) {
			rowCount = i + 1;
			Long id = new Long(app_id[i]);
			InsuranceMeta insurance = insuranceservice.getInsuranceMetabyId(id);

			String description = insurance.getVehicleId().getVehicleModel()
					+ insurance.getVehicleId().getEngineNumber();
			amount = insurance.getPaymentId().getFees();

			double otherFee = insurance.getPaymentId().getTotalAmount();
			total = total + amount;
			otherFeeTotal = otherFeeTotal + otherFee;
			ownerName = insurance.getOwnerId().getName();
			ownerAddress = insurance.getOwnerId().getAddress();
		}
		double finalAmount = total + otherFeeTotal;
		Map<String, Object> invoiceContent = invoiceservice.prepareInsInvoiceContent(app_id);

		/*
		 * if(total > 0) { row_registration =
		 * "<tr><td rowspan=\\\"17\\\" style='border-bottom-color:#fff; '>"+
		 * dt1.format(new Date())
		 * +"</td><td> Insurance Premium</td><td>"+rowCount+"</td><td></td><td>"+total+
		 * "</td></tr>"; } if(otherFeeTotal > 0) { row_otherFee =
		 * "<tr><td style='border-bottom-color:#fff; '></td> <td>Other FEE</td><td></td><td></td><td>"
		 * +otherFeeTotal+"</td></tr>"; } table_body = row_registration+
		 * row_otherFee+"<tr><td style='border-bottom-color:#fff;'></td><td></td><td></td><td></td></tr><tr><td></td><td></td><td></td><td></td><td></td></tr>"
		 * ;
		 */ // table_body = "<tr><td rowspan=\"17\">"+ dt1.format(new Date()) +"</td><td>
			// Insurance
			// Premium</td><td>"+rowCount+"</td><td>"+amount+"</td><td>"+total+"</td></tr>
			// <tr><td></td><td></td><td></td><td></td></tr><tr><td></td><td></td><td></td><td></td></tr><tr><td></td><td></td><td></td><td></td></tr>";

		table_body = (String) invoiceContent.get("invoiceContent")
				+ "<tr><td></td><td></td><td></td><td></td></tr><tr><td></td><td></td><td></td><td></td><td></td></tr>";
		Map<String, String> response = new HashMap<String, String>();

		String header = " <div class=\"content\">\n" + "        <header>\n" + "            <h5>\n"
				+ "                <b>DEPARTMENT OF TRANSPORT</b>\n" + "            </h5>\n" + "            <h5>\n"
				+ "                <b>VEHICLE REGISTRATION AND INSURANCE DIVISION</b>\n" + "            </h5>\n"
				+ "            <h5>\n" + "                <b>Republic of Nauru</b>\n" + "            </h5>\n"
				+ "        </header>\n" + "\n" + "        <img src=\"/images/preview_logo.png\">\n"
				+ "        <div class=\"row doc_header\">\n" + "            <div class=\"col-md-8\">\n"
				+ "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-3\">Customer:</div>\n"
				+ "                    <div class=\"col\">" + ownerName + "</div>\n" + "                </div>\n"
				+ "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-3\">Address:</div>\n"
				+ "                    <div class=\"col\">" + ownerAddress + "</div>\n" + "                </div>\n"
				+ "            </div>\n" + "            <div class=\"col-md-4 \">\n"
				+ "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-4\">Invoice#:</div>\n"
				+ "                    <div class=\"col\" id=\"invno\">" + policyNumber + "</div>\n"
				+ "                </div>\n" + "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-4\">Date</div>\n" + "                    <div class=\"col\">"
				+ dt1.format(new Date()) + "</div>\n" + "                </div>\n" + "            </div>\n"
				+ "        </div>\n" + "        <div>";

		String Tablehead = " <table class=\"table table-bordered \">\n"
				+ "                <thead style='border-top: 2px solid #000 !important;'>\n"
				+ "                    <tr>\n" + "                        <th>Sl no.</th>\n" + // width=\"15%\"
				"                        <th width=\"40%\">DESCRIPTION</th>\n"
				+ "                        <th>NO OF VEHICLES</th>\n"
				+ "                        <th>INSURANCE PREMIUM</th>\n"
				+ "                        <th width=\"20%\">TOTAL AMOUNT</th>\n" + "                    </tr>\n"
				+ "                </thead>\n"
				+ "                <tbody style='border-bottom: 2px solid #000 !important;'>";

		String Tablefooter = "</tbody style='border-bottom: 2px solid #000 !important;'><tr>\n"
				+ "                        <td colspan=\"4\">TOTAL BILLING</td>\n"
				+ "                        <td ></td>\n" + "                    </tr>\n" + "                    <tr>\n"
				+ "\n" + "                        <td class=\"lastTable\" colspan=\"4\">Amount in words:</td>\n"
				+ "                        <td id='grandTotal'>" + (double) invoiceContent.get("TotalAmount")
				+ "</td>\n" + "                    </tr>\n" +

				"            </table>\n" + "        </div>\n" + "";

		String footer = "        <div class=\"ftrForm\">\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-2\">Account Name</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">Department of Finance Treasury Operating Account(Nauru)</div>\n" + "            </div>\n"
				+ "            <div class=\"row\">\n" + "                <div class=\"col-md-2\">BSB Number</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">064 – 036</div>\n" + "            </div>\n"
				+ "            <div class=\"row\">\n" + "                <div class=\"col-md-2\">Account Number</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">101920234</div>\n" + "            </div>\n"
				+ "            <div class=\"row\">\n" + "                <div class=\"col-md-2\"> Bank Name</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">Commonwealth Bank of Australia</div>\n"
				+ "            </div>\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-2\">Swift Code</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">CTBAAU2S</div>\n"
//				+ "            </div>\n"

				+ "                <div class=\"col-md-2\">Bank Address</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">Ground Floor, Civic Centre Aiwo District Nauru</div>\n" 
				
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Email</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">nauruvrid@gmail.com</div>\n" + "            </div>\n"

				+ "        </div>\n <br></br>" + "        <p>Thanks for your support.</p>\n" + "\n"
				+ "        <h5 class=\"pb-3\">ROAD TRANSPORT OFFICER</h5>\n" + "\n" + "        <div class=\"ftr\">\n"
				+ "\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-5\">Invoice received by :</div>\n"
				+ "                <div class=\"col\"></div>\n" + "            </div>\n" + "\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-5\">Date received in :</div>\n"
				+ "                <div class=\"col\"></div>\n" + "            </div>\n" + "\n" + "        </div>\n"
				+ "    </div>";

		String html = header + Tablehead + table_body + Tablefooter + footer;

		response.put("invoice_table", html);
		response.put("ownerName", ownerName);
		return response;

	}

	@RequestMapping(value = "/application/insuranceinvoice/submit", method = RequestMethod.POST)
	public @ResponseBody String submitInsuGeneratedInvoice(@RequestParam(value = "ids[]") Integer[] ids,
			@RequestParam String invoiceNum, @RequestParam String grandTotal, @RequestParam String invoiceLetter) {

		// Create and Save invoice
		InvoiceInfo invoice = new InvoiceInfo();
		invoice.setInvoiceNum(invoiceNum);
		invoice.setTotalAmount(Double.parseDouble(grandTotal));
		invoice.setInvoiceLetter(invoiceLetter);
		invoice.setType("insurance");
		Long invoiceId = invoiceservice.save(invoice);
		for (int i = 0; i < ids.length; i++) {

			InsuranceMeta insuranceMeta = insuranceservice.getInsuranceMetabyId((long) ids[i]);
			insuranceMeta.setStatus(4);
			insuranceMeta.setInvoiceId(invoiceId.intValue());
			insuranceMeta.getPaymentId().setInvoicenum(invoiceNum);
			insuranceMeta.getPaymentId().setInvoiceId(invoiceId.intValue());
			insuranceservice.updateInsurance(insuranceMeta);

		}
		return "ok";
	}

	@RequestMapping(value = "/check/invoiceNumExists", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> isInvoiceNumberExists(@RequestParam String invoicenum) {
		Map<String, String> response = new HashMap<String, String>();
		// response.put("plateNumber", json.get("plateNumber"));

		List<InvoiceInfo> getinvoioce = invoiceservice.checkInvoiceDuplicates(invoicenum);
		// int vehicleCount = appservice.checkvehiclecount(json.get("vinNumber"),
		// json.get("chasisNumber"), json.get("engineNumber"));
		response.put("size", String.valueOf(getinvoioce.size()));

		if (getinvoioce.size() > 0) {

			response.put("message", "Invoice Number-" + invoicenum + " already exists");
		}
		return response;
	}

	@RequestMapping(value = "/invoicesearch", method = RequestMethod.POST)
	public ModelAndView InvoiceSearch(@RequestParam("searchValue") String searchvalue,
			@RequestParam("filterBy") String filterby) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView modelview = new ModelAndView();
		List<InvoiceInfo> searchinvoices = null;
		if (filterby.equals("invoicenum")) {

			searchinvoices = invoiceservice.SearchInvoice(searchvalue);
		}

		else if (filterby.equals("name")) {
			searchinvoices = invoiceservice.SearchbyOwner(searchvalue);
		}

		// List<InvoiceInfo> allinvoices = invoiceservice.getAllInvoices();
		// Collections.reverse(allinvoices);
		if (searchinvoices.isEmpty()) {
			modelview.addObject("searchfailed", "No Records Found");
		}
		modelview.addObject("searchON", "searchON");
		modelview.addObject("userName", userName);
		modelview.addObject("allInvoices", searchinvoices);
		modelview.setViewName("invoicing/ListInvoices");
		return modelview;
	}

//	***************************************jeen*******************
	/*
	 * @RequestMapping(value = "/invoicePdf/generations", method =
	 * RequestMethod.POST) // @RequestMapping(value = "/invoicePdf/generations",
	 * method = RequestMethod.POST)
	 * 
	 * public @ResponseBody Map<String, String> generateModelAndView(@RequestParam
	 * Map<String, String> json) {
	 * Map<String, String> response = new HashMap<String, String>(); String
	 * TemplateName = json.get("templateName"); String new_content =
	 * json.get("content");
	 * 
	 * 
	 * 
	 * 
	 *  new_content =
	 * new_content.replaceAll("(<img.*?>)", "$1</img>").replaceAll("(<input.*?>)",
	 * "$1</input>"); new_content = new_content.replaceAll("<br>", "<br></br>");
	 * 
	 * json.put("content", new_content);
	 * 
	 * String fileName = ""; try {
	 * 
	 * if (!TemplateName.equals("rentalPermitTemplate")) {
	 *  fileName =
	 * generatePdfReport.GeneratePdf(TemplateName, json); } else {
	 * System.out.println(" else condition"); json.put("filename", "RentalPermit");
	 * json.put("mode", "print");
	 * 
	 * fileName = generatePdfReport.GenerateRentalPdf(TemplateName, json); }
	 * 
	 * } catch (Exception e) { // TODO Auto-generated catch block
	 * e.printStackTrace(); }
	 * 
	 * if (fileName != "") { response.put("status", "success");
	 * response.put("message", "Created successfully"); response.put("fileName",
	 * fileName); response.put("location", "/media/"); }
	 * 
	 * ModelAndView mv = new ModelAndView(); return response;
	 * 
	 * }
	 * 
	 */

	@RequestMapping(value = "/invoicePdf/generation", method = RequestMethod.POST)
	public ResponseEntity InvoiceSearchWordReport2(final HttpServletResponse response,
			@RequestParam("btn_value") String id, @RequestParam Map<String, String> json) throws Exception {

		Context ctx = new Context();
		ResponseEntity<byte[]> responses = null;
		Map<String, String> datas = new HashMap<>();
		File fileName = null;

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		String templateName = "invoiceTemplate";
		long ids = Long.parseLong(id);
		InvoiceInfo invoiceInfo = invoiceservice.getInvoiceInfo(ids);
		datas.put("content", invoiceInfo.getInvoiceLetter());
		String TemplateName = templateName;
		String new_content = datas.get("content");
		new_content = new_content.replaceAll("(<img.*?>)", "$1</img>").replaceAll("(<input.*?>)", "$1</input>");
		new_content = new_content.replaceAll("<br>", "<br></br>");
		datas.put("id", id);
		datas.put("content", new_content);
		String fileNames = generatePdfReport.GenerateRentalPdf(templateName, datas);
		File outputFile = new File(MediaPath.PDfPath + fileNames);
		System.out.println("FileName::" + outputFile.getPath() + "-------" + fileNames);
		byte[] dataz = Files.readAllBytes(outputFile.toPath());
		HttpHeaders header = new HttpHeaders();
//	   header.setContentType(new MediaType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
		header.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Invoice_Unpaid.pdf");
		header.setCacheControl("must-revalidate, post-check=0, pre-check=0");
		responses = new ResponseEntity<>(dataz, header, HttpStatus.OK);

		return responses;
	}

	@RequestMapping(value = "/ownerNamePdf", method = RequestMethod.GET)
	@ResponseBody
	public List<ownerDetails> getPdfSerchValue(@RequestParam(value = "key") String searchvalue) {
		List<ownerDetails> searchinvoices = invoiceservice.getUserName(searchvalue);
		HashSet<ownerDetails> hSetNumbers = new HashSet(searchinvoices);
		List<ownerDetails> owner = new ArrayList<>();
		owner.addAll(hSetNumbers);
		ModelAndView mv = new ModelAndView();
		return owner;

	}

	@RequestMapping(value = "/ownerNameInvoice", method = RequestMethod.GET)
	@ResponseBody
	public List<ownerDetails> getownersInvoice(@RequestParam(value = "key") String searchvalue) {
		List<ownerDetails> searchinvoices = invoiceservice.getUserNameInvoice(searchvalue);
		HashSet<ownerDetails> hSetNumbers = new HashSet(searchinvoices);
		List<ownerDetails> owner = new ArrayList<>();
		owner.addAll(hSetNumbers);
		ModelAndView mv = new ModelAndView();
		return owner;

	}

	@RequestMapping(value = "/invoicesearchWordReport", method = RequestMethod.GET)
	public String InvoiceSearchWordReportView() {
		return "report/unpaidInvoiceWord";
	}

//	===============================================================

	@RequestMapping(value = "/invoicesearchWordReports", method = RequestMethod.GET)
	@ResponseBody
	public Map<String, Object> InvoiceSearchWordReport(@RequestParam("type") String type,
			@RequestParam("searchData") String searchvalue) {
//		ModelAndView modelview = new ModelAndView();
		Map<String, Object> response = new HashMap<>();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		List<InvoiceInfo> info = new ArrayList<InvoiceInfo>();
		List<InvoiceInfo> infoObj = null;
		List<InvoiceInfo> searchinvoices = null;
		searchinvoices = invoiceservice.SearchbyOwner(searchvalue);
		if (searchinvoices.size() <= 0) {
			response.put("status", "1");
			return response;
		}
		InvoiceInfo invoiceInfo = null;
		List<String> infoFiltter = null;

		if (type.equals("1")) {
			for (InvoiceInfo data : searchinvoices) {
				invoiceInfo = invoiceservice.getInvoiceInfo(data.getId());
				if (invoiceInfo.getType().equals("registration")) {
					if (invoiceInfo.getStatus() == 0) {
						info.add(invoiceInfo);
					} else if (invoiceInfo.getStatus() == 3) {
						response.put("status", "credit");
						return response;
					} else if (invoiceInfo.getStatus() == 1) {
						response.put("status", "paid");
						return response;
					} else {
						response.put("status", "cancel");
						return response;
					}
				} else if (invoiceInfo.getType().equals("rental")) {
					response.put("status", "regError");
					return response;
				}
			}
			if (info.size() <= 0) {
				response.put("status", "1");
			}

		} else if (type.equals("0")) {
			for (InvoiceInfo data : searchinvoices) {
				invoiceInfo = invoiceservice.getInvoiceInfo(data.getId());
				if (invoiceInfo.getType().equals("rental")) {
					if (invoiceInfo.getStatus() == 0) {
						info.add(invoiceInfo);
					} else if (invoiceInfo.getStatus() == 3) {
						response.put("status", "credit");
						return response;
					} else if (invoiceInfo.getStatus() == 1) {
						response.put("status", "paid");
						return response;
					}
				} else if (invoiceInfo.getType().equals("registration")) {
					response.put("status", "rentalError");
					return response;
				}
			}
			if (info.size() <= 0) {
				response.put("status", "1");
			}
		}
		String strObj = null;
		List<String> invoiceId = new ArrayList<String>();
		for (InvoiceInfo invoiceObj : info) {
			invoiceId.add(String.valueOf(invoiceObj.getId()));
			invoiceId.add(invoiceObj.getInvoiceLetter());
			strObj = invoiceObj.getInvoiceLetter();
		}

		response.put("status", "2");
		response.put("letter", info);
		response.put("id", invoiceId);
		return response;
	}

	/* 11.05.2022--------------- */
	@RequestMapping(value = "/invoicesearchWordReportss", method = RequestMethod.POST)
	public ModelAndView InvoiceSearchWordReports(@RequestParam("type") String type,
			@RequestParam("searchData") String searchvalue) throws DocumentException {
		ModelAndView modelview = new ModelAndView();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		List<InvoiceInfo> info = new ArrayList<InvoiceInfo>();
		List<InvoiceInfo> searchinvoices = null;
		searchinvoices = invoiceservice.SearchbyOwner(searchvalue);
		InvoiceInfo invoiceInfo = null;
		if (type.equals("1")) {
			for (InvoiceInfo data : searchinvoices) {
				invoiceInfo = invoiceservice.getInvoiceInfo(data.getId());
				if (invoiceInfo.getType().equals("registration")) {
					if (invoiceInfo.getStatus() == 0) {
						info.add(invoiceInfo);
					} else {
					}
				} else {
				}
			}
		} else if (type.equals("0")) {
			for (InvoiceInfo data : searchinvoices) {
				invoiceInfo = invoiceservice.getInvoiceInfo(data.getId());
				if (invoiceInfo.getType().equals("rental")) {
					if (invoiceInfo.getStatus() == 0) {
						info.add(invoiceInfo);
					} else {
					}
				} else {
				}
			}
		}
		String strObj = null;
		for (InvoiceInfo invoiceObj : info) {
			strObj = invoiceObj.getInvoiceLetter();
		}
		modelview.addObject("userName", userName);
		modelview.addObject("Invoice", info);
		modelview.setViewName("report/unpaidInvoiceWord2");
		return modelview;
	}

	/**
	 * first developed code (MODELANDVIEW)
	 * 
	 * @RequestMapping(value = "/invoicesearchWordReport", method =
	 *                       RequestMethod.POST) public ModelAndView
	 *                       InvoiceSearchWordReport(@RequestParam("type") String
	 *                       type, @RequestParam("searchData") String searchvalue)
	 *                       throws DocumentException { System.out.println("Search
	 *                       Value--"+searchvalue+"--type---"+type);
	 *                       System.out.println("invoicesearchWordReport");
	 *                       ModelAndView modelview = new ModelAndView();
	 * 
	 *                       // ResponseEntity<byte[]> responses =null; // File
	 *                       fileName = null;
	 * 
	 *                       System.out.println("Type;:::" + type); Authentication
	 *                       auth =
	 *                       SecurityContextHolder.getContext().getAuthentication();
	 *                       System.out.println("USER NAME::" + auth.getName());
	 *                       User user =
	 *                       userService.findUserByEmail(auth.getName());
	 *                       System.out.println(" Name by email:::" +
	 *                       user.getName()); System.out.println(" ID of user:::" +
	 *                       user.getId()); Long uid = user.getId(); String userName
	 *                       = user.getName() + " " + user.getLastName();
	 * 
	 *                       List<InvoiceInfo> info = new ArrayList<InvoiceInfo>();
	 *                       List<InvoiceInfo> infoObj = null; List<InvoiceInfo>
	 *                       searchinvoices = null;
	 * 
	 *                       searchinvoices =
	 *                       invoiceservice.SearchbyOwner(searchvalue);
	 * 
	 *                       // if (searchvalue.isEmpty()) { //
	 *                       modelview.addObject("searchfailed", "Please Enter Owner
	 *                       Name"); // } else if (searchinvoices.isEmpty()) { //
	 *                       modelview.addObject("searchvalue", "No Records Found");
	 *                       // }
	 * 
	 *                       System.out.println("Search Value--->>"+searchinvoices);
	 * 
	 *                       InvoiceInfo invoiceInfo = null; List<String>
	 *                       infoFiltter = null;
	 * 
	 *                       if (type.equals("1")) { for (InvoiceInfo data :
	 *                       searchinvoices) { // info.add(invoiceInfo); invoiceInfo
	 *                       = invoiceservice.getInvoiceInfo(data.getId()); if
	 *                       (invoiceInfo.getType().equals("registration")) { if
	 *                       (invoiceInfo.getStatus() == 0) {
	 *                       System.out.println("Ststus--"+invoiceInfo.getStatus());
	 *                       info.add(invoiceInfo); // infoFiltter=
	 *                       info.stream().map(p->p.getInvoiceLetter()).collect(Collectors.toList());
	 *                       } else { // modelview.addObject("searchvalue",
	 *                       "paid1"); System.out.println("infoFiltter::Else11"); }
	 *                       } else { modelview.addObject("status", "username"); //
	 *                       modelview.addObject("searchvalue", "Rental Type"); } }
	 * 
	 *                       } else if (type.equals("0")) {
	 * 
	 *                       System.out.println("rental Type"); for (InvoiceInfo
	 *                       data : searchinvoices) { // info.add(invoiceInfo);
	 *                       invoiceInfo =
	 *                       invoiceservice.getInvoiceInfo(data.getId()); if
	 *                       (invoiceInfo.getType().equals("rental")) { if
	 *                       (invoiceInfo.getStatus() == 0) {
	 *                       System.out.println("Ststus-1111-"+invoiceInfo.getStatus());
	 *                       info.add(invoiceInfo); // infoFiltter=
	 *                       info.stream().map(p->p.getInvoiceLetter()).collect(Collectors.toList());
	 *                       } else { // modelview.addObject("searchvalue", "Paid");
	 *                       System.out.println("infoFiltter::Else0000"); } } else {
	 *                       modelview.addObject("searchvalue", "Registration
	 *                       Type"); } } } String strObj = null; for (InvoiceInfo
	 *                       invoiceObj : info) {
	 * 
	 *                       strObj = invoiceObj.getInvoiceLetter();
	 * 
	 *                       } System.out.println("info--------"+strObj); //
	 *                       modelview.addObject("searchON", "searchON");
	 *                       modelview.addObject("userName", userName);
	 *                       modelview.addObject("Invoice", info); //
	 *                       modelview.addObject("allInvoices", searchinvoices);
	 *                       modelview.setViewName("report/unpaidInvoiceWord2");
	 *                       return modelview; }
	 * 
	 *                       /
	 *                       //==========================================================
	 * 
	 *                       /*@RequestMapping(value = "/invoicesearchWordReport",
	 *                       method = RequestMethod.POST) public ModelAndView
	 *                       InvoiceSearchWordReport(final HttpServletResponse
	 *                       response,@RequestParam("searchValue") String
	 *                       searchvalue,@RequestParam(required=false,name="type")
	 *                       String type) throws DocumentException {
	 *                       System.out.println("invoicesearchWordReport");
	 *                       ModelAndView modelview = new ModelAndView();
	 * 
	 *                       // ResponseEntity<byte[]> responses =null; // File
	 *                       fileName = null;
	 * 
	 *                       System.out.println("Type;:::" + type); Authentication
	 *                       auth =
	 *                       SecurityContextHolder.getContext().getAuthentication();
	 *                       System.out.println("USER NAME::" + auth.getName());
	 *                       User user =
	 *                       userService.findUserByEmail(auth.getName());
	 *                       System.out.println(" Name by email:::" +
	 *                       user.getName()); System.out.println(" ID of user:::" +
	 *                       user.getId()); Long uid = user.getId(); String userName
	 *                       = user.getName() + " " + user.getLastName();
	 * 
	 *                       List<InvoiceInfo> info = new ArrayList<InvoiceInfo>();
	 *                       List<InvoiceInfo> infoObj = null; List<InvoiceInfo>
	 *                       searchinvoices = null;
	 * 
	 *                       searchinvoices =
	 *                       invoiceservice.SearchbyOwner(searchvalue); if
	 *                       (searchvalue.isEmpty()) {
	 *                       modelview.addObject("searchfailed", "Please Enter Owner
	 *                       Name"); } else if (searchinvoices.isEmpty()) {
	 *                       modelview.addObject("searchvalue", "No Records Found");
	 *                       }
	 * 
	 *                       InvoiceInfo invoiceInfo = null; List<String>
	 *                       infoFiltter = null;
	 * 
	 *                       if (type.equals("1")) { for (InvoiceInfo data :
	 *                       searchinvoices) { // info.add(invoiceInfo); invoiceInfo
	 *                       = invoiceservice.getInvoiceInfo(data.getId()); if
	 *                       (invoiceInfo.getType().equals("registration")) { if
	 *                       (invoiceInfo.getStatus() == 0) { info.add(invoiceInfo);
	 *                       // infoFiltter=
	 *                       info.stream().map(p->p.getInvoiceLetter()).collect(Collectors.toList());
	 *                       } else { // modelview.addObject("searchvalue",
	 *                       "paid1"); System.out.println("infoFiltter::Else11"); }
	 *                       } else { modelview.addObject("searchvalue", "Rental
	 *                       Type"); } }
	 * 
	 *                       } else if (type.equals("0")) {
	 * 
	 *                       System.out.println("rental Type"); for (InvoiceInfo
	 *                       data : searchinvoices) { // info.add(invoiceInfo);
	 * 
	 *                       invoiceInfo =
	 *                       invoiceservice.getInvoiceInfo(data.getId()); if
	 *                       (invoiceInfo.getType().equals("rental")) { if
	 *                       (invoiceInfo.getStatus() == 1) { info.add(invoiceInfo);
	 *                       // infoFiltter=
	 *                       info.stream().map(p->p.getInvoiceLetter()).collect(Collectors.toList());
	 *                       } else { // modelview.addObject("searchvalue", "Paid");
	 *                       System.out.println("infoFiltter::Else0000"); } } else {
	 *                       modelview.addObject("searchvalue", "Registration
	 *                       Type");
	 * 
	 *                       }
	 * 
	 *                       }
	 * 
	 *                       }
	 * 
	 *                       String strObj = null; for (InvoiceInfo invoiceObj :
	 *                       info) {
	 * 
	 *                       strObj = invoiceObj.getInvoiceLetter();
	 * 
	 *                       } // ------------------word
	 *                       File------------------------------- //
	 *                       System.out.println("InvoiceDataId:;;;;:::"+strObj); //
	 *                       try { // System.out.println("String Data::::"+strObj);
	 *                       // fileName = File.createTempFile("arun",".pdf"); //
	 *                       FileOutputStream fos = new FileOutputStream(fileName);
	 *                       // // Document doc = new Document(); // // PdfWriter
	 *                       writer = PdfWriter.getInstance(doc, fos); // // // //
	 *                       doc.open(); //// doc.add(new Paragraph(strObj)); // //
	 *                       HTMLWorker htmlWorker = new HTMLWorker(doc); //
	 *                       htmlWorker.parse(new StringReader(strObj)); ////
	 *                       writer.close(); // doc.close(); // //closes the output
	 *                       stream // fos.close();
	 * 
	 *                       // byte[] data = Files.readAllBytes(fileName.toPath());
	 *                       // HttpHeaders header = new HttpHeaders(); ////
	 *                       header.setContentType(new MediaType("application",
	 *                       "vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
	 *                       // header.set(HttpHeaders.CONTENT_DISPOSITION,
	 *                       "attachment; filename=Monthly_Report.pdf"); //
	 *                       header.setCacheControl("must-revalidate, post-check=0,
	 *                       pre-check=0"); // responses = new
	 *                       ResponseEntity<>(data,header, HttpStatus.OK); //
	 *                       System.out.println(fileName.getPath()+"haiii....Done");
	 *                       // // } catch (IOException e) { // // TODO
	 *                       Auto-generated catch block // e.printStackTrace(); // }
	 * 
	 *                       //
	 *                       -------------------------------------------------------------
	 * 
	 *                       // modelview.addObject("searchON", "searchON");
	 *                       modelview.addObject("userName", userName);
	 *                       modelview.addObject("Invoice", info); //
	 *                       modelview.addObject("allInvoices", searchinvoices);
	 *                       modelview.setViewName("report/unpaidInvoiceWord");
	 *                       return modelview; }
	 * 
	 * 
	 */

//**********************************************************************
	@RequestMapping(value = "/application/invoice/CustomInvoice", method = RequestMethod.GET)
	public ModelAndView getCustomInvoiceView() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView modelview = new ModelAndView();
		modelview.addObject("userName", userName);
		modelview.addObject("invoice", new InvoiceInfo());
		// modelview.addObject("userName", userName);
		// modelview.addObject("Invoice", invoiceInfo);
		modelview.setViewName("invoicing/customInvoice");
		return modelview;

	}

	@RequestMapping(value = "/application/invoice/CustomInvoice", method = RequestMethod.POST)
	public ModelAndView getCustomInvoiceViewSubmit() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		User user = userService.findUserByEmail(auth.getName());
		Long uid = user.getId();
		String userName = user.getName() + " " + user.getLastName();
		ModelAndView modelview = new ModelAndView();
		// modelview.addObject("userName", userName);
		// modelview.addObject("Invoice", invoiceInfo);
		modelview.setViewName("invoicing/customInvoice");
		return modelview;

	}

//--------jeen
	@RequestMapping(value = "/invoice/license", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> license(@RequestBody LicenseInfo licenseInfo) {
		System.out.println("");
		Map<String, String> response = new HashMap<String, String>();
		String name = licenseInfo.getName();
		String data = " <div class=\"content\">\n" + "  <div class='header'>            " + "        <header>\n" +

				"            <h5 style=\"margin-left:10px;\">\n" + "                <b></b>\n" + "            <h5>\n"
				+ "            <h5 style=\"margin-left:10px;\">\n" + "                <b></b>\n" + "            </h5>\n"
				+ "            <h5 style=\"margin-left:10px;\">\n" + "                <b></b>\n" + "            </h5>\n"
				+ "        </header>\n" +

				"\n" +

				"        <img src=\"/images/learner.png\" style=\"margin-top: 6%;margin-left:344px;width: 14%;height: 2%;\" class=\"logo-img\">\n"
				+ "  </div>            " + "        <div class=\"row doc_header\">\n"
				+ "            <div class=\"col-md-8\" style='margin-left: 39%;'>\n" + "      "
				+ "          <div class=\"row\">\n"
				+ "                    <div class=\"col-md-2\" style=\"margin-left: 34px;width: 63.666667%;margin-top: -3%;font-style: oblique;\n"
				+ "        font-size: 85%;    color: rgb(52 52 82);\">Republic of Nauru </div>"
				+ "                </div>\n" + "           " + "			     <div class=\"row\">\n"
				+ "                    <div class=\"col-md-2\" style=\"    color: rgb(52 52 82);;margin-bottom: 3%;margin-left:-43px;width: 63.666667%;font-family: ff3;\n"
				+ "    line-height: 1.383301;\n" + "    font-style: normal;\n" + "    font-weight: normal;\n"
				+ "    visibility: visible;\">REGISTRAR OF MOTOR VEHICLES </div> " + "                </div>\n"
				+ "          " + "          <div class=\"row\">\n"
				+ "                    <div class=\"cols-mds-2s\" style=\"margin-left: 17px;width: 63.666667%;\n"
				+ "    line-height: 0.975098;\n" + "    font-style: normal;\n" + "    font-weight: bold;\n"
				+ "    visibility: visible;\">LEARNERS PERMIT </div>" + "                </div>\n" + "           "
				+ "          <div class=\"row\">\n"
				+ "                    <div class=\"cols-mds-2s\" style=\"font-weight: bold;margin-left:32px;width: 63.666667%;\">APPLICATION</div>"
				+ "                </div>\n" + "           " + "  </div>\n" + "           "
				+ " <div class=\"col-md-4\">\n" + "                <div class=\"row\">\n"
//					+ "                    <div class=\"col-md-4\">Invoice&nbsp:</div>\n"
//					 + "                    <div class=\"col\" id=\"invno\">" + "invoiceYear-------" + "</div>\n"
				+ "                </div>\n" + "            " + "    <div class=\"row\">\n"
//					+ "                    <div class=\"col-md-4\">Date&nbsp&nbsp&nbsp &nbsp:</div>\n"
//					 + "                    <div class=\"col\">" + "Date----09090090" + "</div>\n"
				+ "                </div>\n" + "     " + "       </div>\n" + "        </div>\n" + "     " + "   <div>";

		String Tablehead = " <table style='width: 58%; margin-left: 22%;' class=\"table table-bordered \">\n"
				+ "                <thead style='border-top: 2px solid #000 !important;'>\n"
				+ "                    <tr>\n"
				+ "                        <th  width=\"15%\"><p style=\" color: rgb(63 63 143);\">FULL NAME:</p></th>\n"
				+ "<th  width=\"15%\">" + licenseInfo.getName() + "</th>\n"
				+ "                                        </tr>\n" + "                    <tr>\n"
				+ "                        <th width=\"15%\"><p style=\" color: rgb(63 63 143);\">DOB:</p></th>\n"
				+ "<th style=\"    color: rgb(52 52 82);\" width=\"15%\">" + licenseInfo.getDateOfBirth() + "</th>\n"
				+ "                                          </tr>\n" + "                    <tr>\n"
				+ "                        <th width=\"15%\"><p style=\" color: rgb(63 63 143);\">DISTRICT:</p></th>\n"
				+ "<th style=\"    color: rgb(52 52 82);\" width=\"15%\">" + licenseInfo.getAddress() + "</th>\n"
				+ "                                </tr>\n" + "                </thead>\n"
				+ "                <tbody style='border-bottom: 2px solid #000 !important;'>";

		String Tablefooter = "            </table>\n" + "        </div>\n";

		String footer = "  " + "" + "" + "" + "" + "" + "" + "      <div class=\"ftrForm\">\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3a\" style=\"margin-left:197px;font-style: italic;\">*Identification Proof - must have atleast one (1) attached; </div>\n"
				+ "            </div>\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3a\" style=\"margin-left:261px;\"> <input type='checkbox'><lable style=\"margin-left: 2%;font-style: italic;\">Birth Certificate</label> </div>\n"
				+ "            </div>\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"cols-mds-3as\" style=\"margin-left:261px;\"> <input type='checkbox'><label style=\"margin-left: 2%;font-style: italic;font-weight: lighter;\">Passport Biodata</label></div>\n"
				+ "            </div>\n"

				+ "        </div><br></br><br></br>\n"

				+ "<div style=\"margin-top: -14%;margin-left: 18%;font-size: 86%;    font-weight: bold;\">A person to whom a learner’s permit has been granted shall at all times  </div>\n"
				+ "<div style=\"margin-left: 26%;margin-top: -2%;font-size: 86%;    font-weight: bold;\">  comply with the Conditions of Permit;</div>\n"
				+ "<div style=\"margin-left: 6%;font-size: 72%;\">  CONDITIONS:</div>\n"
				+ "<div style=\"margin-left: 10%;font-size: 78%;margin-bottom: -2%;margin-top: -2%;\"> 1. <label style=\"margin-left: 10px;font-weight: normal;\">The holder of a learners permit must not drive on a public street a motor vehicle other than a</label></div>\n"
				+ "<div style=\"margin-left: 10%;font-size: 78%;margin-top: -3%;    margin-bottom: -2%;margin-left: 13%;\"> motorcycle unless the seat next to the learner is occupied;</div>\n"
				+ "<div style=\"margin-left: 10%;font-size: 78%;\"> - <label style=\"    font-weight: normal;margin-left: 2%;\">By a person who holds a current license of the same class vehicle</label></div>\n"
				+ "<div style=\"margin-left: 10%;font-size: 78%;margin-top: -2%;    margin-bottom: -2%;\"> - <label style=\"margin-left: 15px;font-weight: normal;\">A member of the Police Force</label> </div>\n"
				+ "<div style=\"margin-left: 10%;font-size: 78%;margin-top: -2%;    margin-bottom: -2%;\">- <label style=\"margin-left: 15px;font-weight: normal;\">A person authorized by the Registrar for testing the driver</label> </div>\n"
				+ "<div style=\"margin-left: 10%;font-size: 78%;margin-top: -2%;    margin-bottom: -2%;\">- <label style=\"margin-left: 2%;font-weight: normal;margin-bottom: 2%;\">A ‘L’ Plate is clearly visible at the front and rear of the vehicle</label> </div>\n"
				+ " <div style=\"margin-left: 10%;font-size: 78%;margin-top: -3%;    margin-bottom: -2%;\">2. <label style=\"margin-left: 1%;font-weight: normal;\">The holder of a learners permit must NOT drive a motor vehicle/cycle between the hours of 7pm </label></div>\n"
				+ "<div style=\"margin-left: 10%;font-size: 78%;margin-top: -3%;    margin-bottom: -2%;\"><label style=\"margin-left: 3%;font-weight: normal;\">until 7am </label></div>\n"
				+ "<div style=\"margin-left: 10%;font-size: 78%;margin-top: -2%;   \"> 3. <label style=\"font-weight: normal;margin-left: 1%;margin-bottom: 9%;\">A person who has been granted a learners permit must ALWAYS carry his/her permit when driving</label></div>\n"
				+ "<div style=\"margin-left: 13%;font-size: 78%;margin-top: -3%; margin-bottom: 4%;\">    I understand the Conditions of this Permit of the Motor Traffic Act 2014</div>\n"
				+ "<div style=\"margin-left: 40%;margin-bottom: -4%;\">Signature:______________ </div>\n"
				+ "<div style=\"margin-bottom: 4%;margin-left: 3%;\">Date:_____________</div>\n"

				+ "<div style=\" margin-left: 9%;   box-shadow: 10px 11px 16px 4px #333;left: 72.023991px;width: 229.7px;height: 138.84px;bottom: 67.584px;\" class=\"c x4 y37 w6 h11\">\n"
				+ "<div style=\"font-size: 7.84px;margin-bottom: -4%;margin-left: 35%;\"> CONSENT </div>"
				+ "<div style=\"font-size: 9px;margin-bottom: -9%;margin-left: 13%;\"> Name and Signature of Parent/Guardian  </div>"
				+ "<div style=\"font-size: 9px;margin-bottom: -8%;margin-left: 9%;\"> consenting to the Applicant getting a Learners </div>"
				+ "<div style=\"font-size: 9px;margin-left: 38%;margin-bottom: 2%;\"> Permit </div>"
				+ "<div style=\"font-size: 9px;margin-top: -6%;margin-bottom: 2%;margin-left: 4%;\"> Name: ____________________________ </div>"
				+ "<div style=\"font-size: 9px;margin-bottom: -4%;margin-left: 4%;\">  Signature: _____________________  </div></div>\n"

				+ "<div style=\" left: 325.27px;width: 203.3px;height: 109.56px;bottom: 80.664px;margin-left: 51%;margin-top: -17%;    margin-bottom: 6%;box-shadow: 11px 14px 17px 2px #333;\">"
				+ "<div style=\"    margin-left: 28%;font-size: 44%;\"> </div></div>"

				+ "<div style=\"box-shadow: 0px 0px 0px 1px #817575; margin-left: 9%; height: 109.56px;  width: 31%;\" ><div style=\"padding-top: 4%;margin-left: 13%;font-size: 74%; 	\"> Date:___</div></div>"
				+ "<div style=\"box-shadow: 0px 0px 0px 1px #817575; margin-left: 9%;    margin-bottom: 3%; height: 109.56px;   width: 31%;\" ></div>"

				+ "            </div>\n"

				+ "        </div>\n"

				+ "    </div>"

		;

		String html = data + Tablehead + Tablefooter + footer;
		response.put("invoice_table", html);
//			response.put(key, value)
		return response;
	}

	@RequestMapping(value = "/invoice/{usage}/custominvoice", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> generateCustomInvoice(@RequestBody InvoiceInfo invoice,
			@PathVariable("usage") String usage,
			@RequestParam(value = "invoicenum", required = false, defaultValue = "") String invoicenum,
			@RequestParam(value = "startDate", required = false, defaultValue = "") String startDate) {
		Map<String, String> response = new HashMap<String, String>();
		if (usage.equals("save")) {
			List<InvoiceInfo> duplicates = invoiceservice.checkInvoiceDuplicates(invoicenum);
			if (duplicates.size() > 0) {
				response.put("message", "Invoice Number already exists");
				response.put("status", "0");
            
			} else {
				invoice.setInvoiceNum(invoicenum);
				invoice.setType("custom");
				invoiceservice.save(invoice);
				Settings settings = adminservice.getsettings();
				settings.setInvoiceNumber(settings.getInvoiceNumber() + 1);
				adminservice.saveSettings(settings);
				response.put("message", "success");
				response.put("status", "1");
			}
		} else {
			String ownerName = invoice.getOwnerDetails().getName();
			String ownerAddress = invoice.getOwnerDetails().getAddress();
			Settings settings = adminservice.getsettings();
			Long totalInvoices = settings.getInvoiceNumber() + 1;
			String invoiceYear = settings.getInvoiceYear();
			SimpleDateFormat dt = new SimpleDateFormat("yyyy");
			Date date = null;
			try {
				date = dt.parse(invoiceYear);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			SimpleDateFormat dt1s = new SimpleDateFormat("yy");

			String counts = String.format("%04d", totalInvoices);
			String inv_format = "DOT/VRID";
//			this is not used here--jeen------------------------
//			Current Year
			String currentYearInYY = utilsService.getCurrrntFinancialYear();
//			--------------------Update Function-------------------
			rentalServe.updateSettings(currentYearInYY);
//			----------------------------------------------------

			String invoice_num_Year = inv_format + " " + dt1s.format(date) + "-" + counts;
			int i = 1;
			String table_body = "";
			for (CustomPaymentInfo cust : invoice.getCustomPaymentInfo()) {
				table_body = table_body + "<tr><td>" + i++ + "</td><td>" + cust.getDescription() + "</td><td>"
						+ cust.getQuantity() + "</td><td>" + cust.getFees() + "</td><td>" + cust.getSubtotal()
						+ "</td></tr>";
			}

//			rental2.js--line  : 328-332
			String dateFromJs = invoice.getOwnerDetails().getCessation_date_transfer();
			double totalAmount = invoice.getTotalAmount();
			int total1 = (int) totalAmount;
			double total2 = (totalAmount - total1) * 100;
			String AmountinWords = NumberToWordsConverter.convert(total1);
			String AmountinWords1 = NumberToWordsConverter.convert((int) total2);
			String totalanountinWords = AmountinWords + " " + (totalAmount == 0.0 ? "" : "Dollars")
					+ (AmountinWords1.equals("") ? "" : " and " + AmountinWords1 + " Cents");
			SimpleDateFormat dt1 = new SimpleDateFormat("dd-MMM-yyyy");
			String header = " <div class=\"content\">\n" + "  <div class='header'>            " + "        <header>\n" +

					"            <h5 style=\"margin-left:10px;\">\n"
					+ "                <b>DEPARTMENT OF TRANSPORT</b>\n" + "            <h5>\n"
					+ "            <h5 style=\"margin-left:10px;\">\n"
					+ "                <b>VEHICLE REGISTRATION AND INSURANCE DIVISION</b>\n" + "            </h5>\n"
					+ "            <h5 style=\"margin-left:10px;\">\n" + "                <b>Republic of Nauru</b>\n"
					+ "            </h5>\n" + "        </header>\n" +

					"\n" +

					"        <img src=\"/images/preview_logo.png\" style=\"margin-left:10px;\" class=\"logo-img\">\n"
					+ "  </div>            " + "        <div class=\"row doc_header\">\n"
					+ "            <div class=\"col-md-8\">\n" + "                <div class=\"row\">\n"
					+ "                    <div class=\"col-md-2\" style=\"margin-left:10px;\">Customer </div><div class=\"col-md-1\"> :</div>\n"
					+ "                    <div class=\"col-md-3\">" + ownerName + "</div>\n"
					+ "                </div>\n" + "                <div class=\"row\">\n"
					+ "                    <div class=\"col-md-2\" style=\"margin-left:10px;\">Address </div>  <div class=\"col-md-1\"> :</div>\n"
					+ "                    <div class=\"col-md-3\">" + ownerAddress + "</div>\n"
					+ "                </div>\n" + "            </div>\n" + "            <div class=\"col-md-4\">\n"
					+ "                <div class=\"row\">\n"
					+ "                    <div class=\"col-md-4\">Invoice&nbsp:</div>\n"
					/*
					 * + "               <div class=\"col-md-1\"> :</div>\n"
					 */ + "                    <div class=\"col\" id=\"invno\">" + invoice_num_Year + "</div>\n"
					+ "                </div>\n" + "                <div class=\"row\">\n"
					+ "                    <div class=\"col-md-4\">Date&nbsp&nbsp&nbsp &nbsp:</div>\n"
					/*
					 * + "<div class=\"col-md-1\"> :</div>\n"
					 */
					+ "                    <div class=\"col\">" + dt1.format(new Date()) + "</div>\n"
//			jeen	+ "                    <div class=\"col\">" + dateFromJs + "</div>\n"
					+ "                </div>\n" + "            </div>\n" + "        </div>\n" + "        <div>";
			String Tablehead = " <table class=\"table table-bordered \">\n"
					+ "                <thead style='border-top: 2px solid #000 !important;'>\n"
					+ "                    <tr>\n" + "                        <th width=\"15%\">SI No.</th>\n"
					+ "                        <th width=\"20%\">DESCRIPTION</th>\n"
					+ "                        <th width=\"20%\">Quantity</th>\n"
					+ "                        <th width=\"20%\">Fees</th>\n"
					+ "                        <th width=\"30%\">Total</th>\n" + "                    </tr>\n"
					+ "                </thead>\n"
					+ "                <tbody style='border-bottom: 2px solid #000 !important;'>";
			String Tablefooter = "</tbody style='border-top: 2px solid #000 !important;'><tr>\n"
					+ "                        <td colspan=\"4\">TOTAL BILLING</td>\n"
					+ "                        <td > </td>\n" + "                    </tr>\n"
					+ "                    <tr>\n" + "\n"
					+ "                        <td class=\"lastTable\" colspan=\"4\">Amount in words:  <b>"
					+ totalanountinWords + (totalAmount == 0.0 ? "" : " Only") + "</b></td>\n"
					+ "                        <td id='grandTotal'>" + totalAmount + "</td>\n"
					+ "                    </tr>\n" + "                </tbody>\n" + "            </table>\n"
					+ "        </div>\n" + "";
			String footer = "        <div class=\"ftrForm\">\n" + "            <div class=\"row\">\n"
					+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Account Name</div>\n"
					+ "                <div class=\"col-md-1\">:</div>\n"
					+ "                <div class=\"col\">Department of Finance Treasury Operating Account(Nauru)</div>\n" + "            </div>\n"
					+ "            <div class=\"row\">\n"
					+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">BSB Number</div>\n"
					+ "                <div class=\"col-md-1\">:</div>\n"
					+ "                <div class=\"col\">064 – 036</div>\n" + "            </div>\n"
					+ "            <div class=\"row\">\n"
					+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Account Number</div>\n"
					+ "                <div class=\"col-md-1\">:</div>\n"
					+ "                <div class=\"col\">101922034</div>\n" + "            </div>\n"
					+ "            <div class=\"row\">\n"
					+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\"> Bank Name</div>\n"
					+ "                <div class=\"col-md-1\">:</div>\n"
					+ "                <div class=\"col\">Commonwealth Bank of Australia</div>\n"
					+ "            </div>\n" + "            <div class=\"row\">\n"
					+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Swift Code</div>\n"
					+ "                <div class=\"col-md-1\">:</div>\n"
					+ "                <div class=\"col\">CTBAAU2S</div>\n"
					+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Bank Address</div>\n"
					+ "                <div class=\"col-md-1\">:</div>\n"
					+ "                <div class=\"col\">Ground Floor, Civic Centre Aiwo District Nauru</div>\n"
					
   					+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Email</div>\n"
   					+ "                <div class=\"col-md-1\">:</div>\n"
   					+ "                <div class=\"col\">nauruvrid@gmail.com</div>\n"	+ "            </div>\n"
					+ "        </div><br></br><br></br>\n"
					+ "        <p style=\"margin-left:10px;\">Thanks for your support.</p>\n" + "\n"
					+ "        <h5  style=\"margin-left:60px;\" class=\"off\">ROAD TRANSPORT OFFICER</h5>\n" + "\n"
					+ "        <div class=\"ftr\">\n" + "\n" + "            <div class=\"row\">\n"
					+ "                <div class=\"col-md-5\" style=\"margin-left:60px;\" class=\"off\">Invoice received by : "
					+ ownerName + "</div>\n" + "                <div class=\"col\"></div>\n" + "            </div>\n"
					+ "\n" + "            <div class=\"row\">\n"
					+ "                <div class=\"col-md-5\" style=\"margin-left:60px;\" class=\"off\">Date received in : "
					+ dt1.format(new Date()) + "</div>\n" + "                <div class=\"col\"></div>\n"
					+ "            </div>\n" + "\n" + "        </div>\n" + "    </div>";

			String html = header + Tablehead + table_body + Tablefooter + footer;
			response.put("invoice_table", html);
		}
		return response;
	}

//	------------------------------------------------ ------------------------------------------------------------------------------------------------
//	--jeen

	@RequestMapping(value = "/invoice/rental/custominvoice", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, String> generateRentalCustom(@RequestBody InvoiceInfo invoice,
//			@PathVariable("usage") String usage,
			@RequestParam(value = "invoicenum", required = false, defaultValue = "") String invoicenum,
			@RequestParam(value = "startDate", required = false, defaultValue = "") String startDate) {

		Map<String, String> response = new HashMap<String, String>();
//		if (usage.equals("save")) {
//			List<InvoiceInfo> duplicates = invoiceservice.checkInvoiceDuplicates(invoicenum);
//			if (duplicates.size() > 0) {
//				response.put("message", "Invoice Number already exists");
//				response.put("status", "0");
//
//			} else {
//				invoice.setInvoiceNum(invoicenum);
//				invoice.setType("custom");
//				invoiceservice.save(invoice);
//				Settings settings = adminservice.getsettings();
//				settings.setInvoiceNumber(settings.getInvoiceNumber() + 1);
//				adminservice.saveSettings(settings);
//				response.put("message", "success");
//				response.put("status", "1");
//			}
//		} else {
//			
		String ownerName = invoice.getOwnerDetails().getName();
		String ownerAddress = invoice.getOwnerDetails().getAddress();
		Settings settings = adminservice.getsettings();
		Long totalInvoices = settings.getInvoiceNumber() + 1;
		String counts = String.format("%04d", totalInvoices);
		String inv_format = "DOT/VRID";
		String currentYearInYY = utilsService.getCurrrntFinancialYear();
		String invoice_num_Year = inv_format + " " + currentYearInYY + "-" + counts;
		int i = 1;
		String table_body = "";
		for (CustomPaymentInfo cust : invoice.getCustomPaymentInfo()) {
			table_body = table_body + "<tr><td>" + i++ + "</td><td>" + cust.getDescription() + "</td><td>"
					+ cust.getQuantity() + "</td><td>" + cust.getFees() + "</td><td>" + cust.getSubtotal()
					+ "</td></tr>";
		}

//			rental2.js--line  : 328-332
		String dateFromJs = invoice.getOwnerDetails().getCessation_date_transfer();
		double totalAmount = invoice.getTotalAmount();
		int total1 = (int) totalAmount;
		double total2 = (totalAmount - total1) * 100;
		String AmountinWords = NumberToWordsConverter.convert(total1);
		String AmountinWords1 = NumberToWordsConverter.convert((int) total2);
		String totalanountinWords = AmountinWords + " " + (totalAmount == 0.0 ? "" : "Dollars")
				+ (AmountinWords1.equals("") ? "" : " and " + AmountinWords1 + " Cents");
		SimpleDateFormat dt1 = new SimpleDateFormat("dd-MMM-yyyy");
		String header = " <div class=\"content\">\n" + "  <div class='header'>            " + "        <header>\n" +

				"            <h5 style=\"margin-left:10px;\">\n" + "                <b>DEPARTMENT OF TRANSPORT</b>\n"
				+ "            <h5>\n" + "            <h5 style=\"margin-left:10px;\">\n"
				+ "                <b>VEHICLE REGISTRATION AND INSURANCE DIVISION</b>\n" + "            </h5>\n"
				+ "            <h5 style=\"margin-left:10px;\">\n" + "                <b>Republic of Nauru</b>\n"
				+ "            </h5>\n" + "        </header>\n" +

				"\n" + "        <img src=\"/images/preview_logo.png\" style=\"margin-left:10px;\" class=\"logo-img\">\n"
				+ "  </div>            " + "        <div class=\"row doc_header\">\n"
				+ "            <div class=\"col-md-8\">\n" + "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-2\" style=\"margin-left:10px;\">Customer </div><div class=\"col-md-1\"> :</div>\n"
				+ "                    <div class=\"col-md-3\">" + ownerName + "</div>\n" + "                </div>\n"
				+ "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-2\" style=\"margin-left:10px;\">Address </div>  <div class=\"col-md-1\"> :</div>\n"
				+ "                    <div class=\"col-md-3\">" + ownerAddress + "</div>\n"
				+ "                </div>\n" + "            </div>\n" + "            <div class=\"col-md-4\">\n"
				+ "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-4\">Invoice&nbsp:</div>\n"
				/*
				 * + "               <div class=\"col-md-1\"> :</div>\n"
				 */ + "                    <div class=\"col\" id=\"invno\">" + invoice_num_Year + "</div>\n"
				+ "                </div>\n" + "                <div class=\"row\">\n"
				+ "                    <div class=\"col-md-4\">Date&nbsp&nbsp&nbsp &nbsp:</div>\n"
				/*
				 * + "<div class=\"col-md-1\"> :</div>\n"
				 */
//			jeen		 + "                    <div class=\"col\">" + dt1.format(new Date()) + "</div>\n"
				+ "                    <div class=\"col\">" + dateFromJs + "</div>\n" + "                </div>\n"
				+ "            </div>\n" + "        </div>\n" + "        <div>";

		String Tablehead = " <table class=\"table table-bordered \">\n"
				+ "                <thead style='border-top: 2px solid #000 !important;'>\n"
				+ "                    <tr>\n" + "                        <th width=\"15%\">SI No.</th>\n"
				+ "                        <th width=\"20%\">DESCRIPTION</th>\n"
				+ "                        <th width=\"20%\">Quantity</th>\n"
				+ "                        <th width=\"20%\">Fees</th>\n"
				+ "                        <th width=\"30%\">Total</th>\n" + "                    </tr>\n"
				+ "                </thead>\n"
				+ "                <tbody style='border-bottom: 2px solid #000 !important;'>";

		String Tablefooter = "</tbody style='border-top: 2px solid #000 !important;'><tr>\n"
				+ "                        <td colspan=\"4\">TOTAL BILLING</td>\n"
				+ "                        <td > </td>\n" + "                    </tr>\n" + "                    <tr>\n"
				+ "\n" + "                        <td class=\"lastTable\" colspan=\"4\">Amount in words:  <b>"
				+ totalanountinWords + (totalAmount == 0.0 ? "" : " Only") + "</b></td>\n"
				+ "                        <td id='grandTotal'>" + totalAmount + "</td>\n"
				+ "                    </tr>\n" + "                </tbody>\n" + "            </table>\n"
				+ "        </div>\n" + "";

		String footer = "        <div class=\"ftrForm\">\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Account Name</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">Department of Finance Treasury Operating Account(Nauru)</div>\n" + "            </div>\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">BSB Number</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">064 – 036</div>\n" + "            </div>\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Account Number</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">10192034</div>\n" + "            </div>\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\"> Bank Name</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">Commonwealth Bank of Australia</div>\n"
				+ "            </div>\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Swift Code</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">CTBAAU2S</div>\n"
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Bank Address</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">Ground Floor, Civic Centre Aiwo District Nauru</div>\n" 
				
				+ "                <div class=\"col-md-3\" style=\"margin-left:10px;\">Email</div>\n"
				+ "                <div class=\"col-md-1\">:</div>\n"
				+ "                <div class=\"col\">nauruvrid@gmail.com</div>\n" + "            </div>\n"
				
				+ "        </div><br></br><br></br>\n"
				+ "        <p style=\"margin-left:10px;\">Thanks for your support.</p>\n" + "\n"
				+ "        <h5  style=\"margin-left:60px;\" class=\"off\">ROAD TRANSPORT OFFICER</h5>\n" + "\n"
				+ "        <div class=\"ftr\">\n" + "\n" + "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-5\" style=\"margin-left:60px;\" class=\"off\">Invoice received by : "
				+ ownerName + "</div>\n" + "                <div class=\"col\"></div>\n" + "            </div>\n" + "\n"
				+ "            <div class=\"row\">\n"
				+ "                <div class=\"col-md-5\" style=\"margin-left:60px;\" class=\"off\">Date received in : "
				+ dateFromJs + "</div>\n" + "                <div class=\"col\"></div>\n" + "            </div>\n"
				+ "\n" + "        </div>\n" + "    </div>";

		String html = header + Tablehead + table_body + Tablefooter + footer;
		response.put("invoice_table", html);
//		}
		return response;
	}
//	---------------------------------------------------------------------------------------------------------------------------------------------------

	@RequestMapping(value = "/invoice/cancelInvoices", method = RequestMethod.GET)
	@ResponseBody
	public Map<String, String> getCancelInvoice(@RequestParam("id") String id,
			@RequestParam("invoiceRemoveRemark") String invoiceRemoveRemark) {
		Map<String, String> response = new HashMap<String, String>();
		InvoiceInfo invoiceInfo = invoiceservice.getInvoiceInfo(Long.parseLong(id));
		ModelAndView modelview = new ModelAndView();
		Date date = new Date();
		if (invoiceInfo.getType().equals("registration")) {
			List<AppMeta> allMeta = appservice.listByInvoiceId(invoiceInfo.getId().intValue());
			for (AppMeta appmeta : allMeta) {
				Authentication auth = SecurityContextHolder.getContext().getAuthentication();
				User user = userService.findUserByEmail(auth.getName());
//					appservice.setApplicationInactive(appmeta.getId(), user.getName() + " " + user.getLastName(),invoiceRemoveRemark);
				invoiceInfo.setInvoiceLetter(null);
				appmeta.setInvoiceId(0);
				appmeta.getPaymentId().setInvoiceId(0);
				appmeta.getPaymentId().setInvoicenum(null);
				appmeta.setStatus(3);
				appmeta.setCancelRemark("Cancelled by _" + user.getName() + "----from  Invoice" + "__" + date
						+ "_ Reason:__" + invoiceRemoveRemark);
				appservice.SaveApplicationMeta(appmeta);
			}
			response.put("status", "success");
			response.put("message", "cancelled");
//				modelview.addObject("status", "success");
		}
		// rental invoice Code....................>>!
		else if (invoiceInfo.getType().equals("rental")) {
			List<RentalInfo> rentals = appservice.listRenalInfoByInvoiceId(invoiceInfo);
			for (RentalInfo rental : rentals) {
//			 invoice.setInvoiceLetter(null);
//			 rental.setInvoice(null);
//			 rental.setStatus(3);
//			 appservice.SaveApplicationRentalInfo(rental);
//			
				Authentication auth = SecurityContextHolder.getContext().getAuthentication();
				User user = userService.findUserByEmail(auth.getName());
				// RentalInfo rental=appservice.ViewRental(appid);
				appservice.setRentalPermitInactive(rental.getId(), user.getName() + " " + user.getLastName(),
						"from invoice__:" + invoiceRemoveRemark);
				if (rental.getIsrenewable() == 1) {
					RentalInfo latestapp = appservice.findLatestRentalPermit(rental.getRentalNumber());
					if (latestapp != null) {
						latestapp.setIsrenewable(1);
						latestapp.setIsTransferred(0);
						appservice.saveRental(latestapp);
					}
				}
			}
			response.put("status", "success");
			response.put("message", "cancelled");
//			 modelview.addObject("status", "success");
		}
		invoiceInfo.setStatus(2);
		invoiceservice.save(invoiceInfo);
//		modelview.setViewName("redirect:/application/invoice/list");
		return response;
	}

}
