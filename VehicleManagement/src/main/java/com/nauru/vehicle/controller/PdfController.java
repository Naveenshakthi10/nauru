package com.nauru.vehicle.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nauru.vehicle.model.AppMaster;
import com.nauru.vehicle.model.AppMeta;
import com.nauru.vehicle.model.InvoiceInfo;
import com.nauru.vehicle.model.PaymentInfo;
import com.nauru.vehicle.model.RentalInfo;
import com.nauru.vehicle.model.ownerDetails;
import com.nauru.vehicle.model.vehicleInfo;
import com.nauru.vehicle.service.ApplicationService;
import com.nauru.vehicle.service.InvoiceService;
import com.nauru.vehicle.service.ReportService;

@Controller
@RequestMapping("/pdf")
public class PdfController {

	@Autowired
	ReportService reportService;

	@Autowired
	ApplicationService appService;

	@Autowired
	private InvoiceService invoiceservice;

	/*
	 * @RequestMapping(value = "/generatePDF", method = RequestMethod.GET) public
	 * String preparePDF(final HttpServletRequest request, final HttpServletResponse
	 * response) { ServletOutputStream os = null; try {
	 * 
	 * //Data data = new
	 * Data("8596582","CHANDRA SHEKHAR","03/30/2016","$2,000.00","1005205",
	 * //"452562"); StringTemplate page = getStringTemplate();
	 * //page.setAttribute("data",data);
	 * 
	 * String content = page.toString(); final HtmlCleaner htmlCleaner = new
	 * HtmlCleaner(); final TagNode tagNode = htmlCleaner.clean(content); content =
	 * htmlCleaner.getInnerHtml(tagNode); os = response.getOutputStream(); Document
	 * document = null; document = new Document(PageSize.A4); final
	 * ByteArrayOutputStream baos = new ByteArrayOutputStream(); final PdfWriter
	 * writer = PdfWriter.getInstance(document, baos); document.open(); final
	 * HtmlPipelineContext htmlContext = new HtmlPipelineContext();
	 * htmlContext.setTagFactory(Tags.getHtmlTagProcessorFactory()); final
	 * CSSResolver cssResolver =
	 * XMLWorkerHelper.getInstance().getDefaultCssResolver(true); final Pipeline<?>
	 * pipeline = new CssResolverPipeline(cssResolver, new HtmlPipeline(htmlContext,
	 * new PdfWriterPipeline(document, writer))); final XMLWorker worker = new
	 * XMLWorker(pipeline, true); final XMLParser parser = new XMLParser(worker);
	 * try { parser.parse(new StringReader(content)); } catch (final Exception e) {
	 * e.printStackTrace();
	 * 
	 * } document.close();
	 * response.setContentType("Content-Type: text/html; charset=UTF-8");
	 * response.addHeader( "Content-Disposition",
	 * "attachment; filename=employee_details.pdf");
	 * response.setContentLength(baos.size()); baos.writeTo(os); } catch (final
	 * IOException | DocumentException e) { ((Throwable) e).printStackTrace(); }
	 * finally { try { if (os != null) { os.flush(); os.close(); } } catch (final
	 * IOException e) { e.printStackTrace(); } } return null;
	 * 
	 * }
	 * 
	 * StringTemplate getStringTemplate() { final StringTemplateGroup group = new
	 * StringTemplateGroup("Generators"); return
	 * group.getInstanceOf("reg_pdfTemplate"); }
	 */

	@RequestMapping(value = "/downloadExcel", method = RequestMethod.GET)
	public HttpEntity<byte[]> downloadExcel(HttpServletResponse response) {
		ResponseEntity<byte[]> responses = null;
		File fileName = null;
//		 String staDate ="2018-10-01";
//		 String endDate ="2018-10-30";
		try {

			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			LocalDate localDate = LocalDate.now();
			// --------------created tem file excel------------------------
			fileName = File.createTempFile("arun", ".xlsx");
			FileOutputStream fos = new FileOutputStream(fileName);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("fund");
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFFont my_font = workbook.createFont();
			/* set the weight of the font */
			my_font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style.setFont(my_font);
			String[] head = { "Date   ", "Vehicle Make", "Vehicle Model", "Body Type", "Year of Manufacture",
					"Registration Type", "Registration Classification", "Insurance Type", "Insurance Classification",
					"Colour", "Fuel Type", "VIN Number", "Chasis Number", "Engine Number", "Frame Number",
					"Engine Size", "Register Number", "Vehicle Purpose", "Organisation", "Owner/Organisation Name",
					"Address", "Phone", "Registration Fees", "Insurance premium", "Total Other Fees", "Total amount",
					"Receipt Number", "Policy Number", "Application Type", "Application Status", "Issued Date",
					"Valid UpTo", "Invoice Number" };
			Row row = sheet.createRow(0);
			for (int i = 0; i < head.length; i++) {
				Cell cell01 = row.createCell(i);
				cell01.setCellValue(head[i]);
				cell01.setCellStyle(my_style);
				sheet.autoSizeColumn(i);
			}

			List<Object[]> vehe = reportService.getDailyReportWithInvoice(dtf.format(localDate));
			System.out.println("object size:" + vehe.size());
			int i = 1;

			for (Object[] objects : vehe) {
				double otherfee = 0;
				if (objects[27] != null) {
					otherfee = Double.parseDouble(objects[27].toString());
				}
				System.out.println("other fee is " + otherfee);

				double totalamount = Double.parseDouble(objects[22].toString())
						+ Double.parseDouble(objects[21].toString()) + otherfee;
				// String model = ((String) objects[0]);
				row = sheet.createRow(i++);
				Cell cell0 = row.createCell(0);
				DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
				Date date = inputFormat.parse(objects[0].toString());
				// Format date into output format
				DateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");
				String outputString = outputFormat.format(date);
				cell0.setCellValue(outputString);
				cell0 = row.createCell(1);
				cell0.setCellValue(objects[1].toString());
				cell0 = row.createCell(2);
				cell0.setCellValue(objects[2].toString());
				cell0 = row.createCell(3);
				cell0.setCellValue((objects[3] == null) ? " " : objects[3].toString());
				cell0 = row.createCell(4);
				cell0.setCellValue((objects[4] == null) ? " " : objects[4].toString());
				cell0 = row.createCell(5);
				// cell0.setCellValue(objects[5].toString());foreign
				// cell0 = row.createCell(6);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[6].toString())).getVehicleType());
				cell0 = row.createCell(6);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[6].toString())).getClassification());
				cell0 = row.createCell(7);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[7].toString())).getVehicleType());
				cell0 = row.createCell(8);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[7].toString())).getClassification());
				cell0 = row.createCell(9);
				cell0.setCellValue(objects[8].toString());
				cell0 = row.createCell(10);
				cell0.setCellValue((objects[9] == null) ? " " : objects[9].toString());
				cell0 = row.createCell(11);
				cell0.setCellValue((objects[10] == null) ? " " : objects[10].toString());
				cell0 = row.createCell(12);
				cell0.setCellValue((objects[11] == null) ? " " : objects[11].toString());
				cell0 = row.createCell(13);
				cell0.setCellValue((objects[12] == null) ? " " : objects[12].toString());
				cell0 = row.createCell(14);
				cell0.setCellValue((objects[13] == null) ? " " : objects[13].toString());
				cell0 = row.createCell(15);
				cell0.setCellValue((objects[14] == null) ? " " : objects[14].toString());
				cell0 = row.createCell(16);
				cell0.setCellValue((objects[15] == null) ? " " : objects[15].toString());
				cell0 = row.createCell(17);
				cell0.setCellValue((objects[16] == null) ? " " : objects[16].toString());
				cell0 = row.createCell(18);
				cell0.setCellValue((objects[17].equals(0)) ? "NO" : "YES");
				cell0 = row.createCell(19);
				cell0.setCellValue((objects[18] == null) ? " " : objects[18].toString());
				cell0 = row.createCell(20);
				cell0.setCellValue((objects[19] == null) ? " " : objects[19].toString());
				cell0 = row.createCell(21);
				cell0.setCellValue((objects[20] == null) ? " " : objects[20].toString());
				cell0 = row.createCell(22);
				cell0.setCellValue((objects[21] == null) ? " " : objects[21].toString());
				cell0 = row.createCell(23);
				cell0.setCellValue((objects[22] == null) ? " " : objects[22].toString());

				cell0 = row.createCell(24);
				cell0.setCellValue((objects[27] == null) ? "0" : objects[27].toString());
				cell0 = row.createCell(25);
				cell0.setCellValue(totalamount + "");

				cell0 = row.createCell(27);
				cell0.setCellValue((objects[26] == null) ? " " : objects[26].toString());

				cell0 = row.createCell(29);

				if (objects[30].equals(0)) {
					if (objects[24] != null)
						if (objects[24].equals(0)) {
							cell0.setCellValue("New Application");
						} else if (objects[24].equals(1)) {
							cell0.setCellValue("Supervisor Verification");
						} else if (objects[24].equals(2)) {
							cell0.setCellValue("Manager Approval");
						} else if (objects[24].equals(3)) {
							cell0.setCellValue("Generate Invoice ");
						} else if (objects[24].equals(4)) {
							cell0.setCellValue("Invoiced ");
						} else if (objects[24].equals(5)) {
							cell0.setCellValue("Generate Certificate");
						} else if (objects[24].equals(6)) {
							cell0.setCellValue("Issued");
						} else if (objects[24].equals(7)) {
							cell0.setCellValue("Rejected");
						} else if (objects[24].equals(8) || objects[23].equals(9)) {
							cell0.setCellValue("Need Further Details");
						} else if (objects[24].equals(10)) {
							cell0.setCellValue("Expired");
						}
				} else {
					cell0.setCellValue("Cancelled");
				}
				cell0 = row.createCell(28);
				if (objects[25].equals("newapplication")) {
					cell0.setCellValue("New Application");
				} else if (objects[25].equals("renewal")) {
					cell0.setCellValue("Renewal");
				} else if (objects[25].equals("exchange")) {
					cell0.setCellValue("Exchange");
				} else if (objects[25].equals("transfer")) {
					cell0.setCellValue("Transfer");
				}
				cell0 = row.createCell(30);
				date = inputFormat.parse(objects[28].toString());
				cell0.setCellValue(outputFormat.format(date));

				cell0 = row.createCell(31);
				date = inputFormat.parse(objects[29].toString());
				cell0.setCellValue(outputFormat.format(date));
				cell0 = row.createCell(26);
				cell0.setCellValue(objects[31].toString());
				cell0 = row.createCell(32);
				cell0.setCellValue((objects[31] == null) ? " " : objects[31].toString());
				// cell0.setCellValue((objects[28]==null)? "":objects[28].toString());
			}
			workbook.write(fos);
			fos.flush();
			fos.close();
			byte[] data = Files.readAllBytes(fileName.toPath());
			// --------------return excel dowload------------------------
			HttpHeaders header = new HttpHeaders();
			header.setContentType(
					new MediaType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
			header.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Daily_Report.xlsx");
			header.setCacheControl("must-revalidate, post-check=0, pre-check=0");
			responses = new ResponseEntity<>(data, header, HttpStatus.OK);
			System.out.println(fileName.getPath() + "haiii....Done");

//		    			 List<Object> list = getHouseInfo();
//		    			 for (int i=0; i<list.size; i++){
//		    			    Object[] row = (Object[]) list.get(i);
//		    			    System.out.println("Element "+i+Arrays.toString(row));
//		    			 }

		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return responses;
	}

//  ***********************************************written by Jeen**********************
//  public ModelAndView unpaidInvoiceWordReport(HttpServletResponse response,@RequestParam(value="type",required=false,defaultValue="all")String type,@RequestParam(value="ownerName",required=false,defaultValue="all")String ownerName)
	@RequestMapping(value = "/unpaidInvoiceWordReport", method = RequestMethod.GET)
	public ModelAndView unpaidInvoiceWordReport(@RequestParam String type, @RequestParam String ownerName) {
		ModelAndView mv = new ModelAndView();
		List<InvoiceInfo> invoiceInfo = invoiceservice.getInvoiceInfoForWordReport(ownerName);
//    	mv.setViewName("");
		mv.addObject("Invoice", invoiceInfo);
		mv.setViewName("report/unpaidInvoiceWord2");
		return mv;
	}

	@RequestMapping(value = "/paymentReportIncoice", method = RequestMethod.GET)
	public HttpEntity<byte[]> getPaymentReport(HttpServletResponse response,
			@RequestParam(value = "fromDate", required = false, defaultValue = "all") String fromdate,
			@RequestParam(value = "status", required = false, defaultValue = "all") String status,
			@RequestParam(value = "toDate", required = false, defaultValue = "all") String todate) {
		ResponseEntity<byte[]> responses = null;
		File fileName = null;
//		 List<Object[]> vehe;
		try {
			// --------------created tem file excel------------------------
			fileName = File.createTempFile("jeen", ".xlsx");

			FileOutputStream fos = new FileOutputStream(fileName);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("fund");
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFFont my_font = workbook.createFont();
			/* set the weight of the font */
			my_font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style.setFont(my_font);

//	              ***************own write& Comment Jeen********************
			Row row = sheet.createRow(0);
			if (status.equals("1")) {
				String[] head = { "Invoice Number", "Owner", "Receipt Number", "Total Amount", "Registration Type",
						"Status" };

				for (int i = 0; i < head.length; i++) {
					Cell cell01 = row.createCell(i);
					cell01.setCellValue(head[i]);
					cell01.setCellStyle(my_style);
					sheet.autoSizeColumn(i);
				}
				List<Object[]> vehe = reportService.getinvoicePaidUnpaid(fromdate, todate, status);

				int i = 1;
				for (Object[] objects : vehe) {
					double otherfee = 0;

					if (objects[5].toString().equals(status)) {

						row = sheet.createRow(i++);
						Cell cell0 = row.createCell(0);
						cell0.setCellValue((objects[0] == null) ? " " : objects[0].toString());
						cell0 = row.createCell(1);
						cell0.setCellValue((objects[1] == null) ? " " : objects[1].toString());

						if (status.equals("1")) {
							cell0 = row.createCell(2);
							cell0.setCellValue((objects[2] == null) ? " " : objects[2].toString());
						}
						cell0 = row.createCell(3);
						cell0.setCellValue((objects[3] == null) ? " " : objects[3].toString());
						cell0 = row.createCell(4);
						cell0.setCellValue((objects[4] == null) ? " " : objects[4].toString());
						cell0 = row.createCell(5);
						if (objects[5].toString().equals("1")) {
							String cellIf = "Paid";
							cell0.setCellValue(cellIf);
						} else {
							String cellIf = "Unpaid";
							cell0.setCellValue(cellIf);
						}
					}

				}
			} else {
				String[] head = { "Invoice Number", "Owner", "Total Amount", "Registration Type", "Status" };

				for (int i = 0; i < head.length; i++) {
					Cell cell01 = row.createCell(i);
					cell01.setCellValue(head[i]);
					cell01.setCellStyle(my_style);
					sheet.autoSizeColumn(i);
				}
				List<Object[]> vehe = reportService.getinvoicePaidUnpaid(fromdate, todate, status);

				int i = 1;
				for (Object[] objects : vehe) {
					double otherfee = 0;
					if (objects[5].toString().equals(status)) {
						row = sheet.createRow(i++);
						Cell cell0 = row.createCell(0);
						cell0.setCellValue((objects[0] == null) ? " " : objects[0].toString());
						cell0 = row.createCell(1);
						cell0.setCellValue((objects[1] == null) ? " " : objects[1].toString());

//						        cell0 = row.createCell(2);
//						        cell0.setCellValue((objects[3]==null)? " ":objects[3].toString());

						cell0 = row.createCell(2);
						cell0.setCellValue((objects[3] == null) ? " " : objects[3].toString());
						cell0 = row.createCell(3);
						cell0.setCellValue((objects[4] == null) ? " " : objects[4].toString());

						cell0 = row.createCell(4);
						if (objects[5].toString().equals("1")) {
							String cellIf = "Paid";
							cell0.setCellValue(cellIf);
						} else {
							String cellIf = "Unpaid";
							cell0.setCellValue(cellIf);
						}
					}
				}
			}

			workbook.write(fos);
			fos.flush();
			fos.close();

//			        
			byte[] data = Files.readAllBytes(fileName.toPath());
			// --------------return excel dowload------------------------
			HttpHeaders header = new HttpHeaders();
			header.setContentType(
					new MediaType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet"));

			if (status.equals("0")) {
				header.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Unpaid_Report.xlsx");
			}

			if (status.equals("1")) {
				header.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Paid_Report.xlsx");
			}

			header.setCacheControl("must-revalidate, post-check=0, pre-check=0");
			responses = new ResponseEntity<>(data, header, HttpStatus.OK);
			System.out.println(fileName.getPath() + "haiii....Done");

		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
//
		return responses;
	}
//  *******************************************************************************************

//	==

	@RequestMapping(value = "/getMonthlyReport", method = RequestMethod.GET)
	public HttpEntity<byte[]> getMonthlyReport(HttpServletResponse response,
			@RequestParam(value = "fromDate") String fromDate, @RequestParam(value = "toDate") String toDate) {
		ResponseEntity<byte[]> responses = null;
		File fileName = null;
		try {

			// --------------created tem file excel------------------------
			fileName = File.createTempFile("arun", ".xlsx");

			FileOutputStream fos = new FileOutputStream(fileName);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("fund");
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFFont my_font = workbook.createFont();
			/* set the weight of the font */
			my_font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style.setFont(my_font);

			String[] head = { "Date", "Vehicle Make", "Vehicle Model", "Body Type", "Year of Manufacture",
					"Registration Type", "Registration Classification", "Insurance Type", "Insurance Classification",
					"Colour", "Fuel Type", "VIN Number", "Chasis Number", "Engine Number", "Frame Number",
					"Engine Size", "Register Number", "Vehicle Purpose", "Organisation", "Owner/Organisation Name",
					"Address", "Phone  ", "Registration Fees", "Insurance premium", "Total Other Fees", "Total amount",
					"Receipt Number", "Policy Number", "Application Type", "Application Status", "Issued Date",
					"Valid UpTo", "Invoice Number" };
			Row row = sheet.createRow(0);
			for (int i = 0; i < head.length; i++) {
				Cell cell01 = row.createCell(i);
				cell01.setCellValue(head[i]);
				cell01.setCellStyle(my_style);
				sheet.autoSizeColumn(i);
			}

			List<Object[]> vehe = reportService.getMonthlyReportWithInvoice(fromDate, toDate);

			int i = 1;
			for (Object[] objects : vehe) {
				double otherfee = 0;
				if (objects[27] != null) {
					otherfee = Double.parseDouble(objects[27].toString());
				}
				// double totalamount=0;

				double totalamount = Double.parseDouble(objects[21].toString())
						+ Double.parseDouble(objects[22].toString()) + otherfee;

				// String model = ((String) objects[0]);
				row = sheet.createRow(i++);
				Cell cell0 = row.createCell(0);
				DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
				Date date = inputFormat.parse(objects[0].toString());
				// Format date into output format
				DateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");
				String outputString = outputFormat.format(date);
				cell0.setCellValue(outputString);
				cell0 = row.createCell(1);
				cell0.setCellValue(objects[1].toString());
				cell0 = row.createCell(2);
				cell0.setCellValue(objects[2].toString());
				cell0 = row.createCell(3);
				cell0.setCellValue((objects[3] == null) ? " " : objects[3].toString());
				cell0 = row.createCell(4);
				cell0.setCellValue((objects[4] == null) ? " " : objects[4].toString());
				cell0 = row.createCell(5);
				// cell0.setCellValue(objects[5].toString());
				// cell0 = row.createCell(6);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[6].toString())).getVehicleType());
				cell0 = row.createCell(6);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[6].toString())).getClassification());
				cell0 = row.createCell(7);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[7].toString())).getVehicleType());
				cell0 = row.createCell(8);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[7].toString())).getClassification());
				cell0 = row.createCell(9);
				cell0.setCellValue(objects[8].toString());
				cell0 = row.createCell(10);
				cell0.setCellValue((objects[9] == null) ? " " : objects[9].toString());
				cell0 = row.createCell(11);
				cell0.setCellValue((objects[10] == null) ? " " : objects[10].toString());
				cell0 = row.createCell(12);
				cell0.setCellValue((objects[11] == null) ? " " : objects[11].toString());
				cell0 = row.createCell(13);
				cell0.setCellValue((objects[12] == null) ? " " : objects[12].toString());
				cell0 = row.createCell(14);
				cell0.setCellValue((objects[13] == null) ? " " : objects[13].toString());
				cell0 = row.createCell(15);
				cell0.setCellValue((objects[14] == null) ? " " : objects[14].toString());
				cell0 = row.createCell(16);
				cell0.setCellValue((objects[15] == null) ? " " : objects[15].toString());
				cell0 = row.createCell(17);
				cell0.setCellValue((objects[16] == null) ? " " : objects[16].toString());
				cell0 = row.createCell(18);
				cell0.setCellValue((objects[17].equals(0)) ? "NO" : "YES");
				cell0 = row.createCell(19);
				cell0.setCellValue((objects[18] == null) ? " " : objects[18].toString());
				cell0 = row.createCell(20);
				cell0.setCellValue((objects[19] == null) ? " " : objects[19].toString());
				cell0 = row.createCell(21);
				cell0.setCellValue((objects[20] == null) ? " " : objects[20].toString());
				cell0 = row.createCell(22);
				cell0.setCellValue((objects[21] == null) ? " " : objects[21].toString());
				cell0 = row.createCell(23);
				cell0.setCellValue((objects[22] == null) ? " " : objects[22].toString());
				cell0 = row.createCell(24);
				cell0.setCellValue((objects[27] == null) ? "0" : objects[27].toString());
				cell0 = row.createCell(25);
				cell0.setCellValue(totalamount + "");

				cell0 = row.createCell(26);
				cell0.setCellValue((objects[31] == null) ? " " : objects[31].toString());

				cell0 = row.createCell(27);
				cell0.setCellValue((objects[26] == null) ? "0" : objects[26].toString());

				cell0 = row.createCell(29);
				if (objects[30].equals(0)) {
					if (objects[24] != null)
						if (objects[24].equals(0)) {
							cell0.setCellValue("New Application");
						} else if (objects[24].equals(1)) {
							cell0.setCellValue("Supervisor Verification");
						} else if (objects[24].equals(2)) {
							cell0.setCellValue("Manager Approval");
						} else if (objects[24].equals(3)) {
							cell0.setCellValue("Generate Invoice ");
						} else if (objects[24].equals(4)) {
							cell0.setCellValue("Invoiced ");
						} else if (objects[24].equals(5)) {
							cell0.setCellValue("Generate Certificate");
						} else if (objects[24].equals(6)) {
							cell0.setCellValue("Issued");
						} else if (objects[24].equals(7)) {
							cell0.setCellValue("Rejected");
						} else if (objects[24].equals(8) || objects[23].equals(9)) {
							cell0.setCellValue("Need Further Details");
						} else if (objects[24].equals(10)) {
							cell0.setCellValue("Expired");
						}
				} else {
					cell0.setCellValue("Cancelled");
				}

				cell0 = row.createCell(28);
				if (objects[25].equals("newapplication")) {
					cell0.setCellValue("New Application");
				} else if (objects[25].equals("renewal")) {
					cell0.setCellValue("Renewal");
				} else if (objects[25].equals("exchange")) {
					cell0.setCellValue("Exchange");
				} else if (objects[25].equals("transfer")) {
					cell0.setCellValue("Transfer");
				}

				cell0 = row.createCell(30);
				date = inputFormat.parse(objects[28].toString());
				cell0.setCellValue(outputFormat.format(date));

				cell0 = row.createCell(31);
				date = inputFormat.parse(objects[29].toString());
				cell0.setCellValue(outputFormat.format(date));

				cell0 = row.createCell(32);
//				date = inputFormat.parse(objects[29].toString());
//				cell0.setCellValue(outputFormat.format(date));

//				cell0.setCellValue(objects[32].toString());
				cell0.setCellValue((objects[32] == null) ? " " : objects[32].toString());

			}
			workbook.write(fos);
			fos.flush();
			fos.close();

//		        
			byte[] data = Files.readAllBytes(fileName.toPath());
			// --------------return excel dowload------------------------
			HttpHeaders header = new HttpHeaders();
			header.setContentType(
					new MediaType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
			header.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Monthly_Report.xlsx");
			header.setCacheControl("must-revalidate, post-check=0, pre-check=0");
			responses = new ResponseEntity<>(data, header, HttpStatus.OK);
			System.out.println(fileName.getPath() + "haiii....Done");

//		    			 List<Object> list = getHouseInfo();
//		    			 for (int i=0; i<list.size; i++){
//		    			    Object[] row = (Object[]) list.get(i);
//		    			    System.out.println("Element "+i+Arrays.toString(row));
//		    			 }

		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return responses;

	}

//    @RequestMapping(value = "/arr", method = RequestMethod.GET)
//    public ModelAndView downloadExceled(HttpServletResponse response) {
//    	
//    	 String staDate ="2018-10-01";
//		    String endDate ="2018-10-30";
//		return null;
//    	
//    	
//    }
//	
//   
//	public  void createWorkbook(File fileName) throws IOException {
//	    try {
//	        FileOutputStream fos = new FileOutputStream(fileName);
//	        XSSFWorkbook  workbook = new XSSFWorkbook();            
//
//	        XSSFSheet sheet = workbook.createSheet("fund");  
//
//	        Row row = sheet.createRow(0);   
//	        Cell cell0 = row.createCell(0);
//	        cell0.setCellValue("Nav Value");
//
//	        Cell cell1 = row.createCell(1);
//
//	        cell1.setCellValue("Amount Change");       
//
//	        Cell cell2 = row.createCell(2);
//	        cell2.setCellValue("Percent Change");
//
//	        workbook.write(fos);
//	        fos.flush();
//	        fos.close();
//	    } catch (FileNotFoundException e) {
//	        // TODO Auto-generated catch block
//	        e.printStackTrace();
//	    }
//	}

	@RequestMapping(value = "/downloadExcelWithoutInvoice", method = RequestMethod.GET)
	public HttpEntity<byte[]> downloadExcelWithoutInvoice(HttpServletResponse response) {
		ResponseEntity<byte[]> responses = null;
		File fileName = null;
		try {

			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");

			LocalDate localDate = LocalDate.now();

			// --------------created tem file excel------------------------
			fileName = File.createTempFile("arun", ".xlsx");

			FileOutputStream fos = new FileOutputStream(fileName);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("fund");
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFFont my_font = workbook.createFont();
			/* set the weight of the font */
			my_font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style.setFont(my_font);

			String[] head = { "Date", "Vehicle Make", "Vehicle Model", "Body Type", "Year of Manufacture",
					"Registration Type", "Registration Classification", "Insurance Type", "Insurance Classification",
					"Colour", "Fuel Type", "VIN Number", "Chasis Number", "Engine Number", "Frame Number",
					"Engine Size", "Register Number", "Vehicle Purpose", "Organisation", "Owner/Organisation Name",
					"Address", "Phone  ", "Policy Number", "Application Type", "Application Status", "Issued Date",
					"Valid UpTo" };
			Row row = sheet.createRow(0);
			for (int i = 0; i < head.length; i++) {
				Cell cell01 = row.createCell(i);
				cell01.setCellValue(head[i]);
				cell01.setCellStyle(my_style);
				sheet.autoSizeColumn(i);
			}

			List<Object[]> vehe = reportService.getDailyReport(dtf.format(localDate));
			int i = 1;

			for (Object[] objects : vehe) {
				// String model = ((String) objects[0]);
				row = sheet.createRow(i++);
				Cell cell0 = row.createCell(0);
				DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
				Date date = inputFormat.parse(objects[0].toString());
				// Format date into output format
				DateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");
				String outputString = outputFormat.format(date);
				cell0.setCellValue(outputString);
				cell0 = row.createCell(1);
				cell0.setCellValue(objects[1].toString());
				cell0 = row.createCell(2);
				cell0.setCellValue(objects[2].toString());
				cell0 = row.createCell(3);
				cell0.setCellValue((objects[3] == null) ? " " : objects[3].toString());
				cell0 = row.createCell(4);
				cell0.setCellValue((objects[4] == null) ? " " : objects[4].toString());
				cell0 = row.createCell(5);
				// cell0.setCellValue(objects[5].toString());
				// cell0 = row.createCell(6);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[6].toString())).getVehicleType());
				cell0 = row.createCell(6);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[6].toString())).getClassification());
				cell0 = row.createCell(7);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[7].toString())).getVehicleType());
				cell0 = row.createCell(8);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[7].toString())).getClassification());
				cell0 = row.createCell(9);
				cell0.setCellValue(objects[8].toString());
				cell0 = row.createCell(10);
				cell0.setCellValue((objects[9] == null) ? " " : objects[9].toString());
				cell0 = row.createCell(11);
				cell0.setCellValue((objects[10] == null) ? " " : objects[10].toString());
				cell0 = row.createCell(12);
				cell0.setCellValue((objects[11] == null) ? " " : objects[11].toString());
				cell0 = row.createCell(13);
				cell0.setCellValue((objects[12] == null) ? " " : objects[12].toString());
				cell0 = row.createCell(14);
				cell0.setCellValue((objects[13] == null) ? " " : objects[13].toString());
				cell0 = row.createCell(15);
				cell0.setCellValue((objects[14] == null) ? " " : objects[14].toString());
				cell0 = row.createCell(16);
				cell0.setCellValue((objects[15] == null) ? " " : objects[15].toString());
				cell0 = row.createCell(17);
				cell0.setCellValue((objects[16] == null) ? " " : objects[16].toString());
				cell0 = row.createCell(18);
				cell0.setCellValue((objects[17].equals(0)) ? "NO" : "YES");
				cell0 = row.createCell(19);
				cell0.setCellValue((objects[18] == null) ? " " : objects[18].toString());
				cell0 = row.createCell(20);
				cell0.setCellValue((objects[19] == null) ? " " : objects[19].toString());
				cell0 = row.createCell(21);
				cell0.setCellValue((objects[20] == null) ? " " : objects[20].toString());
//			        cell0 = row.createCell(21);
//			        cell0.setCellValue((objects[20]==null)? " ":objects[20].toString());
//			        cell0 = row.createCell(22);
//			        cell0.setCellValue((objects[21]==null)? " ":objects[21].toString());

				cell0 = row.createCell(22);
				cell0.setCellValue((objects[26] == null) ? " " : objects[26].toString());
				cell0 = row.createCell(24);
				if (objects[29].equals(0)) {
					if (objects[24] != null)
						if (objects[24].equals(0)) {
							cell0.setCellValue("New Application");
						} else if (objects[24].equals(1)) {
							cell0.setCellValue("Supervisor Verification");
						} else if (objects[24].equals(2)) {
							cell0.setCellValue("Manager Approval");
						} else if (objects[24].equals(3)) {
							cell0.setCellValue("Generate Invoice ");
						} else if (objects[24].equals(4)) {
							cell0.setCellValue("Invoiced ");
						} else if (objects[24].equals(5)) {
							cell0.setCellValue("Generate Certificate");
						} else if (objects[24].equals(6)) {
							cell0.setCellValue("Issued");
						} else if (objects[24].equals(7)) {
							cell0.setCellValue("Rejected");
						} else if (objects[24].equals(8) || objects[23].equals(9)) {
							cell0.setCellValue("Need Further Details");
						} else if (objects[24].equals(10)) {
							cell0.setCellValue("Expired");
						}
				} else {
					cell0.setCellValue("Cancelled");
				}
				cell0 = row.createCell(23);
				if (objects[25].equals("newapplication")) {
					cell0.setCellValue("New Application");
				} else if (objects[25].equals("renewal")) {
					cell0.setCellValue("Renewal");
				} else if (objects[25].equals("exchange")) {
					cell0.setCellValue("Exchange");
				} else if (objects[25].equals("transfer")) {
					cell0.setCellValue("Transfer");
				}
				cell0 = row.createCell(25);
				date = inputFormat.parse(objects[27].toString());
				cell0.setCellValue(outputFormat.format(date));

				cell0 = row.createCell(26);
				date = inputFormat.parse(objects[28].toString());
				cell0.setCellValue(outputFormat.format(date));
			}
			workbook.write(fos);
			fos.flush();
			fos.close();

//		        
			byte[] data = Files.readAllBytes(fileName.toPath());

			// --------------return excel dowload------------------------
			HttpHeaders header = new HttpHeaders();
			header.setContentType(
					new MediaType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
			header.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Daily_Report.xlsx");
			header.setCacheControl("must-revalidate, post-check=0, pre-check=0");
			responses = new ResponseEntity<>(data, header, HttpStatus.OK);
			System.out.println(fileName.getPath() + "haiii....Done");
			// System.out.println(reportService.getReport(staDate, endDate));

//		    			 List<Object> list = getHouseInfo();
//		    			 for (int i=0; i<list.size; i++){
//		    			    Object[] row = (Object[]) list.get(i);
//		    			    System.out.println("Element "+i+Arrays.toString(row));
//		    			 }

		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return responses;

	}

	// --------------------------------Without invoice detail monthly report

	@RequestMapping(value = "/getMonthlyReportWithotInvoice", method = RequestMethod.GET)
	public HttpEntity<byte[]> getMonthlyReportWithoutInvoce(HttpServletResponse response,
			@RequestParam(value = "fromDate") String fromDate, @RequestParam(value = "toDate") String toDate) {
		ResponseEntity<byte[]> responses = null;
		File fileName = null;
		try {

			// --------------created tem file excel------------------------
			fileName = File.createTempFile("arun", ".xlsx");
			FileOutputStream fos = new FileOutputStream(fileName);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("fund");
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFFont my_font = workbook.createFont();
			/* set the weight of the font */
			my_font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style.setFont(my_font);

			String[] head = { " Date ", "Vehicle Make", "Vehicle Model", "Body Type", "Year of Manufacture",
					"Registration Type", "Registration Classification", "Insurance Type", "Insurance Classification",
					"Colour", "Fuel Type", "VIN Number", "Chasis Number", "Engine Number", "Frame Number",
					"Engine Size", "Register Number", "Vehicle Purpose", "Organisation", "Owner/Organisation Name",
					"Address", "Phone  ", "Policy Number", "Application Type", "Application Status", "Issued Date",
					"Valid UpTo" };
			Row row = sheet.createRow(0);
			for (int i = 0; i < head.length; i++) {
				Cell cell01 = row.createCell(i);
				cell01.setCellValue(head[i]);
				cell01.setCellStyle(my_style);
				sheet.autoSizeColumn(i);
			}

			List<Object[]> vehe = reportService.getMonthlyReport(fromDate, toDate);

			int i = 1;
			for (Object[] objects : vehe) {
				// String model = ((String) objects[0]);
				row = sheet.createRow(i++);
				Cell cell0 = row.createCell(0);
				DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
				Date date = inputFormat.parse(objects[0].toString());
				// Format date into output format
				DateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");
				String outputString = outputFormat.format(date);
				cell0.setCellValue(outputString);
				cell0 = row.createCell(1);
				cell0.setCellValue(objects[1].toString());
				cell0 = row.createCell(2);
				cell0.setCellValue(objects[2].toString());
				cell0 = row.createCell(3);
				cell0.setCellValue((objects[3] == null) ? " " : objects[3].toString());
				cell0 = row.createCell(4);
				cell0.setCellValue((objects[4] == null) ? " " : objects[4].toString());
				cell0 = row.createCell(5);
				// cell0.setCellValue(objects[5].toString());
				// cell0 = row.createCell(6);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[6].toString())).getVehicleType());
				cell0 = row.createCell(6);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[6].toString())).getClassification());
				cell0 = row.createCell(7);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[7].toString())).getVehicleType());
				cell0 = row.createCell(8);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[7].toString())).getClassification());
				cell0 = row.createCell(9);
				cell0.setCellValue(objects[8].toString());
				cell0 = row.createCell(10);
				cell0.setCellValue((objects[9] == null) ? " " : objects[9].toString());
				cell0 = row.createCell(11);
				cell0.setCellValue((objects[10] == null) ? " " : objects[10].toString());
				cell0 = row.createCell(12);
				cell0.setCellValue((objects[11] == null) ? " " : objects[11].toString());
				cell0 = row.createCell(13);
				cell0.setCellValue((objects[12] == null) ? " " : objects[12].toString());
				cell0 = row.createCell(14);
				cell0.setCellValue((objects[13] == null) ? " " : objects[13].toString());
				cell0 = row.createCell(15);
				cell0.setCellValue((objects[14] == null) ? " " : objects[14].toString());
				cell0 = row.createCell(16);
				cell0.setCellValue((objects[15] == null) ? " " : objects[15].toString());
				cell0 = row.createCell(17);
				cell0.setCellValue((objects[16] == null) ? " " : objects[16].toString());
				cell0 = row.createCell(18);
				cell0.setCellValue((objects[17].equals(0)) ? "NO" : "YES");
				cell0 = row.createCell(19);
				cell0.setCellValue((objects[18] == null) ? " " : objects[18].toString());
				cell0 = row.createCell(20);
				cell0.setCellValue((objects[19] == null) ? " " : objects[19].toString());
				cell0 = row.createCell(21);
				cell0.setCellValue((objects[20] == null) ? " " : objects[20].toString());
//			        cell0 = row.createCell(21);
//			        cell0.setCellValue((objects[20]==null)? " ":objects[20].toString());
//			        cell0 = row.createCell(22);
//			        cell0.setCellValue((objects[21]==null)? " ":objects[21].toString());

				cell0 = row.createCell(22);
				cell0.setCellValue((objects[26] == null) ? " " : objects[26].toString());
				cell0 = row.createCell(24);
				if (objects[29].equals(0)) {
					if (objects[24] != null)
						if (objects[24].equals(0)) {
							cell0.setCellValue("New Application");
						} else if (objects[24].equals(1)) {
							cell0.setCellValue("Supervisor Verification");
						} else if (objects[24].equals(2)) {
							cell0.setCellValue("Manager Approval");
						} else if (objects[24].equals(3)) {
							cell0.setCellValue("Generate Invoice ");
						} else if (objects[24].equals(4)) {
							cell0.setCellValue("Invoiced ");
						} else if (objects[24].equals(5)) {
							cell0.setCellValue("Generate Certificate");
						} else if (objects[24].equals(6)) {
							cell0.setCellValue("Issued");
						} else if (objects[24].equals(7)) {
							cell0.setCellValue("Rejected");
						} else if (objects[24].equals(8) || objects[23].equals(9)) {
							cell0.setCellValue("Need Further Details");
						} else if (objects[24].equals(10)) {
							cell0.setCellValue("Expired");
						}
				} else {
					cell0.setCellValue("Cancelled");
				}
				cell0 = row.createCell(23);
				if (objects[25].equals("newapplication")) {
					cell0.setCellValue("New Application");
				} else if (objects[25].equals("renewal")) {
					cell0.setCellValue("Renewal");
				} else if (objects[25].equals("exchange")) {
					cell0.setCellValue("Exchange");
				} else if (objects[25].equals("transfer")) {
					cell0.setCellValue("Transfer");
				}
				cell0 = row.createCell(25);
				date = inputFormat.parse(objects[27].toString());
				cell0.setCellValue(outputFormat.format(date));

				cell0 = row.createCell(26);
				date = inputFormat.parse(objects[28].toString());
				cell0.setCellValue(outputFormat.format(date));

			}
			workbook.write(fos);
			fos.flush();
			fos.close();

			byte[] data = Files.readAllBytes(fileName.toPath());
			HttpHeaders header = new HttpHeaders();
			header.setContentType(
					new MediaType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
			header.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Monthly_Report.xlsx");
			header.setCacheControl("must-revalidate, post-check=0, pre-check=0");
			responses = new ResponseEntity<>(data, header, HttpStatus.OK);
			System.out.println(fileName.getPath() + "haiii....Done");

		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return responses;

	}

//    @RequestMapping(value = "/import", method = RequestMethod.GET)
//    public String importing(){
//    	System.out.println("HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH");
//    	 try {
//			Workbook workbook = WorkbookFactory.create(new File("/home/admin21/Downloads/Monthly_Report (2).xlsx"));
//			
//			Sheet sheet = workbook.getSheetAt(0);
//
//	        // Create a DataFormatter to format and get each cell's value as String
//	        DataFormatter dataFormatter = new DataFormatter();
//			
//			System.out.println("\n\nIterating over Rows and Columns using Iterator\n");
//	        Iterator<Row> rowIterator = sheet.rowIterator();
//	        while (rowIterator.hasNext()) {
//	            Row row = rowIterator.next();
//
//	            // Now let's iterate over the columns of the current row
//	            Iterator<Cell> cellIterator = row.cellIterator();
//
//	            while (cellIterator.hasNext()) {
//	                Cell cell = cellIterator.next();
//	                String cellValue = dataFormatter.formatCellValue(cell);
//	                System.out.print(cellValue + "\t");
//	            }
//	            System.out.println();
//	        }
//
//			
//			
//		} catch (InvalidFormatException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//    	return null;
//    	
//    	
//    }

	@RequestMapping(value = "/backup", method = RequestMethod.GET)
	public ModelAndView backup() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("search/backup");
		return mv;

	}

	@RequestMapping(value = "/backup", method = RequestMethod.POST)
	public ModelAndView backuped(@RequestParam("file") MultipartFile mfile, RedirectAttributes redirectAttributes) {

		try {
			File tmpFile = new File(System.getProperty("java.io.tmpdir") + System.getProperty("file.separator")
					+ mfile.getOriginalFilename());
			mfile.transferTo(tmpFile);
			Workbook workbook = WorkbookFactory.create(tmpFile);
			Sheet sheet = workbook.getSheetAt(0);
			System.out.println(sheet.getLastRowNum());
			DataFormatter dataFormatter = new DataFormatter();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");

			LocalDate localDate = LocalDate.now();
			System.out.println("\n\nIterating over Rows and Columns using Iterator\n");
			Iterator<Row> rowIterator = sheet.rowIterator();
			while (rowIterator.hasNext()) {

				Row row = rowIterator.next();
				Double insunacePre = 0.0;
				Double RegistraFee = 0.0;
				String InvoiceReciptNumber = "";
				AppMeta appMetta = new AppMeta();
				appMetta.setType("newapplication");
				appMetta.setStatus(6);
				appMetta.setOfficerId(Long.parseLong("1"));
				appMetta.setIsExpired(0);
				ownerDetails ownerDetails = new ownerDetails();
				ownerDetails.setName("Unknown");
				ownerDetails.setAddress("XXXXXXXX");
				ownerDetails.setPhoneNumber("000000000000");
				ownerDetails.setGender("Others");
				ownerDetails.setCreatedBy(1);

				vehicleInfo vehicleInfo = new vehicleInfo();
				// vehicleInfo.setVehiclePurpose("UnKnown");
				vehicleInfo.setVehiclePurpose("PVT");
				vehicleInfo.setVehicleType("UnKnown");
				vehicleInfo.setReg_vehicleType("UnKnown");
				vehicleInfo.setReg_classification("74");
				vehicleInfo.setClassification("75");
				vehicleInfo.setPlateNumber("XXXXXX");
				vehicleInfo.setYearOfManufacture("0000");
				vehicleInfo.setVehicleMake("UnKnown");
				vehicleInfo.setBodyType("UnKnown");
				vehicleInfo.setVehicleModel("UnKnown");
				vehicleInfo.setEngineNumber("UnKnown");
				vehicleInfo.setColor("unKnown");
				vehicleInfo.setFuelType("UnKnown");
				vehicleInfo.setVinNumber("UnKnown");
				vehicleInfo.setChasisNumber("UnKnown");

				AppMaster appMAster = new AppMaster();
				PaymentInfo paymentInfo = new PaymentInfo();
				InvoiceInfo invoiceInfo = new InvoiceInfo();
				// Now let's iterate over the columns of the current row
				invoiceInfo.setOwnerDetails(ownerDetails);
				Iterator<Cell> cellIterator = row.cellIterator();

				while (cellIterator.hasNext()) {
					Cell cell = cellIterator.next();
					int cIndex = cell.getColumnIndex();
					String cellValue = dataFormatter.formatCellValue(cell);
					// System.out.print(cIndex+cellValue + "\t");
					// cell.setCellValue("New Application");

					// appMAster.setAppMeta();

					if (row.getRowNum() >= 1405) {
						// System.out.print( cIndex+cellValue + "\t");

						switch (cIndex) {

						case 1:
							//
							String[] parts = cellValue.split("-");
							String part1 = parts[0]; // 004

							String part2 = parts.length < 2 ? "" : parts[1];

							// System.out.println("END DATE="+part2);
							if (parts.length < 2 || part2.equals("") || part2.equals(" ")) {
								DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.ENGLISH);
								LocalDate ld = LocalDate.parse(part1, formatter);
								ld.plusYears(1).toString();
								appMetta.setEnddate(Date.from(ld.atStartOfDay(ZoneId.systemDefault()).toInstant()));
								// System.out.println(Date.from(ld.atStartOfDay(ZoneId.systemDefault()).toInstant()));
							} else {
								appMetta.setEnddate(this.covetStringToDAte(part2));
							}
							appMetta.setStartDate(this.covetStringToDAte(part1));
							break;

						case 2:

							ownerDetails.setName(cellValue.toString());
							System.out.println("NAME :: " + cellValue);
							break;

						case 3:

							ownerDetails.setPhoneNumber(cellValue.length() == 0 ? "000000000" : cellValue);
							break;

						case 4:
							if (cellValue.length() != 0) {
								ownerDetails.setAddress(cellValue);
							} else {
								ownerDetails.setAddress("Unknown");
							}

							break;

						case 5:
							// System.out.println("WHITE SAPACE"+cellValue.contains(" "));
							if (cellValue.length() != 0 && !cellValue.equals(" ")) {
								if (cellValue.contains(" ")) {
									String[] parts2 = cellValue.split(" ", 2);
									// System.out.println(parts2.length+" ARRAY SIZE");
									String part12 = parts2[0]; // 004
									String part22 = parts2.length < 2 || parts2[1].equals("") || parts2[1].equals(" ")
											? part12
											: parts2[1];
									// System.out.println(part12 + "##> "+part22);
									vehicleInfo.setVehicleMake(part12);
									vehicleInfo.setVehicleModel(part22);
									if (parts2[0].equals("")) {

									}
								} else {
									vehicleInfo.setVehicleModel(cellValue);
									vehicleInfo.setVehicleMake(cellValue);
								}
							} else {
								vehicleInfo.setVehicleMake("Unknown");
								vehicleInfo.setVehicleModel("Unknown");
							}
							System.out.println(vehicleInfo.getVehicleMake() + "###" + vehicleInfo.getVehicleModel());
							break;
						case 6:

							vehicleInfo.setEngineNumber(cellValue);
							break;

						case 7:
							vehicleInfo.setChasisNumber(cellValue.length() == 0 ? "" : cellValue);
							// System.out.println(cIndex+ "CHAISIS" + "\t");
							// System.out.println(cellValue.equals("")? "": cellValue);
							break;

						case 8:
							// frame nO
							// vehicleInfo.setChasisNumber(cellValue);
							break;

						case 9:
							vehicleInfo.setVinNumber(cellValue.length() == 0 ? "" : cellValue);
							// System.out.println(cIndex+"VIN NO" + "\t");
							// System.out.println(cellValue.equals("")? "XXXXXXX": cellValue);
							break;

						case 10:
							if (cellValue.length() != 0) {
								String fual = cellValue.toLowerCase();
								vehicleInfo.setFuelType(
										fual.substring(0, 1).toUpperCase() + fual.substring(1).toLowerCase());
								// System.out.println(fual.substring(0, 1).toUpperCase() +
								// fual.substring(1).toLowerCase()+"FFFFFFFFFf");
							} else {
								vehicleInfo.setFuelType("Unknown");
							}
							break;

						case 11:

							vehicleInfo.setYearOfManufacture(cellValue.length() == 0 ? "0000" : cellValue);
							break;

						case 12:

							if (cellValue.length() != 0) {
								vehicleInfo.setEngineSize(cellValue);
							}
							break;

						case 13:
							// System.out.println(cIndex+cellValue + "\t");
							vehicleInfo.setPlateNumber(cellValue);
							break;

						case 14:
							if (cellValue.length() != 0) {
								vehicleInfo.setBodyType(cellValue);
							}
							break;

						case 15:
							if (cellValue.length() != 0) {
								vehicleInfo.setVehicleType(cellValue);
								vehicleInfo.setReg_vehicleType(cellValue);
							}
							// --vehicle class/ registration classification
							break;
						case 16:
							if (cellValue.length() != 0) {
								vehicleInfo.setColor(cellValue);
							}
							break;
						case 17:

							appMetta.setPolicyNumber(cellValue);
							break;

						case 18:

							InvoiceReciptNumber = cellValue;
							// vehicleInfo.setBodyType(cellValue);
							break;
						case 19:
							if (cellValue.contains("$")) {
								insunacePre = Double.parseDouble(cellValue.substring(1));
								paymentInfo.setInspremium(insunacePre);
							} else {
								paymentInfo.setInspremium(0);
							}
							break;

						case 20:
//						                	
							ownerDetails.setName(cellValue);

							break;

						case 21:

							appMAster.setCreateDate(this.covetStringToDAte(cellValue));
							break;

						case 22:

							paymentInfo.setInvoicenum(cellValue + "/" + InvoiceReciptNumber);
							invoiceInfo.setReceiptNum(cellValue + "/" + InvoiceReciptNumber);
							// vehicleInfo.setBodyType(cellValue);
							break;
						case 23:
							if (cellValue.contains("$")) {
								RegistraFee = Double.parseDouble(cellValue.substring(1));
								paymentInfo.setFees(RegistraFee);
							} else {
								paymentInfo.setFees(0);
							}

							break;

						case 24:

							// vehicleInfo.setBodyType(cellValue);
							break;

						case 25:

							// vehicleInfo.setBodyType(cellValue);
							break;

						case 26:

							// vehicleInfo.setBodyType(cellValue);
							break;

						case 29:
							System.out.println("TYPE===" + cellValue);
							if (cellValue.equals("NEW")) {
								appMetta.setType("newapplication");
							} else if (cellValue.equals("RENEW")) {
								appMetta.setType("renewal");
							}
							break;

						default:
							break;

						}

					}

				}
				if (row.getRowNum() >= 1405) {
					// System.out.println(vehicleInfo.getChasisNumber() +"TEST
					// "+vehicleInfo.getChasisNumber().length());
					System.out.println("ROW NUMBER == " + row.getRowNum());

					invoiceInfo.setOwnerDetails(ownerDetails);
					paymentInfo.setTotalAmount(insunacePre + RegistraFee);
					paymentInfo.setStatus(1);
					invoiceInfo.setType("registration");

					appMetta.setAppmaster(appMAster);
					appMetta.setOwnerId(ownerDetails);
					appMetta.setPaymentId(paymentInfo);
					appMAster.setVehicleId(vehicleInfo);
					InvoiceInfo invoiceId = invoiceservice.update(invoiceInfo);
					// appMetta.getPaymentId().setInvoicenum(invoiceNum);
					appMetta.getPaymentId().setInvoiceId(invoiceId.getId().intValue());
					appMetta.setInvoiceId(invoiceId.getId().intValue());

					appService.SaveApplicationMeta(appMetta);

				}
				System.out.println();
			}

		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvalidFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		ModelAndView mv = new ModelAndView();
		mv.setViewName("search/backup");
		return mv;

	}

	@RequestMapping(value = "/getexpiredreport", method = RequestMethod.GET)
	public HttpEntity<byte[]> ExpiredReport(HttpServletResponse response,
			@RequestParam(value = "fromDate", required = false, defaultValue = "all") String fromdate,
			@RequestParam(value = "toDate", required = false, defaultValue = "all") String todate) {
		ResponseEntity<byte[]> responses = null;
		File fileName = null;
		List<Object[]> vehe;
//		 String staDate ="2018-10-01";
//		 String endDate ="2018-10-30";
		try {

			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");

			LocalDate localDate = LocalDate.now();
			System.out.println(dtf.format(localDate) + "TOOOOOOOOOOOOODAy");

			// --------------created tem file excel------------------------
			fileName = File.createTempFile("arun", ".xlsx");

			FileOutputStream fos = new FileOutputStream(fileName);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("fund");
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFFont my_font = workbook.createFont();
			/* set the weight of the font */
			my_font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style.setFont(my_font);
			String[] head = { "Date", "Vehicle Make", "Vehicle Model", "Body Type", "Year of Manufacture",
					"Registration Type", "Registration Classification", "Insurance Type", "Insurance Classification",
					"Colour", "Fuel Type", "VIN Number", "Chasis Number", "Engine Number", "Frame Number",
					"Engine Size", "Register Number", "Vehicle Purpose", "Organisation", "Owner/Organisation Name",
					"Address", "Phone", "Registration Fees", "Insurance premium", "Total Other Fees", "Total amount",
					"Receipt Number", "Policy Number", "Application Type", "Application Status", "Issued Date",
					"Valid UpTo", "Invoice Number" };
			Row row = sheet.createRow(0);
			for (int i = 0; i < head.length; i++) {
				Cell cell01 = row.createCell(i);
				cell01.setCellValue(head[i]);
				cell01.setCellStyle(my_style);
				sheet.autoSizeColumn(i);
			}
			if (!fromdate.equals("all") && !todate.equals("all")) {

				System.out.println("fromdate:" + fromdate);
				System.out.println("toDate:" + todate);

				vehe = reportService.getExpiredReport(fromdate, todate);
				System.out.println("object size:" + vehe.size());

			} else {
				System.out.println("else-----------");
				vehe = reportService.getExpiredReportALL();

			}
			int i = 1;
			for (Object[] objects : vehe) {
				System.out.println("policy Number:" + objects.length);
				System.out.println("Element " + Arrays.toString(objects));
				double otherfee = 0;
				if (objects[27] != null) {
					otherfee = Double.parseDouble(objects[27].toString());
				}
				// double totalamount=0;

				double totalamount = Double.parseDouble(objects[21].toString())
						+ Double.parseDouble(objects[22].toString()) + otherfee;
//           System.out.println("Total amount is "+totalamount);

				// String model = ((String) objects[0]);
				row = sheet.createRow(i++);
				Cell cell0 = row.createCell(0);
				DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
				Date date = inputFormat.parse(objects[0].toString());
				// Format date into output format
				DateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");
				String outputString = outputFormat.format(date);
				cell0.setCellValue(outputString);
				cell0 = row.createCell(1);
				cell0.setCellValue(objects[1].toString());
				cell0 = row.createCell(2);
				cell0.setCellValue(objects[2].toString());
				cell0 = row.createCell(3);
				cell0.setCellValue((objects[3] == null) ? " " : objects[3].toString());
				cell0 = row.createCell(4);
				cell0.setCellValue((objects[4] == null) ? " " : objects[4].toString());
				cell0 = row.createCell(5);
				// cell0.setCellValue(objects[5].toString());
				// cell0 = row.createCell(6);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[6].toString())).getVehicleType());
				cell0 = row.createCell(6);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[6].toString())).getClassification());
				cell0 = row.createCell(7);
				cell0.setCellValue(reportService.getFindById(Long.parseLong(objects[7].toString())).getVehicleType());
				cell0 = row.createCell(8);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(objects[7].toString())).getClassification());
				cell0 = row.createCell(9);
				cell0.setCellValue(objects[8].toString());
				cell0 = row.createCell(10);
				cell0.setCellValue((objects[9] == null) ? " " : objects[9].toString());
				cell0 = row.createCell(11);
				cell0.setCellValue((objects[10] == null) ? " " : objects[10].toString());
				cell0 = row.createCell(12);
				cell0.setCellValue((objects[11] == null) ? " " : objects[11].toString());
				cell0 = row.createCell(13);
				cell0.setCellValue((objects[12] == null) ? " " : objects[12].toString());
				cell0 = row.createCell(14);
				cell0.setCellValue((objects[13] == null) ? " " : objects[13].toString());
				cell0 = row.createCell(15);
				cell0.setCellValue((objects[14] == null) ? " " : objects[14].toString());
				cell0 = row.createCell(16);
				cell0.setCellValue((objects[15] == null) ? " " : objects[15].toString());
				cell0 = row.createCell(17);
				cell0.setCellValue((objects[16] == null) ? " " : objects[16].toString());
				cell0 = row.createCell(18);
				cell0.setCellValue((objects[17].equals(0)) ? "NO" : "YES");
				cell0 = row.createCell(19);
				cell0.setCellValue((objects[18] == null) ? " " : objects[18].toString());
				cell0 = row.createCell(20);
				cell0.setCellValue((objects[19] == null) ? " " : objects[19].toString());
				cell0 = row.createCell(21);
				cell0.setCellValue((objects[20] == null) ? " " : objects[20].toString());
				cell0 = row.createCell(22);
				cell0.setCellValue((objects[21] == null) ? " " : objects[21].toString());
				cell0 = row.createCell(23);
				cell0.setCellValue((objects[22] == null) ? " " : objects[22].toString());
				cell0 = row.createCell(24);
				cell0.setCellValue((objects[27] == null) ? "0" : objects[27].toString());
				cell0 = row.createCell(25);
				cell0.setCellValue(totalamount + "");

				cell0 = row.createCell(26);
				cell0.setCellValue((objects[31] == null) ? " " : objects[31].toString());

				cell0 = row.createCell(27);
				cell0.setCellValue((objects[26] == null) ? " " : objects[26].toString());

				cell0 = row.createCell(29);

				if (objects[24] != null) {
					cell0.setCellValue("Expired");
				}

				cell0 = row.createCell(28);
				if (objects[25].equals("newapplication")) {
					cell0.setCellValue("New Application");
				} else if (objects[25].equals("renewal")) {
					cell0.setCellValue("Renewal");
				} else if (objects[25].equals("exchange")) {
					cell0.setCellValue("Exchange");
				} else if (objects[25].equals("transfer")) {
					cell0.setCellValue("Transfer");
				}
				cell0 = row.createCell(30);
				if (objects[28] != null) {
					date = inputFormat.parse(objects[28].toString());
					cell0.setCellValue(outputFormat.format(date));
				} else {
					cell0.setCellValue("00-00-0000");

				}
				cell0 = row.createCell(31);
				date = inputFormat.parse(objects[29].toString());
				cell0.setCellValue(outputFormat.format(date));

				cell0 = row.createCell(32);
				cell0.setCellValue((objects[32] == null) ? "0" : objects[32].toString());

				// cell0.setCellValue((objects[28]==null)? "":objects[28].toString());
				// System.out.println((objects[27]==null)? "0":objects[27].toString());
				// System.out.println((objects[28]==null)? "0":objects[28].toString());
			}
			workbook.write(fos);
			fos.flush();
			fos.close();

//		        
			byte[] data = Files.readAllBytes(fileName.toPath());

			// --------------return excel dowload------------------------
			HttpHeaders header = new HttpHeaders();
			header.setContentType(
					new MediaType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
			header.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Expired_Report.xlsx");
			header.setCacheControl("must-revalidate, post-check=0, pre-check=0");
			responses = new ResponseEntity<>(data, header, HttpStatus.OK);
			System.out.println(fileName.getPath() + "haiii....Done");
			// System.out.println(reportService.getReport(staDate, endDate));

//		    			 List<Object> list = getHouseInfo();
//		    			 for (int i=0; i<list.size; i++){
//		    			    Object[] row = (Object[]) list.get(i);
//		    			    System.out.println("Element "+i+Arrays.toString(row));
//		    			 }

		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return responses;

	}

	@RequestMapping(value = "/downloadcustomerreport", method = RequestMethod.POST)
	public void GetCustomerReport(@RequestParam(value = "ids") int[] ids, HttpServletResponse response) {

		File file = null;
		DateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");

		try {
			file = File.createTempFile("renish", ".xlsx");
			FileOutputStream fos = new FileOutputStream(file);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("customer");
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFFont my_font = workbook.createFont();

			my_font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style.setFont(my_font);

			String[] head = { "Date   ", "Vehicle Make", "Vehicle Model", "Body Type", "Year of Manufacture",
					"Registration Type", "Registration Classification", "Insurance Type", "Insurance Classification",
					"Colour", "Fuel Type", "VIN Number", "Chasis Number", "Engine Number", "Frame Number",
					"Engine Size", "Register Number", "Vehicle Purpose", "Organisation", "Owner/Organisation Name",
					"Address", "Phone", "Registration Fees", "Insurance premium", "Total Other Fees", "Total amount",
					"Receipt Number", "Policy Number", "Application Type", "Application Status", "Issued Date",
					"Valid UpTo", "Invoice Number" };

			Row row = sheet.createRow(0);

			for (int i = 0; i < head.length; i++) {
				Cell cell01 = row.createCell(i);
				cell01.setCellValue(head[i]);
				cell01.setCellStyle(my_style);
				sheet.autoSizeColumn(i);
			}

			List<AppMeta> apps = reportService.getCustomerReport(ids);

			int i = 1;
			for (AppMeta app : apps) {
				row = sheet.createRow(i++);
				Cell cell0 = row.createCell(0);
				cell0.setCellValue(outputFormat.format(app.getStartDate()));
				cell0 = row.createCell(1);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getVehicleMake());
				cell0 = row.createCell(2);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getVehicleModel());
				cell0 = row.createCell(3);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getBodyType());
				cell0 = row.createCell(4);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getYearOfManufacture());
				cell0 = row.createCell(5);
				cell0.setCellValue(reportService
						.getFindById(Long.parseLong(app.getAppmaster().getVehicleId().getReg_classification()))
						.getVehicleType());
				cell0 = row.createCell(6);
				cell0.setCellValue(reportService
						.getFindById(Long.parseLong(app.getAppmaster().getVehicleId().getReg_classification()))
						.getClassification());
				cell0 = row.createCell(7);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(app.getAppmaster().getVehicleId().getClassification()))
								.getVehicleType());
				cell0 = row.createCell(8);
				cell0.setCellValue(
						reportService.getFindById(Long.parseLong(app.getAppmaster().getVehicleId().getClassification()))
								.getClassification());
				cell0 = row.createCell(9);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getColor());
				cell0 = row.createCell(10);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getFuelType());
				cell0 = row.createCell(11);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getVinNumber());
				cell0 = row.createCell(12);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getChasisNumber());
				cell0 = row.createCell(13);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getEngineNumber());
				cell0 = row.createCell(14);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getFrameNumber());
				cell0 = row.createCell(15);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getEngineSize());
				cell0 = row.createCell(16);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getPlateNumber());
				cell0 = row.createCell(17);
				cell0.setCellValue(app.getAppmaster().getVehicleId().getVehiclePurpose());
				cell0 = row.createCell(18);
				cell0.setCellValue(app.getOwnerId().getIsOrganisation() == 1 ? "Yes" : "No");
				cell0 = row.createCell(19);
				cell0.setCellValue(app.getOwnerId().getName());
				cell0 = row.createCell(20);
				cell0.setCellValue(app.getOwnerId().getAddress());
				cell0 = row.createCell(21);
				cell0.setCellValue(app.getOwnerId().getPhoneNumber());
				cell0 = row.createCell(22);
				cell0.setCellValue(app.getPaymentId().getFees());
				cell0 = row.createCell(23);
				cell0.setCellValue(app.getPaymentId().getInspremium());
				cell0 = row.createCell(24);
				cell0.setCellValue(app.getPaymentId().getTotalOtherFees());
				cell0 = row.createCell(25);
				cell0.setCellValue(app.getPaymentId().getFees() + app.getPaymentId().getInspremium()
						+ app.getPaymentId().getTotalOtherFees());

				cell0 = row.createCell(27);
				cell0.setCellValue(app.getPolicyNumber());
				cell0 = row.createCell(28);
				switch (app.getType()) {
				case "newapplication":
					cell0.setCellValue("New Application");
					break;
				case "renewal":
					cell0.setCellValue("Renewal");
					break;
				case "exchange":
					cell0.setCellValue("Exchange");
					break;
				case "transfer":
					cell0.setCellValue("Transfer");
					break;

				}
				cell0 = row.createCell(29);
				switch (app.getStatus()) {
				case 0:
					cell0.setCellValue("New Application");
					break;
				case 1:
					cell0.setCellValue("Supervisor Verification");
					break;
				case 2:
					cell0.setCellValue("Manager Approval");
					break;
				case 3:
					cell0.setCellValue("Generate Invoice");
					break;
				case 4:
					cell0.setCellValue("Invoiced");
					break;
				case 5:
					cell0.setCellValue("Generate Certificate");
					break;
				case 6:
					cell0.setCellValue("Issued");
					break;

				}
				if (app.getIsExpired() == 1) {
					cell0.setCellValue("Expired");
				}
				if (app.getIsInActive() == 1) {
					cell0.setCellValue("Cancelled");
				}
				cell0 = row.createCell(30);
				cell0.setCellValue(outputFormat.format(app.getStartDate()));
				cell0 = row.createCell(31);
				cell0.setCellValue(outputFormat.format(app.getEnddate()));
				Long l = new Long(app.getInvoiceId());

				InvoiceInfo recipt = reportService.getFindByIds(l);
				cell0 = row.createCell(26);
				cell0.setCellValue(recipt.getReceiptNum());

				cell0 = row.createCell(32);
				System.out.println("invoice Number---" + recipt.getInvoiceNum());
				cell0.setCellValue(recipt.getInvoiceNum());

			}
			workbook.write(fos);
			fos.flush();
			fos.close();

			Path path = file.toPath();
			response.setContentType("application/vnd.ms-excel");
			response.addHeader("Content-Disposition", "attachment; filename=Customer_Report.xlsx");
			Files.copy(path, response.getOutputStream());
			response.getOutputStream().flush();

		}

		catch (IOException e) {

			e.printStackTrace();
		}

	}

	@RequestMapping(value = "/getRentalReport", method = RequestMethod.POST)
	public void GetRentalReport(@RequestParam Map<String, String> params, HttpServletResponse response) {
		// Iterator it=params.entrySet().iterator();
		File file = null;
		DateFormat dtf = new SimpleDateFormat("dd-MMM-yyyy");

//    System.out.println(params.toString());
//    		while(it.hasNext()) {
//    			System.out.println(it.next().toString());
//    		}
		try {
			file = File.createTempFile("renish_rental", ".xlsx");
			FileOutputStream fos = new FileOutputStream(file);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("customer");
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFFont my_font = workbook.createFont();
			my_font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style.setFont(my_font);

			String[] head = { "Register Date", "End Date", "Owner Name", "Business Name", "Gender", "Address",
					"Phone Number", "License Number", "Total Fee", "Number Of Vehicles", "Status", "Application Type",
					"receipt Number", };

			Row row = sheet.createRow(0);

			for (int i = 0; i < head.length; i++) {
				Cell cell01 = row.createCell(i);
				cell01.setCellValue(head[i]);
				cell01.setCellStyle(my_style);
				sheet.autoSizeColumn(i);
			}

			List<RentalInfo> rentalinfo = reportService.getRentalReport(params);

			int i = 1;
			for (RentalInfo rental : rentalinfo) {
				row = sheet.createRow(i++);
				Cell cell = row.createCell(0);
				cell.setCellValue(dtf.format(rental.getStartDate()));
				cell = row.createCell(1);
				cell.setCellValue(dtf.format(rental.getEnddate()));
				cell = row.createCell(2);
				cell.setCellValue(rental.getOwnerId().getName());
				cell = row.createCell(3);
				cell.setCellValue(rental.getBusinessName());
				cell = row.createCell(4);
				cell.setCellValue(rental.getOwnerId().getGender());
				cell = row.createCell(5);
				cell.setCellValue(rental.getOwnerId().getAddress());
				cell = row.createCell(6);
				cell.setCellValue(rental.getOwnerId().getPhoneNumber());
				cell = row.createCell(7);
				cell.setCellValue(rental.getLicenceNumber());
				cell = row.createCell(8);
				cell.setCellValue(rental.getInvoice().getTotalAmount());
				cell = row.createCell(9);
				cell.setCellValue(rental.getNoOfVehicles());
				cell = row.createCell(10);

				switch (rental.getStatus()) {
				case 0:
					cell.setCellValue("New Application");
					break;
				case 1:
					cell.setCellValue("Supervisor Verification");
					break;
				case 2:
					cell.setCellValue("Manager Approval");
					break;
				case 3:
					cell.setCellValue("Generate Invoice");
					break;
				case 4:
					cell.setCellValue("Invoiced");
					break;
				case 5:
					cell.setCellValue("Generate Certificate");
					break;
				case 6:
					cell.setCellValue("Issued");
					break;

				}
				if (rental.getIsExpired() == 1) {
					cell.setCellValue("Expired");
				}
				if (rental.getIsInActive() == 1) {
					cell.setCellValue("Cancelled");
				}
				cell = row.createCell(11);

				switch (rental.getType()) {
				case "newapplication":
					cell.setCellValue("New Application");
					break;
				case "renewal":
					cell.setCellValue("Renewal");
					break;
				case "exchange":
					cell.setCellValue("Exchange");
					break;
				case "transfer":
					cell.setCellValue("Transfer");
					break;

				}
				cell = row.createCell(12);
				cell.setCellValue(rental.getInvoice().getReceiptNum());

			}

			workbook.write(fos);
			fos.flush();
			fos.close();

			Path path = file.toPath();
			response.setContentType("application/vnd.ms-excel");
			response.addHeader("Content-Disposition", "attachment; filename=Rental-Permit_Report.xlsx");
			Files.copy(path, response.getOutputStream());

			response.getOutputStream().flush();

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@SuppressWarnings("deprecation")
	public Date covetStringToDAte(String date) {
		DateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy");
		Date date2 = null;
		try {
			date2 = inputFormat.parse(date);
			DateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");
			String outputString = outputFormat.format(date2);
			date2 = new Date(outputString);

		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return date2;
	}

//	@SuppressWarnings("deprecation")
//	public Date covetStringToDAteforamte(String date) {
//		DateFormat inputFormat = new SimpleDateFormat("MM/dd/yyyy");
//		Date date2=null;
//		try {
//			 date2 = inputFormat.parse(date);
//			DateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");
//			String outputString = outputFormat.format(date2);
//			 date2= new Date(outputString);
//			
//		} catch (ParseException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		
//		return date2;
//	}
//   
}
