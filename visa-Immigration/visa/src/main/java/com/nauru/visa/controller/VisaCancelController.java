package com.nauru.visa.controller;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.itextpdf.text.log.SysoCounter;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.service.VisaCancelService;
import com.nauru.visa.service.VisaRenewalService;
import com.nauru.visa.utils.MediaPath;
import com.nauru.visa.validator.CancelFormValidator;
import org.apache.log4j.Logger;
@Controller
@RequestMapping(value="/cancel")
public class VisaCancelController 
{
	@Autowired
	public VisaApplicationService visaapplicationservice;
	
	@Autowired
	public VisaCancelService visacancelservice;
	
	@Autowired
	public AuthenticationService authenticationService;
	
	@Autowired 
	public CancelFormValidator cancelformvalidator;
	
	@Autowired
	ServletContext servletContext;
	
	@Autowired
	public VisaRenewalService renewalservice;
	
	@Autowired
	@Resource(name="listSearch")
	Map<String, String> searchList;
	
	private Logger logger=Logger.getLogger(VisaCancelController.class);
	
	@InitBinder
    public void initBinder(WebDataBinder binder) {
		
        CustomDateEditor editor = new CustomDateEditor(new SimpleDateFormat("dd-MMM-yyyy"), true);
        binder.registerCustomEditor(Date.class, editor);
    }
	
	
	@RequestMapping(value="/get/requests/{id}/{status}/{appid}")
	public ModelAndView getAllRequests(@PathVariable Long id,@PathVariable String status, @PathVariable Long appid,@RequestParam(value="visaid") String visaid  , @RequestParam(value="passid") String passid){
		System.out.println("Inside all Get Controllers");
		//RenewalInfo renewal = renewalservice.renewal(id);
		//reevidence/checkavailability/directorapproval/${applicant.id }/${applicant.status}/${applicant.applicant_id}?visaid=${applicant.visaid }&passid=${applicant.passid
		//ReevidenceInfo rev = renewalservice.getReeveidenceDetailsById(id);
		CancelInfo cancel=visacancelservice.cancel(id);
		ModelAndView mv = new ModelAndView("redirect:/cancel/application/"+id+"/"+cancel.getStatus()+"/"+appid+"?visaid="+visaid+"&passid="+passid);
		return mv;
	}
	
	@RequestMapping(value="/search/list",method=RequestMethod.POST)
	public String issuanceSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy,HttpServletRequest request){
		System.out.println("Search Value is :"+searchValue);
		System.out.println("Filter By is :"+filterBy);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		List<RenewalInfo> renewal = renewalservice.getRenewalSearchResult(searchValue, filterBy);
		List<CancelInfo> cancel=visacancelservice.listSearchResults(filterBy, searchValue);
		List<Users> names=authenticationService.getNamesof();
		model.addAttribute("user", user);
		model.addAttribute("username", names);	
		model.addAttribute("role", role);
		model.addAttribute("searchValue", searchValue);
		model.addAttribute("filterBy", filterBy);
		model.addAttribute("searchList", searchList);
		model.addAttribute("cancellist", cancel);
		return "list-of-visa-cancellation";
		
	}

	@RequestMapping(value="/application/{idd}", method=RequestMethod.GET)
	public ModelAndView cancelapplication(@RequestParam(value="param", required=false, defaultValue="") String search,
			@RequestParam(value="visaid", required=false, defaultValue="") Long visaid,@RequestParam(value="passid", required=false, defaultValue="") Long passid, @PathVariable Long idd, HttpServletRequest request)
	{
		System.out.println("-------/application/{idd}------");
		//VisaInfo visainfo = new VisaInfo();
		 Date d=new Date();
		 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		 String da=formatter.format(d);
		 VisaInfo visainfo = new VisaInfo();
			PassportInfo passdetails=new PassportInfo();

		 if(visaid!=null)
		 {
				 visainfo=visaapplicationservice.visadetails(visaid);
		 }
		 
		 if(passid!=null){
			  passdetails=renewalservice.getPassportDetailsbyId(passid);
		 }
		ApplicantInfo applicant=visaapplicationservice.getapplicant(idd);
		Long category_id = applicant.getVisainfo().getCategory();
		String category=visaapplicationservice.getCategorybyName(category_id);
		List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(idd);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		String users =role.getRole_name();
		String date= d.toString();
		String split[]=date.split(" ");
		String day=split[0];
		String month=split[1];
		String dates=split[2];
		String year=split[5];
		String time=split[3];
		if(users.equals("director"))
		{
			System.out.println("Director logged");
			ModelAndView modelview=new ModelAndView("visa-director-cancellation");
			modelview.addObject("passid", passid);
			modelview.addObject("visaid", visaid);
			modelview.addObject("passport_info", passdetails);
			modelview.addObject("visainfo", visainfo);
			modelview.addObject("search_value", search);
			modelview.addObject("user", user);
			modelview.addObject("category", category);
			modelview.addObject("idd",idd);
			modelview.addObject("applicant",applicant);
			modelview.addObject("username",user.getName());
			modelview.addObject("documents", doc);
			modelview.addObject("cancell",new CancelInfo());
			modelview.addObject("date",da);
			logger.info("************DIRECT CANCELLATION GET BY:::"+user.getName());
			return modelview;
		}
		
		String status=applicant.getStatus();
		if(status.trim().equals("issued"))
		{
			ModelAndView modelview = new ModelAndView("visa-cancellation-application");
			modelview.addObject("passid", passid);
			modelview.addObject("visaid", visaid);
			modelview.addObject("passport_info", passdetails);
			modelview.addObject("visainfo", visainfo);
			modelview.addObject("search_value", search);
			modelview.addObject("user", user);
			modelview.addObject("cancell",new CancelInfo());
			modelview.addObject("category",category);
			modelview.addObject("idd", idd);
			modelview.addObject("applicant",applicant);
			modelview.addObject("username", user.getName());
			modelview.addObject("documents", doc);
			modelview.addObject("date",da);
			logger.info("************CLERK CANCELLATION GET BY:::"+user.getName());
			return modelview;
		}
		return new ModelAndView("redirect:/visa/search");
	}
	
	//Cancel EDIT
	
		@RequestMapping(value="/applications/{rid}/{idd}" ,method=RequestMethod.GET)
		public ModelAndView visa_cancel_edit(@RequestParam(value="param", required=false, defaultValue="")  String search,@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="") Long passid,@PathVariable Long rid,@PathVariable Long idd,HttpServletRequest request)
		{
			System.out.println("------------/applications/{rid}/{idd}-------------");
			 Date d=new Date();
			 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			 String da=formatter.format(d);
			 VisaInfo visainfo = new VisaInfo();
				PassportInfo passdetails=new PassportInfo();
			 if(visaid!=null)
			 {
					 visainfo=visaapplicationservice.visadetails(visaid);
			 }
			 
			 if(passid!=null){
				  passdetails=renewalservice.getPassportDetailsbyId(passid);
			 }			
			CancelInfo cancel=visacancelservice.cancel(rid);
			ApplicantInfo applicant=visaapplicationservice.getapplicant(idd);
			Long category_id = applicant.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			List<DocumentsInfo> rdoc=visacancelservice.getAllDocumentsCancel(rid);
			List<DocumentsInfo> doc=visaapplicationservice.getAllDocuments(idd);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String oldremark=applicant.getRemark_details();
			String officer_name=cancel.getOfficer_name();
			//if(officer_name.equals("director"))
			if(role.getRole_name().equals("director"))
			{
				ModelAndView modelview=new ModelAndView("visa-director-cancellation");
				modelview.addObject("passport_info",passdetails);
				modelview.addObject("passid", passid);
				modelview.addObject("visaid", visaid);
				modelview.addObject("visainfo", visainfo);
				modelview.addObject("search_value", search);
				modelview.addObject("user", user);
				modelview.addObject("cancell",cancel);
				modelview.addObject("applicant",applicant);
				modelview.addObject("category",category);
				modelview.addObject("idd",idd);
				modelview.addObject("documents1",rdoc);
				modelview.addObject("documents",doc);
				modelview.addObject("rid", rid);
				//modelview.addObject("lastupdated", oldremark);
				modelview.addObject("date", da);
				
				return modelview;
			}
			else 
			{
				ModelAndView modelview=new ModelAndView("visa-cancellation-application");
				modelview.addObject("passid", passid);
				modelview.addObject("visaid", visaid);
				modelview.addObject("passport_info", passdetails);
				modelview.addObject("visainfo", visainfo);
				modelview.addObject("search_value", search);
				modelview.addObject("user", user);
				modelview.addObject("cancell",cancel);
				modelview.addObject("category",category);
				modelview.addObject("applicant",applicant);
				modelview.addObject("idd",idd);
				modelview.addObject("documents1",rdoc);
				modelview.addObject("documents",doc);
				modelview.addObject("rid", rid);
				//modelview.addObject("lastupdated", oldremark);
				modelview.addObject("date", da);
				return modelview;
			}
		}
		
	@SuppressWarnings("unused")
	@RequestMapping(value="/application/{idd}/preview",method=RequestMethod.POST)
	public ModelAndView cancel_preview(
			@RequestParam(value = "param", required = false, defaultValue = "") String search,
			@RequestParam(value = "visaid", required = false, defaultValue = "") Long visaid,
			@RequestParam(value = "passid", required = false, defaultValue = "") Long passid,
			@ModelAttribute("cancell") @Valid CancelInfo cancelInfo, @PathVariable Long idd,
			@RequestParam(value = "files", required = false, defaultValue = "") MultipartFile files[],
			@RequestParam(value = "doc_type", required = false, defaultValue = "") String[] doc_type,
			BindingResult result, HttpServletRequest request)
	{
		VisaInfo visainfo = new VisaInfo();
		PassportInfo passdetails=new PassportInfo();
		if (visaid != null) {
			visainfo = visaapplicationservice.visadetails(visaid);
		}
	 if(passid!=null){
		  passdetails=renewalservice.getPassportDetailsbyId(passid);
	 }
		Date d = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		String da = formatter.format(d);
		ApplicantInfo applicant = visaapplicationservice.getapplicant(idd);
		Long category_id = applicant.getVisainfo().getCategory();
		String category = visaapplicationservice.getCategorybyName(category_id);
		// Long vi=applicant.getVisainfo().getId();
		Long vi = visaid;
		Long d_id = passid;
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		cancelformvalidator.validate(cancelInfo, result);
		String user_name = cancelInfo.getOfficer_name();
		Roles role = authenticationService.get_role(user.getRole_id());
		if(result.hasErrors())
		{
			Date d1 = new Date();
			// if(user_name.equals("director"))
			if (role.getRole_name().equals("director")) {
				List<DocumentsInfo> docs = visaapplicationservice.getAllDocuments(idd);

				ModelAndView modelview = new ModelAndView("visa-director-cancellation");
				modelview.addObject("passport_info", passdetails);
				modelview.addObject("passid", passid);
				modelview.addObject("visaid", visaid);
				modelview.addObject("visainfo", visainfo);
				modelview.addObject("search_value", search);
				modelview.addObject("user", user);
				modelview.addObject("applicant", applicant);
				modelview.addObject("documents", docs);
				modelview.addObject("username", user_name);
				modelview.addObject("date", da);
				return modelview;
			} else {
				List<DocumentsInfo> docs = visaapplicationservice.getAllDocuments(idd);

				ModelAndView modelview = new ModelAndView("visa-cancellation-application");
				modelview.addObject("passport_info", passdetails);
				modelview.addObject("passid", passid);
				modelview.addObject("visaid", visaid);
				modelview.addObject("visainfo", visainfo);
				modelview.addObject("search_value", search);
				modelview.addObject("user", user);
				modelview.addObject("category", category);
				modelview.addObject("applicant", applicant);
				modelview.addObject("username", user_name);
				modelview.addObject("documents", docs);
				modelview.addObject("date", da);
				return modelview;
			}
		}
		//if(user_name.equals("director"))
		if(role.getRole_name().equals("director"))
		{
			Long can_i=cancelInfo.getId();
			if(can_i!=null)
			{
				String officer = cancelInfo.getOfficer_name();
				String remark = cancelInfo.getRemarks();
				String old_remark = cancelInfo.getRemark_details();
				StringBuilder builder = new StringBuilder();
				// cancelInfo.setRemark_details(" "+remark+" "+"officer:"+officer+"
				// "+"Date:"+da+ builder.append("\n")+ old_remark);
				cancelInfo.setRemark_details("" + remark + " - Officer: " + officer + " - Date: " + da
						+ ",Status:Director Cancellation" + "\n" + old_remark);
				visacancelservice.updateVisaCancel(cancelInfo);
				ModelAndView modelview = new ModelAndView("visa-director-cancellation-preview");
				List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
				// String webappRoot = servletContext.getRealPath("/resources/images/");
				String uploadpath = MediaPath.UploadPath;
				for (int i = 0; i < files.length; i++) {
					if (!files[i].getOriginalFilename().trim().equals("")) {
						MultipartFile multipart = files[i];
						String filename = multipart.getOriginalFilename();
						try {
							multipart.transferTo(new File(uploadpath + filename));
						} catch (IllegalStateException | IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						DocumentsInfo doc = new DocumentsInfo();
						doc.setDoc_type(doc_type[i]);
						doc.setFile_name(files[i].getOriginalFilename());
						docs.add(doc);
						doc.setCancel_id(can_i);
					}
				}
				if (!docs.isEmpty()) {
					visaapplicationservice.saveDocuments(docs);
				}
				List<DocumentsInfo> rdoc = visacancelservice.getAllDocumentsCancel(can_i);
				List<DocumentsInfo> pdoc = visaapplicationservice.getAllDocuments(idd);
				modelview.addObject("passid", passid);
				modelview.addObject("visaid", visaid);
				modelview.addObject("passport_info", passdetails);
				modelview.addObject("visainfo", visainfo);
				modelview.addObject("search_value", search);
				modelview.addObject("category", category);
				modelview.addObject("user", user);
				modelview.addObject("cancell", cancelInfo);
				modelview.addObject("pdocuments", pdoc);
				modelview.addObject("documents", rdoc);
				modelview.addObject("applicant", applicant);
				modelview.addObject("rid", can_i);
				modelview.addObject("idd", idd);
				return modelview;
			}
			else
			{
				String officer=cancelInfo.getOfficer_name();
				String remark=cancelInfo.getRemarks();
				String old_remark=cancelInfo.getRemark_details();
				StringBuilder builder = new StringBuilder();
				//cancelInfo.setRemark_details(" "+remark+" "+"officer:"+officer+" "+"Date:"+da+ builder.append("\n")+ old_remark);
				//cancelInfo.setRemark_details(""+remark+" - Officer: "+officer+" - Date: "+da+",Status:Cancel New"+builder.append("\n")+old_remark);
				cancelInfo.setRemark_details(""+remark+" "+old_remark+",Status:Director Cancellation");
				cancelInfo.setApplicant_id(idd);
				cancelInfo.setPassport_id(d_id);
				cancelInfo.setVisa_id(vi);
									
				ModelAndView modelview=new ModelAndView("visa-director-cancellation-preview");
				List<DocumentsInfo>pdoc=visaapplicationservice.getAllDocuments(idd);
//			-----------jeen-----------------
				CancelInfo cancelObjs = visacancelservice.getVisaInfo(cancelInfo.getVisa_id());
				Long sav_id = null;
				if (cancelObjs == null) {
					sav_id = visacancelservice.saveVisabyId(cancelInfo);
					modelview.addObject("rid", sav_id);
				} else {
					visacancelservice.updateVisaDateReason(cancelInfo);
					modelview.addObject("rid", cancelObjs.getId());
				}
//			-------------------------------------
				List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
				// String webappRoot = servletContext.getRealPath("/resources/images/");
				String uploadpath = MediaPath.UploadPath;
				for (int i = 0; i < files.length; i++) {
					if (!files[i].getOriginalFilename().trim().equals("")) {
						MultipartFile multipart = files[i];
						String filename = multipart.getOriginalFilename();
						try {
							multipart.transferTo(new File(uploadpath + filename));
						} catch (IllegalStateException | IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						DocumentsInfo doc = new DocumentsInfo();
						doc.setDoc_type(doc_type[i]);
						doc.setFile_name(files[i].getOriginalFilename());
						docs.add(doc);
						// doc.setApplicant_id(sav_id);
						doc.setCancel_id(sav_id);
					}
				}
			if(!docs.isEmpty())
			{
				visaapplicationservice.saveDocuments(docs);
			}
			
		
			List<DocumentsInfo> doc=visacancelservice.getAllDocumentsCancel(sav_id);
			modelview.addObject("passport_info", passdetails);
			modelview.addObject("passid", passid);
			modelview.addObject("visaid", visaid);
			modelview.addObject("visainfo", visainfo);
			modelview.addObject("search_value", search);
			modelview.addObject("user", user);
			modelview.addObject("category",category);
			modelview.addObject("idd", idd);
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("documents",doc);
//	jeen		modelview.addObject("rid",sav_id);
			modelview.addObject("cancell",cancelInfo);
			modelview.addObject("applicant",applicant);
			return modelview;
		}
		}
		else
		{
		Long can_i=cancelInfo.getId();
		System.out.println("POSTING in preview"+can_i);
		if(can_i!=null)
			{
				String officer = cancelInfo.getOfficer_name();
				String remark = cancelInfo.getRemarks();
				String old_remark = cancelInfo.getRemark_details();
				StringBuilder builder = new StringBuilder();
				// cancelInfo.setRemark_details(" "+remark+" "+"officer:"+officer+"
				// "+"Date:"+da+ builder.append("\n")+ old_remark);
				cancelInfo.setRemark_details("" + remark + " - Officer: " + officer + " - Date: " + da
						+ ",Status:Cancel New" + builder.append("\n") + old_remark);
				visacancelservice.updateVisaCancel(cancelInfo);
				ModelAndView modelview = new ModelAndView("visa-cancellation-application-submit");
				List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
				// String webappRoot = servletContext.getRealPath("/resources/images/");
				String uploadpath = MediaPath.UploadPath;
				for (int i = 0; i < files.length; i++) {
					if (!files[i].getOriginalFilename().trim().equals("")) {
						MultipartFile multipart = files[i];
						String filename = multipart.getOriginalFilename();
						try {
							multipart.transferTo(new File(uploadpath + filename));
						} catch (IllegalStateException | IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						DocumentsInfo doc = new DocumentsInfo();
						doc.setDoc_type(doc_type[i]);
						doc.setFile_name(files[i].getOriginalFilename());
						docs.add(doc);
						doc.setCancel_id(can_i);
					}
				}
				if (!docs.isEmpty()) {
					visaapplicationservice.saveDocuments(docs);
				}
				List<DocumentsInfo> rdoc = visacancelservice.getAllDocumentsCancel(can_i);

				List<DocumentsInfo> pdoc = visaapplicationservice.getAllDocuments(idd);
				modelview.addObject("passport_info", passdetails);
				modelview.addObject("passid", passid);
				modelview.addObject("visaid", visaid);
				modelview.addObject("visainfo", visainfo);
				modelview.addObject("search_value", search);
				modelview.addObject("user", user);
				modelview.addObject("category", category);
				modelview.addObject("cancell", cancelInfo);
				modelview.addObject("pdocuments", pdoc);
				modelview.addObject("documents", rdoc);
				modelview.addObject("applicant", applicant);
				modelview.addObject("rid", can_i);
				modelview.addObject("idd", idd);
				return modelview;
			}
		else
		{
			String officer=cancelInfo.getOfficer_name();
			String remark=cancelInfo.getRemarks();
			String old_remark=cancelInfo.getRemark_details();
			StringBuilder builder = new StringBuilder();
			//cancelInfo.setRemark_details(" "+remark+" "+"officer:"+officer+" "+"Date:"+da+ builder.append("\n")+ old_remark);
			//cancelInfo.setRemark_details(""+remark+" - Officer: "+officer+" - Date: "+da+",Status:Cancel New"+builder.append("\n")+old_remark);
			cancelInfo.setRemark_details(""+remark+" "+old_remark+",Status:Cancel New");
			
			cancelInfo.setApplicant_id(idd);
			cancelInfo.setPassport_id(d_id);
			cancelInfo.setVisa_id(vi);
								
		List<DocumentsInfo>pdoc=visaapplicationservice.getAllDocuments(idd);
		ModelAndView modelview=new ModelAndView("visa-cancellation-application-submit");
//		-----------jeen-----------------
				CancelInfo cancelObjs = visacancelservice.getVisaInfo(cancelInfo.getVisa_id());
				Long sav_id = null;
				if (cancelObjs == null) {
					sav_id = visacancelservice.saveVisabyId(cancelInfo);
					modelview.addObject("rid", sav_id);
				} else {
					visacancelservice.updateVisaDateReason(cancelInfo);
					modelview.addObject("rid", cancelObjs.getId());
				}
//		-------------------------------------
//	jeen	Long sav_id=visacancelservice.saveVisabyId(cancelInfo);
		List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
		//String webappRoot = servletContext.getRealPath("/resources/images/");
		String uploadpath=MediaPath.UploadPath;
		for (int i=0;i<files.length;i++){
			if(!files[i].getOriginalFilename().trim().equals("")){
				MultipartFile multipart = files[i];
				String filename = multipart.getOriginalFilename();

				try {
					multipart.transferTo(new File(uploadpath + filename));
				} catch (IllegalStateException | IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				DocumentsInfo doc = new DocumentsInfo();
				doc.setDoc_type(doc_type[i]);
				doc.setFile_name(files[i].getOriginalFilename());
				docs.add(doc);
			    //doc.setApplicant_id(sav_id);
			    doc.setCancel_id(sav_id);
			}
		}
		if(!docs.isEmpty())
		{
			visaapplicationservice.saveDocuments(docs);
		}
		
//		ModelAndView modelview=new ModelAndView("visa-cancellation-application-submit");
		List<DocumentsInfo> doc=visacancelservice.getAllDocumentsCancel(sav_id);
		modelview.addObject("passport_info", passdetails);
		modelview.addObject("passid", passid);
		modelview.addObject("visaid", visaid);
		modelview.addObject("visainfo", visainfo);
		modelview.addObject("search_value", search);
		modelview.addObject("user", user);
		modelview.addObject("category",category);
		modelview.addObject("idd", idd);
		modelview.addObject("pdocuments", pdoc);
		modelview.addObject("documents",doc);
//		modelview.addObject("rid",sav_id);
		modelview.addObject("cancell",cancelInfo);
		modelview.addObject("applicant",applicant);
		return modelview;
		}	
	}
}
	
	@RequestMapping(value = "/application/{rid}/preview/submit", method = RequestMethod.POST)
	public ModelAndView cancel_submit(@RequestParam(value = "visaid", required = false, defaultValue = "") Long visaid,
			@RequestParam(value = "passid", required = false, defaultValue = "") Long passid,
			@ModelAttribute("cancell") @Valid CancelInfo cancelInfo, @PathVariable Long rid, HttpServletRequest request,
			BindingResult result) {
		System.out.println(
				"-------------------------------/application/{rid}/preview/submit-------------------------------------------");
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		Roles role = authenticationService.get_role(user.getRole_id());
		VisaInfo visainfo = new VisaInfo();
		PassportInfo passdetails = new PassportInfo();
		CancelInfo cancelObj = new CancelInfo();
		cancelObj.setCancel_requestdate(cancelInfo.getCancel_requestdate());
		cancelObj.setCancelled_date(cancelInfo.getCancelled_date());
		cancelObj.setReason(cancelInfo.getReason());
		cancelObj.setRemark_details(cancelInfo.getRemark_details());
		cancelObj.setRemarks(cancelInfo.getRemarks());
		if (visaid != null) {
			visainfo = visaapplicationservice.visadetails(visaid);
		}
		if (passid != null) {
			passdetails = renewalservice.getPassportDetailsbyId(passid);
			System.out.println("passnum" + passdetails.getPassport_num());
		}
		ModelAndView modelandview = new ModelAndView(
				"redirect:/visa/cancel/listapplications?visaid=" + visaid + "&passid=" + passid);
		// modelandview.addObject("visaid", visaid);
		ApplicantInfo applicant = visaapplicationservice.getapplicant(cancelInfo.getApplicant_id());
		CancelInfo cancels = visacancelservice.cancel(rid);
		String user_name = cancelInfo.getOfficer_name();
		// if(user_name.equals("director"))
		if (role.getRole_name().equals("director")) {
			int dir_approve = cancelInfo.getDirector_approve();
			if (dir_approve == 0) {
				cancels.setCancel_requestdate(cancelObj.getCancel_requestdate());
				cancels.setCancelled_date(cancelObj.getCancelled_date());
				cancels.setReason(cancelObj.getReason());
				cancels.setRemark_details(cancelObj.getRemark_details());
				cancels.setRemarks(cancelObj.getRemarks());
				cancels.setStatus("cancelled");
				// applicant.getVisainfo().setIs_cancelled(1);
				visainfo.setIs_cancelled(1);
				visacancelservice.updatevisainfo(visainfo);
				// visaapplicationservice.updateApplicant(applicant);
			} else {
				cancels.setStatus("Rejected");
			}

			logger.info("*********************************** DIRECTOR CANCELLATION submitted  BY:::" + user.getName()
					+ "STATUS:::" + cancels.getStatus() + "*****************************************");
		} else {
			cancels.setCancel_requestdate(cancelObj.getCancel_requestdate());
			cancels.setCancelled_date(cancelObj.getCancelled_date());
			cancels.setReason(cancelObj.getReason());
			cancels.setRemark_details(cancelObj.getRemark_details());
			cancels.setRemarks(cancelObj.getRemarks());
			cancels.setStatus("pending_approval");
		}

		if (result.hasErrors()) {
			System.out.println("System has errors" + result.toString());
			System.out.println("Applicant is " + cancelInfo.toString());
			return new ModelAndView("visa-cancellation-application");
		}
		visacancelservice.updateVisaCancel(cancels);
		logger.info("*********************************** CANCELLATION REQUEST submitted  BY:::" + user.getName()
				+ "STATUS:::" + cancels.getStatus() + "*****************************************");

		return modelandview;

	}
	
	@RequestMapping(value="/application/{idd}/{status}/{rid}", method=RequestMethod.GET)
	public ModelAndView cancel_director_approval(@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid,@PathVariable Long idd, @PathVariable String status,@PathVariable Long rid, HttpServletRequest request)
	{
		System.out.println("PENDING APPROVAL"+idd+"==/application/{idd}/{status}/{rid}");
		
		VisaInfo visainfo = new VisaInfo();
		PassportInfo passdetails=new PassportInfo();

	 if(visaid!=null)
	 {
			 visainfo=visaapplicationservice.visadetails(visaid);

	 }
	 
	 if(passid!=null){
		  passdetails=renewalservice.getPassportDetailsbyId(passid);
		  System.out.println("passnum"+passdetails.getPassport_num());
	 }
		 System.out.println("Visa number:"+visainfo.getVisa_number());
		
		
		
		CancelInfo cancelInfo=visacancelservice.cancel(idd);
		ApplicantInfo applicant=visaapplicationservice.getapplicant(cancelInfo.getApplicant_id());
		Long category_id = applicant.getVisainfo().getCategory();
		String category=visaapplicationservice.getCategorybyName(category_id);
		
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		
		System.out.println("inside checking");
		
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		
		System.out.println("USER_NAME"+users);
		
		Date d= new Date();
		
		String remarks= cancelInfo.getRemarks();
		String officer=cancelInfo.getOfficer_name();
		String old_remarks=cancelInfo.getRemark_details();
		
		StringBuilder builder = new StringBuilder();
		
		//cancelInfo.setRemark_details(" "+remarks+" "+"officer:"+officer+" "+"Date:"+d+ builder.append("\n")+ old_remarks);

		
		
		List<String> name=authenticationService.getNames();
		System.out.println("NAMES:"+name);
		
		
		String officer_name= applicant.getOfficer_name();
		List<Users> names=authenticationService.getNamesof(officer_name,5);
		System.out.println("names"+names.toString());
		
		//if(status.trim().equals("pending_approval"))
		//{
			
			
			System.out.println("gggggggggg");
			
			System.out.println("cancel info  pass aid in director sumit:"+cancelInfo.getPassport_id());
					
					System.out.println("cancel info  visa id in director sumit:"+cancelInfo.getVisa_id());
					
					System.out.println("cancel info  id in director sumit:"+cancelInfo.getId());
					
		
			
			System.out.println("applicant id in cancel submit:"+rid);
			List<DocumentsInfo> pdoc=visaapplicationservice.getAllDocuments(rid);
			
			List<DocumentsInfo> doc=visacancelservice.getAllDocumentsCancel(idd);
			System.out.println("doc value:"+pdoc.toString());
			
			ModelAndView modelview=new ModelAndView("visa-cancellation-application-approval");
			modelview.addObject("passid", passid);
			modelview.addObject("passport_info", passdetails);
			modelview.addObject("visaid", visaid);
			modelview.addObject("visainfo", visainfo);
			modelview.addObject("category",category);
			modelview.addObject("user", user);
			modelview.addObject("cancellinfo",cancelInfo);
			modelview.addObject("id", idd);
			modelview.addObject("pdocuments",pdoc);
			modelview.addObject("documents",doc);
		
			modelview.addObject("applicant",applicant);
			modelview.addObject("status",status);
			System.out.println("STATUS:"+status);
			modelview.addObject("username", user.getName());
			//modelview.addObject("username", names);			
			logger.info("****************************************PENDING APPROVAL AFTER CLERK REQUEST GET BY:::"+user.getName()+"STATUS:::"+cancelInfo.getStatus()+"**********************************************************");
			return modelview;
		
		
	}
	@RequestMapping(value="/application/{id}/{status}/{rid}/preview", method=RequestMethod.POST)
	public ModelAndView director_approval_preview(@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid,@ModelAttribute ("cancellinfo") @Valid CancelInfo cancelInfo, @PathVariable Long id, @PathVariable String status,@PathVariable Long rid, BindingResult result,HttpServletRequest request)
	{
		System.out.println("PPPPPPPPPP---/application/{id}/{status}/{rid}/preview");
		
		VisaInfo visainfo = new VisaInfo();
		PassportInfo passdetails=new PassportInfo();

	 if(visaid!=null)
	 {
			 visainfo=visaapplicationservice.visadetails(visaid);

	 }
	 
	 if(passid!=null){
		  passdetails=renewalservice.getPassportDetailsbyId(passid);
		  System.out.println("passnum"+passdetails.getPassport_num());
	 }
		 System.out.println("Visa number:"+visainfo.getVisa_number());
		
		
        System.out.println("cancel info  pass aid in director sumit:"+cancelInfo.getPassport_id());
		
		System.out.println("cancel info  visa id in director sumit:"+cancelInfo.getVisa_id());
		
		System.out.println("cancel info  id in director sumit:"+cancelInfo.getId());
		
		
		
		
		System.out.println("insude preview approval"+cancelInfo.getDirector_approve());
		
		List<DocumentsInfo> pdoc=visaapplicationservice.getAllDocuments(rid);
		
		List<DocumentsInfo> doc=visacancelservice.getAllDocumentsCancel(id);
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		
		
		CancelInfo cancel=visacancelservice.cancel(id);
			if(result.hasErrors())
			{
				System.out.println("errors:"+result.toString());
			}
			System.out.println("approval preview"+cancelInfo.getDirector_approve());
			ModelAndView modelview=new ModelAndView("visa-cancellation-application-approval-preview");
			//cancelInfo=visacancelservice.cancel(id);
			ApplicantInfo applicant=visaapplicationservice.getapplicant(cancelInfo.getApplicant_id());
			Long category_id = applicant.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName(category_id);
			modelview.addObject("passid", passid);
			modelview.addObject("passport_info", passdetails);
			modelview.addObject("visaid", visaid);
			modelview.addObject("visainfo", visainfo);
			modelview.addObject("user", user);
			modelview.addObject("category",category);
			modelview.addObject("cancellinfo",cancelInfo);
			modelview.addObject("id", id);
			modelview.addObject("applicant",applicant);
		    modelview.addObject("pdocuments", pdoc);
		    modelview.addObject("documents",doc);
		
			Long cancel1=	cancelInfo.getId();//cancel id
			System.out.println("CAN Id:"+cancel1);
			logger.info("****************************************PENDING APPROVAL preview AFTER CLERK REQUEST GET BY:::"+user.getName()+"STATUS:::"+cancelInfo.getStatus()+"**********************************************************");

			return modelview;
		

		
	}
	
	@RequestMapping(value="/application/{id}/{status}/preview/submit", method=RequestMethod.POST)
	public ModelAndView director_approval_submit(@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid,@ModelAttribute ("cancellinfo") @Valid CancelInfo cancelInfo, @PathVariable Long id, @PathVariable String status, BindingResult result)
	{
		
		System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA --/application/{id}/{status}/preview/submit");
		
		VisaInfo visainfo = new VisaInfo();
		PassportInfo passdetails=new PassportInfo();

	 if(visaid!=null)
	 {
			 visainfo=visaapplicationservice.visadetails(visaid);

	 }
	 
	 if(passid!=null){
		  passdetails=renewalservice.getPassportDetailsbyId(passid);
		  System.out.println("passnum"+passdetails.getPassport_num());
	 }
		
	 //cancelInfo=visacancelservice.cancel(id);
	//Long app_id=cancelInfo.getApplicant_id();
		
		//Long vid=cancelInfo.getVisa_id();
		//Long pid=cancelInfo.getPassport_id();
		System.out.println("cancel info  pass aid in director sumit:"+cancelInfo.getPassport_id());
		
		System.out.println("cancel info  visa id in director sumit:"+cancelInfo.getVisa_id());
		
		System.out.println("cancel info  id in director sumit:"+cancelInfo.getId());
		
	 System.out.println("cancel info applicant id:"+cancelInfo.getApplicant_id());
	 
		if(status.trim().equals("pending_approval"))
		{
			
			System.out.println("submit:"+cancelInfo.getDirector_approve());
			if(result.hasErrors())
			{
				System.out.println("System has errors"+result.toString());
				
			}
			int dir_approve=cancelInfo.getDirector_approve();
			
			ApplicantInfo applicant=visaapplicationservice.getapplicant(cancelInfo.getApplicant_id());
			
			//cancelInfo=visacancelservice.cancel(id);
			ModelAndView modelview=new ModelAndView("redirect:/visa/cancel/listapplications?status=null&visaid="+visaid+"&passid="+passid);
		
		/*	if(dir_approve == 0)
			{
				cancelInfo.setStatus("cancelled");
			}
			else if(dir_approve == 1)
			{
				cancelInfo.setStatus("Rejected");
			}
			else
			{
				cancelInfo.setStatus("need_dtl");
			}*/
			
			if(dir_approve == 0)
			{
				cancelInfo.setStatus("cancelled");
				visainfo.setIs_cancelled(1);
				visacancelservice.updatevisainfo(visainfo);
				
				//applicant.getVisainfo().setIs_cancelled(1);
				//visaapplicationservice.updateApplicant(applicant);
			}
			/*else if(dir_approve == 1)
			{
				cancelInfo.setStatus("Rejected");
			}*/
			else
			{
				cancelInfo.setStatus("Rejected");
			}
			
		
		    System.out.println("inside else");
			System.out.println("Applicant id:"+id);//applicant id
			//cancelInfo.setApplicant_id(app_id);
			//cancelInfo.setVisa_id(vid);
		    //cancelInfo.setPassport_id(pid);
			//modelview.addObject("id",id);
			Date d= new Date();
			
			String remarks= cancelInfo.getRemarks();
			String officer=cancelInfo.getOfficer_name();
			String old_remarks=cancelInfo.getRemark_details();
			
			StringBuilder builder = new StringBuilder();
			
			cancelInfo.setRemark_details(" "+remarks+" "+"officer:"+officer+" "+"Date:"+d+",Status:Pending Final Approval"+ builder.append("\n")+ old_remarks);
			visacancelservice.updateVisaCancel(cancelInfo);
			//modelview.addObject("status",status);
			logger.info("****************************************PENDING APPROVAL preview AFTER CLERK REQUEST SUBMITTED BY:::"+officer+"STATUS:::"+cancelInfo.getStatus()+"**********************************************************");

			return modelview;
			}

		

		return new ModelAndView("visa-cancellation-application-approval");
		
	
		
	}
	
	/* Cancel View*/
	
	@RequestMapping(value="/view/{id}/{rid}", method=RequestMethod.GET)
    public ModelAndView viewRenewal(@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid,@PathVariable Long id,@PathVariable Long rid,HttpServletRequest request) {
		
		VisaInfo visainfo = new VisaInfo();
		PassportInfo passdetails=new PassportInfo();

	 if(visaid!=null)
	 {
			 visainfo=visaapplicationservice.visadetails(visaid);

	 }
	 
	 if(passid!=null){
		  passdetails=renewalservice.getPassportDetailsbyId(passid);
		  System.out.println("passnum"+passdetails.getPassport_num());
	 }
		
		System.out.println("inside cancel view");
        ModelAndView modelAndView = new ModelAndView("cancel_view");
        List<DocumentsInfo> doc=visacancelservice.getAllDocumentsCancel(id);
        System.out.println("Integer id is "+id);
        Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
        List<DocumentsInfo> pdoc=visaapplicationservice.getAllDocuments(rid);
        
        CancelInfo cancelInfo=visacancelservice.cancel(id);
        System.out.println("************************************************************************************");
        System.out.println("APPLICANT ID IN CANCEL INFO:::"+cancelInfo.getApplicant_id());
        System.out.println("************************************************************************************");
        ApplicantInfo applicant = visaapplicationservice.getapplicant(cancelInfo.getApplicant_id());
        Long category_id = applicant.getVisainfo().getCategory();
		String category=visaapplicationservice.getCategorybyName(category_id);
		modelAndView.addObject("passid", passid);
		modelAndView.addObject("passport_info", passdetails);
		modelAndView.addObject("visaid", visaid);
		modelAndView.addObject("visainfo", visainfo);
		modelAndView.addObject("user", user);
		modelAndView.addObject("category", category);
        modelAndView.addObject("documents",doc);
        modelAndView.addObject("pdocuments",pdoc);
        modelAndView.addObject("id", id);
        modelAndView.addObject("applicant", applicant);
        modelAndView.addObject("cancell",cancelInfo);
        return modelAndView;
    }
	
	
	//Report 
	
	@RequestMapping(value="/cancel_list_report", method=RequestMethod.GET)
	@ResponseBody
	public ModelAndView cancel_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes)
	{
		Long user_id = (Long) request.getSession().getAttribute("USERID");
		Users user = authenticationService.getuser(user_id);
		System.out.println("inside checking");
		Roles role = authenticationService.get_role(user.getRole_id());
		String users=user.getName();
		System.out.println("USER_NAME"+users);
		List<Users> names=authenticationService.getNamesof();
		role.getRole_name();
		List<CancelInfo> cancel_list=visacancelservice.listbydate(offset, maxResults, param1, param2);
		Long c=(long) cancel_list.size();
		if(c==0)
		{
			System.out.println("inside zero");
			model.addAttribute("message", "No Records Found!");
			//attributes.addFlashAttribute("message","No Records Found.");
		}
		System.out.println("size is"+c);
		
		model.addAttribute("user", user);
		model.addAttribute("count",c);
		model.addAttribute("offset", offset);
		model.addAttribute("username", names);	
		model.addAttribute("applicantlist", cancel_list);
		model.addAttribute("role", role);
		ModelAndView modelview = new ModelAndView("report/cancel_report");
		return modelview;
		
	}
	
	
}