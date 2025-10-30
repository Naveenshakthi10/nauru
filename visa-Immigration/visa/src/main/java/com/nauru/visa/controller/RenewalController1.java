package com.nauru.visa.controller;


	import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;

import javax.annotation.Resource;
import javax.crypto.spec.OAEPParameterSpec;
import javax.mail.internet.MimeMessage;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.velocity.runtime.directive.Foreach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.ServletRequestDataBinder;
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

import com.itextpdf.text.Document;
//import com.itextpdf.text.log.Logger;
//import com.itextpdf.text.log.SysoCounter;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.tool.xml.XMLWorkerHelper;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.PaymentInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.Roles;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.service.AdminService;
import com.nauru.visa.service.AuthenticationService;
import com.nauru.visa.service.ReportsService;
import com.nauru.visa.service.VisaApplicationService;
import com.nauru.visa.service.VisaRenewalService;
import com.nauru.visa.utils.MediaPath;
import com.nauru.visa.validator.RenewalFormValidator;
import org.apache.log4j.Logger;
	@Controller
	@RequestMapping(value="/renewal")
	public class RenewalController1 {
		

		@Autowired
		public AuthenticationService authenticationService;
		
		@Autowired
		public VisaRenewalService renewalservice;
		
		@Autowired
		public VisaApplicationService  visaapplicationservice;
		
		
		@Autowired
		public AdminService adminservice;
		
		@Autowired
		ServletContext servletContext;
		
		@Autowired
		public RenewalFormValidator renewalformvalidator;
		
		@Autowired
	    private JavaMailSender mailSender;
		
		@Autowired
		public ReportsService reportsService;
		
		@Autowired
		@Resource(name="listSearch")
		Map<String, String> searchList;
		
		
		private Logger logger= Logger.getLogger(RenewalController1.class);

		
		@InitBinder
	    public void initBinder(WebDataBinder binder) {
			
			//CustomDateEditor editor = new Cu
	        CustomDateEditor editor = new CustomDateEditor(new SimpleDateFormat("dd-MMM-yyyy"), true);
	        binder.registerCustomEditor(Date.class, editor);
	    }
		
		
		
		/*
		 protected void initBinder(HttpServletRequest request, ServletRequestDataBinder binder) throws Exception {
			    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
			    CustomDateEditor editor = new CustomDateEditor(dateFormat, true);
			    binder.registerCustomEditor(Date.class, editor);
			  }*/
		
		

		
		@RequestMapping(value="/search/list",method=RequestMethod.POST)
		public String issuanceSearchResults(Model model, @RequestParam(value="searchValue") String searchValue , @RequestParam(value="filterBy") String filterBy,HttpServletRequest request){
			System.out.println("Search Value is :"+searchValue);
			System.out.println("Filter By is :"+filterBy);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("Search Value is :"+searchValue);
			System.out.println("Filter By is :"+filterBy);
			List<Users> names=authenticationService.getNamesof();
			List<RenewalInfo> renewal = renewalservice.getRenewalSearchResult(searchValue, filterBy);
			model.addAttribute("user", user);
			model.addAttribute("username", names);	
			model.addAttribute("role", role);
			model.addAttribute("renewallist", renewal);
			model.addAttribute("searchValue", searchValue);
			model.addAttribute("filterBy", filterBy);
			model.addAttribute("searchList", searchList);
			return "list-of-visa-renewal";
			
		}
		
	
		@RequestMapping(value="/get/requests/{id}/{status}/{appid}")
		public ModelAndView getAllRequests(@PathVariable Long id,@PathVariable String status, @PathVariable Long appid){
			System.out.println("Inside all Get Controllers");
			RenewalInfo renewal = renewalservice.renewal(id);
			ModelAndView mv = new ModelAndView("redirect:/renewal/checkavailability/directorapproval/"+id+"/"+renewal.getStatus()+"/"+appid);
			return mv;
		}
		
		@RequestMapping(value="/newapplication",method=RequestMethod.GET)
		public ModelAndView new_renewal_application(Model model,HttpServletRequest request){
			
			
			
			ModelAndView modelview = new ModelAndView("new_renewal_request");
			modelview.addObject("newapplicant", new ApplicantInfo());
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
			modelview.addObject("username", user.getName());
			
			Date d=new Date();
			
			modelview.addObject("user",user);
			modelview.addObject("date",d);
			return modelview;
			
			
		}
		
		

		@RequestMapping(value="/newapplication/preview",method=RequestMethod.POST)
		public ModelAndView new_renewal_application_preview(@ModelAttribute("newapplicant") @Valid ApplicantInfo newapplicant,Model model,HttpServletRequest request){
			
			
			ModelAndView modelview = new ModelAndView("new_renewal_request_preview");
			modelview.addObject("newapplicant", new ApplicantInfo());
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
			modelview.addObject("username", user.getName());
			
			Date d=new Date();
			
			modelview.addObject("date",d);
			return modelview;
			
			
		}
		
		
		@RequestMapping(value="/re-evidensing/{aid}", method=RequestMethod.GET)
		public ModelAndView Reevidence_visa(@RequestParam(value="param", required=false, defaultValue="")  String search,@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid,@PathVariable Long aid , HttpServletRequest request){
			System.out.println("applicant id in reevidencing get"+aid);
		    System.out.println("SERACH VALUE IN REEVIDENCE"+search);
		    System.out.println("PASSPORT ID IN RE-EVI GET"+passid);
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
			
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
		 
			
		 Date d=new Date();
		 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
		 String da=formatter.format(d);
		 
	     ModelAndView model=new ModelAndView("re-evidensing");
	     ApplicantInfo applicant = visaapplicationservice.getapplicant(aid);
		
	     //model.addObject("reevidence", new PassportInfo());
	     model.addObject("passid", passid);
	     model.addObject("passport_info", passdetails);
	     model.addObject("visaid", visaid);
	     model.addObject("visainfo", visainfo);
	     model.addObject("search_value", search);
	     model.addObject("user", user);
		 model.addObject("date",da);
	     model.addObject("username", user.getName());
	     model.addObject("reevidence", new ReevidenceInfo());
	     model.addObject("applicant", applicant);
	     model.addObject("aid", aid);
	     
		logger.info("**********************************REEVIDENCE REQUEST PAGE GET BY:::"+user.getName()+"*********************************************");
		return model;
		
		}
		
		//Re-evidencing edit
		
		

		@RequestMapping(value="/re-edit/{aid}/{sav_id}", method=RequestMethod.GET)
		public ModelAndView visa_reevidencing_edit(@RequestParam(value="param", required=false, defaultValue="") String search,@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid,Model model,@PathVariable Long aid,@PathVariable Long sav_id, HttpServletRequest request){
			System.out.println("INSIDE NEW Re-evidence EDIT "+sav_id);
			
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
				  System.out.println("passnum"+passdetails.getPassport_num());
			 }

			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
				
			
			
			System.out.println("RE ID IN EDIT:"+sav_id);
			System.out.println("APPLICANT ID:"+aid);
			
			//RenewalInfo renewal=renewalservice.renewal(sav);
			
			ReevidenceInfo reevidence=renewalservice.getReeveidenceDetailsById(sav_id);
			
			PassportInfo pass=renewalservice.getPassportDetailsbyId(reevidence.getPassport_info().getId());
			
			ApplicantInfo applicant = visaapplicationservice.getapplicant(aid);
			
			
			System.out.println("RE ID IN EDIT AFTER GETTING BY ID:"+pass.getId());
			
			
			List<DocumentsInfo> docs=renewalservice.getAllDocumentsReevidence(sav_id);

		
			
			List<DocumentsInfo> redoc=visaapplicationservice.getAllDocuments(sav_id);
			
		
			
			
			System.out.println("documents details"+docs.toString());
			
			//List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			
			String oldremark=reevidence.getRemark_details();
			
			
			
			ModelAndView modelview = new ModelAndView("re-evidensing");
			modelview.addObject("passid", passid);
			modelview.addObject("passport_info", passdetails);
			modelview.addObject("visaid", visaid);
			modelview.addObject("visainfo", visainfo);
			modelview.addObject("search_value", search);
			modelview.addObject("lastupdated", oldremark);
			modelview.addObject("reevidence", reevidence);
			modelview.addObject("applicant", applicant);
			modelview.addObject("docs", docs);
			modelview.addObject("username", user.getName());
			modelview.addObject("revid",sav_id);
			//modelview.addObject("docs", redoc);
			//modelview.addObject("reevidence",pass);
			
			return modelview;
			
		}
		
		
		//older
		@RequestMapping(value="/re-evidensing/{aid}/preview", method=RequestMethod.POST)
		public ModelAndView Reevidence_visa_preview(@RequestParam(value="files", required=false, defaultValue="") MultipartFile files[], @RequestParam(value="param", required=false, defaultValue="") String search,@RequestParam(value="visaid", required=false, defaultValue="") Long visaid,
				@RequestParam(value="doc_type", required=false, defaultValue="") String[] doc_type,@ModelAttribute("reevidence") @Valid PassportInfo reevidence,@PathVariable Long aid,BindingResult result,HttpServletRequest request){
			
			
			
			System.out.println("SEARCH VALUE INSIDE RE-EVIDENCING PREVIEW"+search);
			
			VisaInfo visainfo = new VisaInfo();
			 if(visaid!=null)
			 {
					 visainfo=visaapplicationservice.visadetails(visaid);

			 }
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
				
			
			
			
			renewalformvalidator.validate_passport(reevidence, result);
			if(result.hasErrors())
			{
				
				 ApplicantInfo applicant = visaapplicationservice.getapplicant(aid);
				 
				ModelAndView model=new ModelAndView("re-evidensing");
				model.addObject("applicant", applicant);
				return model;
				
			}
			
			
		
			 System.out.println("inside reevidencing preview");
			
			 Long rev_id=reevidence.getId();
			 
			 System.out.println("RE-EVIDENCE ID IN PREVIEW:"+reevidence.getId());
			 
			
			 
			 ApplicantInfo applicant = visaapplicationservice.getapplicant(aid);
			 Long applicant_id=applicant.getId();
			
			 Long app_id=applicant.getId();
			 System.out.println("applicant id in preview:"+app_id);
			 
			 
			 
			 if(rev_id!=null)
			 {
				 
				 
				renewalservice.updatePassport(reevidence); 
				 
				 
				List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
				System.out.println("Files is "+files.length);
				//String webappRoot = servletContext.getRealPath("/resources/images/");
				String uploadpath=MediaPath.UploadPath;
				System.out.println("Upload Path :"+uploadpath);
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
						System.out.println("Default value is :"+ doc_type[i]);
						System.out.println("File is :"+files[i].getOriginalFilename());
						DocumentsInfo doc = new DocumentsInfo();
						doc.setDoc_type(doc_type[i]);
						doc.setFile_name(files[i].getOriginalFilename());
						docs.add(doc);
						System.out.println("setting id in edit"+rev_id);
					    doc.setApplicant_id(rev_id);
						
					}
						
				}
				if(!docs.isEmpty()){
					visaapplicationservice.saveDocuments(docs);
				}
				
				
				List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(rev_id);
				
				
				//upload documents ends
				
				
				
				     ModelAndView model=new ModelAndView("re-evidensing-preview");
					
				     model.addObject("search_value", search);
				     model.addObject("username", user.getName());
				     model.addObject("sav_id", rev_id);
					 model.addObject("documents", doc);
				     model.addObject("reevidence",reevidence );
				     model.addObject("applicant", applicant);
				     model.addObject("aid", aid);
				     
				return model;
				
				
				
				 
			 }
			 
			 
			//upload documents starts
			
			 
			 
			 
			 Long rid=renewalservice.saveReevidencebyId(reevidence);
			
			 System.out.println("reid in preview"+rid);
			
			 Long old_passnum_id=applicant.getPassport_info().getId();
			
			
			if(rid!=null)
			{
				 System.out.println("new pass_id"+rid);
				
				 
				 
				PassportInfo pass=renewalservice.getPassportDetailsbyId(old_passnum_id);
				
				 Long reference=(long) 1;
				
				//pass.setRev_id(rid);
				pass.setRev_id(reference);
				
				pass.setApp_id(applicant_id);
			   
				renewalservice.updatePassport(pass);
				
				
				System.out.println("old passport is updated with new id");

			}
			

			List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
			System.out.println("Files is "+files.length);
		//	String webappRoot = servletContext.getRealPath("/resources/images/");
			String uploadpath=MediaPath.UploadPath;
			System.out.println("Upload Path :"+uploadpath);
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
					System.out.println("Default value is :"+ doc_type[i]);
					System.out.println("File is :"+files[i].getOriginalFilename());
					DocumentsInfo doc = new DocumentsInfo();
					doc.setDoc_type(doc_type[i]);
					doc.setFile_name(files[i].getOriginalFilename());
					docs.add(doc);
					System.out.println("RID BEFORE SETTING:"+rid);
				    doc.setApplicant_id(rid);
					
				}
					
			}
			if(!docs.isEmpty()){
				visaapplicationservice.saveDocuments(docs);
				
			}
			
			
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(rid);
			
			
			//upload documents ends
			
			
			
			     ModelAndView model=new ModelAndView("re-evidensing-preview");
				model.addObject("visaid",visaid);
				model.addObject("visainfo", visainfo);
				 model.addObject("search_value", search); 
			     model.addObject("sav_id", rid);
				 model.addObject("documents", doc);
			     model.addObject("username", user.getName());
			     model.addObject("reevidence",reevidence );
			     model.addObject("applicant", applicant);
			     model.addObject("aid", aid);
			     
			return model;
			
			
			
		}
		
		
/*		    
*/		
		//new
		@RequestMapping(value="/re-evidensing1/{aid}/preview", method=RequestMethod.POST)
		public ModelAndView Reevidence1_visa_preview(@RequestParam(value="files", required=false, defaultValue="") MultipartFile files[],@RequestParam(value="doc_type", required=false, defaultValue="") String[] doc_type,@RequestParam(value="param", required=false, defaultValue="") String search,@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid,@ModelAttribute("reevidence") @Valid ReevidenceInfo reevidence,@PathVariable Long aid,BindingResult result,HttpServletRequest request){
			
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
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("USER IN VISA GET"+user.getName());
			
			Date d= new Date();
			
			SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			String da=formatter.format(d);

			
			
			//renewalformvalidator.validate_passport(reevidence, result);
			if(result.hasErrors())
			{
				
				 ApplicantInfo applicant = visaapplicationservice.getapplicant(aid);
				 
				ModelAndView model=new ModelAndView("re-evidensing");
				model.addObject("applicant", applicant);
				return model;
				
			}
			
			

		
			 System.out.println("inside reevidencing preview");
			
			 Long rev_id=reevidence.getId();
			 
			 System.out.println("RE-EVIDENCE ID IN PREVIEW:"+reevidence.getId());
			 
			
			
			 
			 ApplicantInfo applicant = visaapplicationservice.getapplicant(aid);
			 Long applicant_id=applicant.getId();
			
			 Long app_id=applicant.getId();
			 System.out.println("applicant id in preview:"+app_id);
			 
			 
			 
			 if(rev_id!=null)
			 {
				 
				 
				renewalservice.updateReevidenceInfo(reevidence); 
				 
				 
				List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
				System.out.println("Files is "+files.length);
				//String webappRoot = servletContext.getRealPath("/resources/images/");
				String uploadpath=MediaPath.UploadPath;
				System.out.println("Upload Path :"+uploadpath);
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
						System.out.println("Default value is :"+ doc_type[i]);
						System.out.println("File is :"+files[i].getOriginalFilename());
						DocumentsInfo doc = new DocumentsInfo();
						doc.setDoc_type(doc_type[i]);
						doc.setFile_name(files[i].getOriginalFilename());
						docs.add(doc);
						System.out.println("setting id in edit"+rev_id);
					   // doc.setApplicant_id(rev_id);
						doc.setReevidence_id(rev_id);

						
					}
						
				}
				if(!docs.isEmpty()){
					visaapplicationservice.saveDocuments(docs);
				}
				
				
				//List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(rev_id);
				List<DocumentsInfo> doc = renewalservice.getAllDocumentsReevidence(rev_id);

				 List<DocumentsInfo> revdocs=renewalservice.getAllDocumentsReevidence(rev_id);
				
				//upload documents ends
				
				 System.out.println("REVEIDENCE DOCS"+revdocs.size());
				
				
				 String officer=reevidence.getOfficer_name();
				    String remarks=reevidence.getRemarks();
					String oldremark=reevidence.getRemark_details();
					
					
					System.out.println("old remarks"+oldremark);
					
					StringBuilder builder = new StringBuilder();
					
					//reevidence.setRemark_details(" "+remarks+" "+"officer:"+officer+" "+"Date:"+da+ builder.append("\n")+ oldremark);
					reevidence.setRemark_details(""+remarks+" - Officer: "+officer+" - Date: "+da+",Status:Re-evidence New"+"\n"+oldremark);

					
				 
				 
				 
				 
				     ModelAndView model=new ModelAndView("re-evidensing-preview");
				     model.addObject("passid", passid);
					 model.addObject("passport_info", passdetails);
				     model.addObject("visaid",visaid);
				     model.addObject("visainfo", visainfo);
					 model.addObject("search_value", search); 
				     model.addObject("user", user);
				     model.addObject("revid", rev_id);
				     model.addObject("docs", revdocs);
					 model.addObject("username", user.getName());
				     model.addObject("sav_id", rev_id);
					 //model.addObject("documents", doc);
				     model.addObject("docs", revdocs);
				     model.addObject("reevidence",reevidence );
				     model.addObject("applicant", applicant);
				     model.addObject("aid", aid);
				     
				return model;
				
				
				
				 
			 }
			 
			 
			 String officer=reevidence.getOfficer_name();
			    String remarks=reevidence.getRemarks();
				String oldremark=reevidence.getRemark_details();
				
				System.out.println("last remark in normal submit"+oldremark);
				
/*				applicant.setRemark_details("Remarks:"+remarks+" - Officer: "+officer+" - Date: "+d+"\n");
*/              System.out.println("visa id in reeevidence:"+visaid);
				
                reevidence.setRe_passid(passid);
                reevidence.setRe_visaid(visaid);
				//reevidence.setRemark_details("Remarks:"+remarks+" "+oldremark);
				reevidence.setRemark_details("Remarks:"+remarks+" "+oldremark+",Status:Re-evidence New");


			
			 Long rid=renewalservice.saveReevidenceInfobyId(reevidence);

			 
			 
			 System.out.println("reid in preview"+rid);
			
			 Long old_passnum_id=applicant.getPassport_info().getId();
			
		/*	
			if(rid!=null)
			{
				
				 
				 
				PassportInfo pass=renewalservice.getPassportDetailsbyId(old_passnum_id);
				
				 Long reference=(long) 1;
				
				
			

			}
			*/

			List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
			System.out.println("Files is "+files.length);
		//	String webappRoot = servletContext.getRealPath("/resources/images/");
			String uploadpath=MediaPath.UploadPath;
			System.out.println("Upload Path :"+uploadpath);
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
					System.out.println("Default value is :"+ doc_type[i]);
					System.out.println("File is :"+files[i].getOriginalFilename());
					DocumentsInfo doc = new DocumentsInfo();
					doc.setDoc_type(doc_type[i]);
					doc.setFile_name(files[i].getOriginalFilename());
					docs.add(doc);
					System.out.println("RID BEFORE SETTING:"+rid);
				  //  doc.setApplicant_id(rid);
					doc.setReevidence_id(rid);
					
				}
					
			}
			if(!docs.isEmpty()){
				visaapplicationservice.saveDocuments(docs);
				
			}
			
			
			List<DocumentsInfo> doc = renewalservice.getAllDocumentsReevidence(rid);
			
			
			//upload documents ends
			
			 System.out.println("REVEIDENCE DOCS"+doc.size());

			
			ReevidenceInfo rev=renewalservice.getReeveidenceDetailsById(rid);
			
			     ModelAndView model=new ModelAndView("re-evidensing-preview");
				
			     System.out.println(rev.getId());
			     model.addObject("passid", passid);
				 model.addObject("passport_info", passdetails);
			     model.addObject("visaid",visaid);
				 model.addObject("visainfo", visainfo);
			     model.addObject("search_value", search); 
				 model.addObject("user", user);
				 model.addObject("username", user.getName());
			     model.addObject("docs", doc);
			     model.addObject("sav_id", rid);
				 // model.addObject("documents", doc);
			     model.addObject("revid", rev.getId());
			     model.addObject("reevidence", rev ); /*reevidence*/
			     model.addObject("applicant", applicant);
			     model.addObject("aid", aid);
			     
			return model;
			
			
			
		}
		
		
		@RequestMapping(value="/re-evidensing1/{aid}/{revid}/preview/submit", method=RequestMethod.POST)
		public ModelAndView Reevidence1_visa_preview_submit(@ModelAttribute("reevidence") @Valid ReevidenceInfo reevidence,@PathVariable Long aid,@PathVariable Long revid, BindingResult result,HttpServletRequest request){
			
			
			
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			reevidence.setOfficer_name(user.getName());
			System.out.println("REVid:"+revid);
			System.out.println("INSIDE REEVIDENCEINFO SUBMIT"+reevidence.getId());
			System.out.println("INSIDE REEVIDENCEINFO SUBMIT"+reevidence.getRenewal_requestdate());
		    ApplicantInfo applicant = visaapplicationservice.getapplicant(aid);
		    Long applicant_id=applicant.getId();
		    Long old_passnum_id=applicant.getPassport_info().getId();
		    System.out.println("old pass_id"+old_passnum_id);
		  //  applicant.setPassport_info(reevidence);
			//final visaapplicationservice.updateApplicant(applicant);
			Long pass_id=applicant.getPassport_info().getId();
			System.out.println("new pass id:"+pass_id);
			ApplicantInfo applicantold=visaapplicationservice.getapplicant(aid);
			Long old_passnum_idd=applicantold.getPassport_info().getId();
			System.out.println("OLD PASS ID:"+old_passnum_id);
			PassportInfo passup=renewalservice.getPassportDetailsbyId(old_passnum_id);
			 /*25_07*/ // passup.setRev_id(pass_id);
			String old_passport_number=passup.getPassport_num();
			 /*25_07*/	//SETTING REV_ID AS FOR OLD PASSPORT.
		/*		renewalservice.setReevidenceId(old_passport_number);*/
			System.out.println("after updating revid");
			Long reference=(long) 1;
		/*	 at final reevidence.setPrevious_passid(old_passnum_id);*/
			 /*25_07*/	// reevidence.setRev_id(old_passnum_id);
		/*	 at final	 reevidence.setApp_id(aid);*/
			 //renewalservice.updatePassport(reevidence);
			// reevidence.setStatus("geninvoice");
			reevidence.setStatus("reevidence_check_eligibility");
			 reevidence.setApplicant_id(aid);
			 renewalservice.updateReevidenceInfo(reevidence);
			logger.info("*******************************REEVIDENCE REQUEST SUBMITTED BY:::"+user.getName()+"STATUS:::"+reevidence.getStatus()+"********************************");

			 return new ModelAndView("redirect:/renewal/reevidencelistapplications_byofficer");
			}
		
		
		/******************RE-evidencing new***********************/
		
		
		
		
		
		
		
		
		//older
		@RequestMapping(value="/re-evidensing/{aid}/preview/submit", method=RequestMethod.POST)
		public ModelAndView Reevidence_visa_preview_submit(@ModelAttribute("reevidence") @Valid PassportInfo reevidence,@PathVariable Long aid, BindingResult result){
			
				
			System.out.println("NEW pass num:"+reevidence.getPassport_num());
			
			
			
			
			
			
		     ApplicantInfo applicant = visaapplicationservice.getapplicant(aid);
		     Long applicant_id=applicant.getId();
		     

		     Long old_passnum_id=applicant.getPassport_info().getId();
		     
		     System.out.println("old pass_id"+old_passnum_id);
		     
		     
			//Long rid=renewalservice.saveReevidencebyId(reevidence);
			
			
			/*if(rid!=null)
			{
				 System.out.println("new pass_id"+rid);
				
				
		
				 applicant.setPassport_info(reevidence);
				 visaapplicationservice.updateApplicant(applicant);
		
				 
				PassportInfo pass=renewalservice.getPassportDetailsbyId(old_passnum_id);
				pass.setRev_id(rid);
				pass.setApp_id(applicant_id);
			   
				renewalservice.updatePassport(pass);
				
				
				
				
				System.out.println("old passport is updated with new id");

			}
			*/
		    /* PassportInfo pass=renewalservice.getPassportDetailsbyId(old_passnum_id);
				pass.setRev_id(rid);
				pass.setApp_id(applicant_id);
			   */
		     
		    // reevidence.setRev_id(old_passnum_id);
		     
		     
		  
		    applicant.setPassport_info(reevidence);
			 visaapplicationservice.updateApplicant(applicant);
			 
			Long pass_id=applicant.getPassport_info().getId();
			
			
			System.out.println("new pass id:"+pass_id);
			
			
			
			ApplicantInfo applicantold=visaapplicationservice.getapplicant(aid);
			
			 Long old_passnum_idd=applicantold.getPassport_info().getId();
			 
			 System.out.println("OLD PASS ID:"+old_passnum_id);
			 
			 PassportInfo passup=renewalservice.getPassportDetailsbyId(old_passnum_id);
			 
			 /*25_07*/ // passup.setRev_id(pass_id);
			 
			 String old_passport_number=passup.getPassport_num();
			 
			 /*25_07*/	//SETTING REV_ID AS FOR OLD PASSPORT.
				
			 
			 
				renewalservice.setReevidenceId(old_passport_number);
				
				System.out.println("after updating revid");
			 
			 
			 
			 Long reference=(long) 1;
			 
			// passup.setRev_id(reference);
			 
/*25_07*/	// reevidence.setRev_id(reference);
			 
			 
			 reevidence.setPrevious_passid(old_passnum_id);
			 /*25_07*/	// reevidence.setRev_id(old_passnum_id);
			 reevidence.setApp_id(aid);
			 renewalservice.updatePassport(reevidence);
			
			 return new ModelAndView("redirect:/visa/listapplications");
			 
			//ModelAndView modelview= new ModelAndView("search");
				
				
			
		    //return modelview;
			}
		
		
		
		//RENEWAL GET
		
		@RequestMapping(value="/application/{id}", method=RequestMethod.GET)
		public ModelAndView renew_application(@RequestParam(value="param", required=false, defaultValue="") String search,@RequestParam(value="visaid", required=false, defaultValue="") String visaid,@RequestParam(value="passid", required=false, defaultValue="") String passid, @PathVariable Long id , HttpServletRequest request){
			
			 System.out.println("SEARCH VALUE IN RENEWAL"+search);
			 Date d=new Date();
			 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			 String da=formatter.format(d);
             /*Long visa_id=visaapplicationservice.getVisaId(id);
             System.out.println("VISA ID IN RENEWAL GET"+visa_id);*/
			 System.out.println("APPLICANT ID:"+id);
			 List<VisaTypeInfo> visaTypes=visaapplicationservice.DistinctVisaType();
			 List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			//List<VisaTypeInfo> visaTypes=visaapplicationservice.DistinctVisaType();
			 ApplicantInfo applicant = visaapplicationservice.getapplicant(id);
			 String status=applicant.getStatus();
			 System.out.println("status:"+status);
			 Long category_id = applicant.getVisainfo().getCategory();
			 String category=visaapplicationservice.getCategorybyName((long) category_id);
			 Long Rev_id=applicant.getPassport_info().getRev_id();
			 System.out.println("REvid in Renewal"+Rev_id);
			 RenewalInfo renew= new RenewalInfo();
			 RenewalInfo renewal=new RenewalInfo();
			 renewal.setSponsor_name(applicant.getSponsor_name());
			 renewal.setSponsor_other(applicant.getSponsor_other());
			 VisaInfo visa=new VisaInfo();
			 visa.setVisa_type(applicant.getVisainfo().getVisa_type());
			 visa.setClassification(applicant.getVisainfo().getClassification());
			 visa.setCategory(applicant.getVisainfo().getCategory());
			
			    renew.setVisainfo(visa);
			
				System.out.println("if issued");
				ModelAndView modelview = new ModelAndView("renewal_request");
				modelview.addObject("passid", passid);
				modelview.addObject("visaid", visaid);
				modelview.addObject("applicant", applicant);
				modelview.addObject("renew", renew);
				modelview.addObject("renewal",renewal);
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationService.getuser(user_id);
				modelview.addObject("username",user.getName());
				modelview.addObject("visatypes", visaTypes);
				modelview.addObject("search_value", search);
				modelview.addObject("user", user);
				modelview.addObject("category", category);
				modelview.addObject("date", da);
				modelview.addObject("documents", doc);
				logger.info("****************************************RENWAL REUEST GET BY:::"+user.getName()+"******************************");

				return modelview;
				
			  // System.out.println("not issued");
			  
			    
				//return new ModelAndView("redirect:/visa/search");
			
			
		}
		
		//RENEWAL EDIT
		

		@RequestMapping(value="/application/{id}/{sav}", method=RequestMethod.GET)
		public ModelAndView visa_apply_new_edit(@RequestParam(value="param", required=false, defaultValue="") String search,@RequestParam(value="visaid", required=false, defaultValue="") String visaid,@RequestParam(value="passid", required=false, defaultValue="") String passid,Model model,@PathVariable Long id,@PathVariable Long sav, HttpServletRequest request){
			System.out.println("INSIDE NEW RENEWAL EDIT "+sav);
			
			 Date d=new Date();
			 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			 String da=formatter.format(d);
			 ModelAndView modelview = new ModelAndView("renewal_request");
			 Long user_id = (Long) request.getSession().getAttribute("USERID");
			 Users user = authenticationService.getuser(user_id);
			 modelview.addObject("username", user.getName());
			//Date d=new Date();
			 System.out.println("RENEWAL ID IN EDIT:"+sav);
			 RenewalInfo renewal=renewalservice.renewal(sav);
			 System.out.println("RENEWAL ID IN EDIT AFTER GETTING BY ID:"+renewal.getId());
			
			 Long duration=renewal.getVisainfo().getDuration();
			 Long type=renewal.getVisainfo().getDuration_type();
			 Long month=renewal.getVisainfo().getMonths();
			
			 List<VisaTypeInfo> visaTypes=visaapplicationservice.DistinctVisaType();

			 List<DocumentsInfo> rdoc=renewalservice.getAllDocumentsRenewal(sav);
			 String officer=renewal.getOfficer_name();
		     String remarks=renewal.getRemarks();
			 String oldremark=renewal.getRemark_details();
			 System.out.println("documents details"+rdoc.toString());
			 System.out.println("APPLICANT ID:"+id);
			
			 List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			
			
			
			
			ApplicantInfo applicant = visaapplicationservice.getapplicant(id);
			String status=applicant.getStatus();
			System.out.println("status:"+status);
			
/*			Long category_id = applicant.getVisainfo().getCategory();
*/			Long category_id = renewal.getVisainfo().getCategory();

			String category=visaapplicationservice.getCategorybyName((long) category_id);
			/*ApplicantInfo appli=visaapplicationservice.getapplicant(sav);

			 renewal.setPassport_id(appli.getPassport_info().getId());*/

			
			//modelview.addObject("dur",duration);
			
			//modelview.addObject("rid", sav);
			modelview.addObject("visatypes", visaTypes);
			modelview.addObject("visaid", visaid);
			modelview.addObject("passid", passid);
			modelview.addObject("search_value", search);
			modelview.addObject("user", user);
			modelview.addObject("lastupdated", oldremark);
			modelview.addObject("date", da);
			modelview.addObject("category", category);
			modelview.addObject("dura", month);
			modelview.addObject("applicant", applicant);
			modelview.addObject("documents1", rdoc);
			modelview.addObject("username", user.getName());
			//modelview.addObject("appid", id);
			modelview.addObject("documents", doc);
			modelview.addObject("renewal",renewal);
			System.out.println("RENEWAL ID BEFORE RETURN:"+renewal.getId());
			modelview.addObject("re_sid", renewal.getId());
			return modelview;
			
			
			
			
		
			
			
		}
		
		
		

		
		@RequestMapping(value="/application/{idd}/preview", method=RequestMethod.POST)
		public ModelAndView renew_application_preview(@RequestParam(value="param", required=false, defaultValue="") String search,@RequestParam(value="visaid", required=false, defaultValue="") String visaid,@RequestParam(value="passid", required=false, defaultValue="") String passid, @ModelAttribute("renewal") @Valid RenewalInfo renewal, @PathVariable Long idd,@RequestParam(value="files", required=false, defaultValue="") MultipartFile files[],@RequestParam(value="doc_type", required=false, defaultValue="") String[] doc_type,

			 BindingResult result,HttpServletRequest request){
			 Long user_id = (Long) request.getSession().getAttribute("USERID");
			 Users user = authenticationService.getuser(user_id);
			 ApplicantInfo appli=visaapplicationservice.getapplicant(idd);
			
			 Date d=new Date();
			 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			 String da=formatter.format(d);
			 System.out.println("applicant id:"+idd);
			
			
			 Long othr=renewal.getVisainfo().getDuration();
			 System.out.println("Other value in renewal:"+othr);
			 Long yr=renewal.getVisainfo().getDuration_type();
			 System.out.println("year or month value in renewal:"+yr);
		     System.out.println("APPLICANT ID IN RENEWAL"+renewal.getApplicant_id());
			 System.out.println("Renewal id in renewal"+renewal.getId());
			

			

		   
			
		//validation	
			//renewalformvalidator.validate(renewal,result);
			if(result.hasErrors())
			{
				List<DocumentsInfo> vdoc = visaapplicationservice.getAllDocuments(idd);

				
				System.out.println("APPLICANT ID IN validation:"+idd);
				ModelAndView modelview= new ModelAndView("renewal_request");
				ApplicantInfo applicant=visaapplicationservice.getapplicant(idd);
				Long category_id = applicant.getVisainfo().getCategory();
				String category=visaapplicationservice.getCategorybyName((long) category_id);
				modelview.addObject("visaid", visaid);
				modelview.addObject("passid", passid);
				modelview.addObject("search_value", search);
				modelview.addObject("type", yr);
				modelview.addObject("user", user);
				modelview.addObject("user", user);
				modelview.addObject("category",category);
				modelview.addObject("pdocuments", vdoc);
				modelview.addObject("renewal",renewal);
				modelview.addObject("applicant", applicant);
				//modelview.addObject("id",id);
				return modelview;
			}
			
			Long rid=renewal.getId();
			
			System.out.println("RENEWAL ID in LONG"+rid);
			
			
			
			if(rid!=null)
			{
				String officer=renewal.getOfficer_name();
			    String remarks=renewal.getRemarks();
				String oldremark=renewal.getRemark_details();
				
				System.out.println("old remarks"+oldremark);
				
				StringBuilder builder = new StringBuilder();
				
/*				renewal.setRemark_details("Remarks:"+remarks+" "+"officer:"+officer+" "+"Date:"+da+ builder.append("\n")+ oldremark);
*/
				renewal.setRemark_details(""+remarks+" - Officer: "+officer+" - Date: "+da+",Status:Apply Renewal"+"\n"+oldremark);
				//renewal.setRemark_details(" "+remarks+" "+"officer:"+officer+" "+"Date:"+da+ builder.append("\n")+ oldremark);
				System.out.println("INSIDE IF");
				
	            // RenewalInfo renewals=renewalservice.renewal(rid);
				//renewals.setApplicant_id(id);
				System.out.println("New duration:"+renewal.getVisainfo().getDuration());
				
				if(othr!=null)
				{
									
					if(othr==0)
					{
						if(yr==0)
						{
							Long mon=renewal.getVisainfo().getMonths();
							Long year=mon*12;
							System.out.println("month to year value:"+year);
							renewal.getVisainfo().setDuration(year);
						}
						if(yr==1)
						{
							Long month1=renewal.getVisainfo().getMonths();
							renewal.getVisainfo().setDuration(month1);
						}
						
					}
				}
				
				
			    renewalservice.updateVisaRenewal(renewal);
				
				ModelAndView modelview = new ModelAndView("visa-renewal-preview");
				

				List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
				System.out.println("Files is "+files.length);
				//String webappRoot = servletContext.getRealPath("/resources/images/");
				String uploadpath=MediaPath.UploadPath;
				System.out.println("Upload Path :"+uploadpath);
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
						System.out.println("Default value is :"+ doc_type[i]);
						System.out.println("File is :"+files[i].getOriginalFilename());
						DocumentsInfo doc = new DocumentsInfo();
						doc.setDoc_type(doc_type[i]);
						doc.setFile_name(files[i].getOriginalFilename());
						docs.add(doc);
					    //doc.setApplicant_id(sav_id);
					    doc.setRenewal_id(rid);
						
					}
						
				}
			
				System.out.println("sav_id"+rid);
				

				if(!docs.isEmpty()){
					
					
					visaapplicationservice.saveDocuments(docs);
				}
				
				
			System.out.println("type"+renewal.getVisainfo().getVisa_type());
			ApplicantInfo applicant=visaapplicationservice.getapplicant(idd);
			
			
			//Long category_id = applicant.getVisainfo().getCategory();
			Long category_id = renewal.getVisainfo().getCategory();
			String category=visaapplicationservice.getCategorybyName((long) category_id);
			
			
			if(result.hasErrors()){
				System.out.println("System has errors"+result.toString());
				return new ModelAndView("renewal_request");
			}
			
			
			System.out.println("RENEWAL ID BEFORE GETTING:"+rid);	
			
			List<DocumentsInfo> rdoc = renewalservice.getAllDocumentsRenewal(rid);
			
			
			List<DocumentsInfo> pdoc = visaapplicationservice.getAllDocuments(idd);
			modelview.addObject("visaid", visaid);
			modelview.addObject("passid", passid);
			modelview.addObject("search_value", search);
			modelview.addObject("type", yr);
			modelview.addObject("user", user);
			modelview.addObject("category", category);
			modelview.addObject("pdocuments", pdoc);
			modelview.addObject("rid", rid);
			modelview.addObject("documents", rdoc);
			modelview.addObject("renewal",renewal);
			modelview.addObject("applicant", applicant);
			modelview.addObject("id",idd);
			return modelview;
				
				
				
			}
			String officer=renewal.getOfficer_name();
		    String remarks=renewal.getRemarks();
			String oldremark=renewal.getRemark_details();
			
			System.out.println("last remark in renewal normal submit"+oldremark);
		
			renewal.setRemark_details("Remarks:"+remarks+" "+oldremark+",Status:Apply Renewal");
			
			
			
			List<DocumentsInfo> pdoc = visaapplicationservice.getAllDocuments(idd);
			
/*			@RequestParam(value="files", required=false, defaultValue="") MultipartFile files[],@RequestParam(value="doc_type", required=false, defaultValue="") String[] doc_type
*/			
			
		 //renewal.setStatus("check_eligibility");
			
			
			if(othr!=null){
				
		
			if(othr==0)
			{
				if(yr==0)
				{
					Long mon=renewal.getVisainfo().getMonths();
					Long year=mon*12;
					System.out.println("month to year value:"+year);
					renewal.getVisainfo().setDuration(year);
				}
				if(yr==1)
				{
					Long month1=renewal.getVisainfo().getMonths();
					renewal.getVisainfo().setDuration(month1);
				}
				
			}
			}
			
		
			
		//System.out.println("RENEWAL ID IS:"+sav_id);
			
		 renewal.setApplicant_id(idd);
		 renewal.setPassport_id(appli.getPassport_info().getId());
		 
		 PaymentInfo payment = new PaymentInfo();
		 VisaTypeInfo vti  = visaapplicationservice.getvisatypebyId(renewal.getVisainfo().getCategory());
		System.out.println("VISA FEE IN RENEWALLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLLL");
		System.out.println("VISA FEE"+vti.getFees());
		System.out.println("PROCESS FEE"+vti.getProcessing_fees());
		 
		 payment.setTotal_amount(BigDecimal.valueOf(vti.getFees()));
		 payment.setProcessing_fee(BigDecimal.valueOf(vti.getProcessing_fees()));
		 renewal.setPaymentinfo(payment);
		
		 System.out.println("Pass id in renewal:"+appli.getPassport_info().getId());
	     Long sav_id=renewalservice.saveVisabyId(renewal);
			
	     
	       System.out.println("Renewal id after saving:"+renewal.getId());
	     
	       System.out.println("Applicant id after saving:"+renewal.getApplicant_id());
	        
	     
			List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
			System.out.println("Files is "+files.length);
			//String webappRoot = servletContext.getRealPath("/resources/images/");
			String uploadpath=MediaPath.UploadPath;
			System.out.println("Upload Path :"+uploadpath);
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
					System.out.println("Default value is :"+ doc_type[i]);
					System.out.println("File is :"+files[i].getOriginalFilename());
					DocumentsInfo doc = new DocumentsInfo();
					doc.setDoc_type(doc_type[i]);
					doc.setFile_name(files[i].getOriginalFilename());
					docs.add(doc);
				    //doc.setApplicant_id(sav_id);
				    doc.setRenewal_id(sav_id);
					
				}
					
			}
		
			System.out.println("RENEWAL ID IN DOCUMENT IS"+sav_id);

			if(!docs.isEmpty()){
				visaapplicationservice.saveDocuments(docs);
			}
			
			
		System.out.println("type"+renewal.getVisainfo().getVisa_type());
		ApplicantInfo applicant=visaapplicationservice.getapplicant(idd);
		
		if(result.hasErrors()){
			System.out.println("System has errors"+result.toString());
			return new ModelAndView("renewal_request");
		}
		Long category_id = renewal.getVisainfo().getCategory();
		String category=visaapplicationservice.getCategorybyName((long) category_id);
		
		
		ModelAndView modelview = new ModelAndView("visa-renewal-preview");
		List<DocumentsInfo> doc = renewalservice.getAllDocumentsRenewal(sav_id);

		RenewalInfo renewal1=renewalservice.renewal(sav_id);
		modelview.addObject("visaid", visaid);
		modelview.addObject("passid", passid);
	   // renewal.setStatus("re_dirapproval1");
		modelview.addObject("search_value", search);
		modelview.addObject("type", yr);
		modelview.addObject("user", user);
		modelview.addObject("category",category);
		modelview.addObject("pdocuments", pdoc);
		modelview.addObject("rid", sav_id);
		modelview.addObject("documents", doc);
		modelview.addObject("renewal",renewal1);
		modelview.addObject("applicant", applicant);
		modelview.addObject("id",idd);
		return modelview;
		
			}
		


		//SUBMIT
		
		@RequestMapping(value="/application/{id}/{rid}/preview/submit", method=RequestMethod.POST)
		public ModelAndView renew_application_preview_submit(@ModelAttribute("renewal") @Valid RenewalInfo renewal ,@PathVariable Long id,@PathVariable Long rid,
				BindingResult result,HttpServletRequest request){
			
			 Date d=new Date();
			 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			 String da=formatter.format(d);
			
			 Long user_id = (Long) request.getSession().getAttribute("USERID");
			 Users user = authenticationService.getuser(user_id);
			
			System.out.println("APPLICANT ID IN first SUBMIT:"+id);

			System.out.println("duration submit"+renewal.getVisainfo().getDuration());
			
			System.out.println("RENEWAL ID:"+rid);
			
			if(result.hasErrors()){
				System.out.println("System has errors"+result.toString());
				System.out.println("Applicant is "+renewal.toString());
				return new ModelAndView("visa_applicationform");
			}
			
		   //renewal.setApplicant_id(id);
		   renewal.setStatus("check_eligibility");
	       renewalservice.updateVisaRenewalstatus(rid);
	        
	         
			//renewal.setStatus("check_eligibility");//  re_dirapproval1
			//renewal.setApplicant_id(id);
			//renewalservice.updateVisaRenewal(renewal);
			//renewalservice.saveVisaRenewal(renewal);
	       logger.info("********************************************RNEWAL REQUEST SUBMMITTED BY:::"+user.getName()+"STATUS:::"+renewal.getStatus()+"*************************************");
			return new ModelAndView("redirect:/visa/renewal/listapplications");
			
			
		}
		
		@RequestMapping(value="/view/{idd}/{pid}", method=RequestMethod.GET)
	    public ModelAndView viewRenewal(@PathVariable Long idd,@PathVariable Long pid,HttpServletRequest request) {
			System.out.println("inside renewal view");
	        ModelAndView modelAndView = new ModelAndView("renewal_view");
	        System.out.println("Integer id is "+idd);
	        
	        Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
	        
	        
	        RenewalInfo renewal=renewalservice.renewal(idd);
	        
	        PassportInfo passport=renewalservice.getPassportDetailsbyId(renewal.getPassport_id());
	      
	        System.out.println("passnum"+passport.getPassport_num());
	        
	        ApplicantInfo applicant = visaapplicationservice.getapplicant(renewal.getApplicant_id());
	        Long category_id = renewal.getVisainfo().getCategory();
	        
			String category=visaapplicationservice.getCategorybyName((long) category_id);
	        
	        List<DocumentsInfo> doc=renewalservice.getAllDocumentsRenewal(idd);
	        
	        List<DocumentsInfo> pdoc=visaapplicationservice.getAllDocuments(pid);
	        
	        Long type=renewal.getVisainfo().getDuration_type();
	        
	        modelAndView.addObject("passport_info", passport);
	        modelAndView.addObject("type", type);
	        modelAndView.addObject("user", user);
	        modelAndView.addObject("category",category);
	        modelAndView.addObject("pdocuments", pdoc);
	        modelAndView.addObject("documents", doc);
	        modelAndView.addObject("id", idd);
	        modelAndView.addObject("applicant", applicant);
	        modelAndView.addObject("renewal",renewal);
	        return modelAndView;
	    }
		
		
		
		//Renewal Edit
		
		@RequestMapping(value="/renewaledit/{id}/{rid}", method=RequestMethod.GET)
		public ModelAndView renew_edit( @PathVariable Long id ,@PathVariable Long rid, HttpServletRequest request){
			
			 Date d=new Date();
			 SimpleDateFormat formatter = new SimpleDateFormat("E, MMM dd yyyy, hh:mm:ss a");
			 String da=formatter.format(d);
			


	       
			
			
			System.out.println("APPLICANT ID:"+id);
			
			List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
			
			Long prev_app_id=id;
			
			RenewalInfo renewal=renewalservice.renewal(rid);
			
			List<DocumentsInfo> docs=renewalservice.getAllDocumentsRenewal(rid);
			
			ApplicantInfo applicant = visaapplicationservice.getapplicant(id);
			String status=applicant.getStatus();
			System.out.println("status:"+status);
			
				System.out.println("inside iff");
				ModelAndView modelview = new ModelAndView("renewal_request");
				modelview.addObject("applicant", applicant);
				modelview.addObject("renewal",new RenewalInfo());
				modelview.addObject("id",id);
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationService.getuser(user_id);
				modelview.addObject("username", user.getName());
				modelview.addObject("user", user);
				
				
				
				modelview.addObject("rdoc", docs);
				modelview.addObject("renewal", renewal);
				modelview.addObject("appid", id);
				modelview.addObject("documents", doc);
				return modelview;
				
			
			
		
		}
		
		
		

		@RequestMapping(value="/listapplications_byofficer", method=RequestMethod.GET)
		public String visa_list_application_byofficer(@RequestParam(value= "officer",required=false) String officer,@RequestParam(value= "status",required=false,defaultValue="no") String status,@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid, Model model, HttpServletRequest request){
			//Session session =sessionFactory.getCurrentSession();
			
			VisaInfo visainfo = new VisaInfo();
			 if(visaid!=null)
			 {
					 visainfo=visaapplicationservice.visadetails(visaid);

			 }
			
			
			System.out.println("INSIDE NEW CONTROLLER");
			
			
			System.out.println("outside officer"+officer);
			
			
			

			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("USER_NAME"+users);
		
			List<Users> names=authenticationService.getNamesof();
			
			
			
			if(officer==null)
			{
			System.out.println("inside null status"+officer);
			role.getRole_name();
			List<RenewalInfo> applicants = renewalservice.listofRenewals();
			Collections.reverse(applicants);
			//List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants, role.getRole_name());
			 model.addAttribute("visaid",visaid);
		     model.addAttribute("visainfo", visainfo);
			 model.addAttribute("user", user);
			 model.addAttribute("renewallist", applicants);
			 model.addAttribute("role", role);
			 model.addAttribute("username", names);	
			
			return "list-of-visa-renewal";
			}
			else if(null !=officer && !status.equals("no"))
			{
				
				
				System.out.println("inside BOTH OFFICER AND STATUS In officer"+status+""+officer);
				role.getRole_name();
				Long count=renewalservice.countpagination_officer_and_status(status, officer);
				List<RenewalInfo> officer_filter=renewalservice.getRenewalInfos_byofficer_and_status(status, officer);
				Collections.reverse(officer_filter);
				 model.addAttribute("visaid",visaid);
			     model.addAttribute("visainfo", visainfo);
				 model.addAttribute("user", user);
				 model.addAttribute("renewallist",officer_filter);
				 model.addAttribute("username", names);	
				 model.addAttribute("count",count);
				 model.addAttribute("stat", status);
				 model.addAttribute("off", officer);			
				 model.addAttribute("role", role);
				return "list-of-visa-renewal";
				
			}
			
			
			else if(!officer.trim().equals(null))
			{
				
				System.out.println("inside NOT NULL  officer"+officer);
				role.getRole_name();
				List<RenewalInfo> applicants = renewalservice.listofRenewals();
				//List<ApplicantInfo> applicantstatus = visaapplicationservice.getApplicantInfos_bystatus(applicants,status);
				System.out.println("list"+applicants);
				//List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants, role.getRole_name());
				List<RenewalInfo> officer_filter=renewalservice.getRenewalInfos_byofficer(officer);
				 Collections.reverse(officer_filter);
				 System.out.println("Listbyofficername"+officer_filter);
				//System.out.println("issued date"+ officer_filter.iterator().next().getVisainfo().getIssued_date());
				//model.addAttribute("issueddate", applicants);
				 model.addAttribute("visaid",visaid);
			     model.addAttribute("visainfo", visainfo);
				 model.addAttribute("user", user);
				 model.addAttribute("renewallist",officer_filter);
				 model.addAttribute("username", names);	
				 model.addAttribute("role", role);
				 model.addAttribute("off", officer);			
				 return "list-of-visa-renewal";
				
				
			}
			
			
			else
			{
				System.out.println("inside checking else");
				role.getRole_name();
				List<RenewalInfo> applicants = renewalservice.listofRenewals();
				//List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants, role.getRole_name());
				Collections.reverse(applicants);
				model.addAttribute("visaid",visaid);
			    model.addAttribute("visainfo", visainfo);
				model.addAttribute("user", user);
				model.addAttribute("username", names);	
				model.addAttribute("renewallist", applicants);
				model.addAttribute("role", role);
				return "list-of-visa-renewal";
				
				
				
			}
			
			
		
			
		}
		
		
		//report of renewal
		
		/*//GET Methods 
				@RequestMapping(value="/list_report", method=RequestMethod.GET)
				@ResponseBody
				public ModelAndView visa_report_renewal(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes){
					//Session session =sessionFactory.getCurrentSession();
					System.out.println("outside status"+param1);
					System.out.println("outside officer"+param2);
					
					
					

					Long user_id = (Long) request.getSession().getAttribute("USERID");
					Users user = authenticationService.getuser(user_id);
					System.out.println("inside checking");
					Roles role = authenticationService.get_role(user.getRole_id());
					String users=user.getName();
					System.out.println("USER_NAME"+users);
					
				
					List<Users> names=authenticationService.getNamesof();
					
					
				
					role.getRole_name();
					
				original	List<ApplicantInfo> applicants = visaapplicationservice.getApplicantInfos();
					
					
				working   List<ApplicantInfo> applicants = visaapplicationservice.listpagination(offset, maxResults);

					List<RenewalInfo> renewals = renewalservice.listofRenewalsbydate(offset, maxResults, param1	, param2);
					
					Long c=(long) renewals.size();
					
					if(c==0)
					{
						System.out.println("inside zero");
						model.addAttribute("message", "No Records Found!");
						//attributes.addFlashAttribute("message","No Records Found.");
						
					}
					
					System.out.println("size is"+c);
					
				Long count=visaapplicationservice.countpagination();
					
				System.out.println("COUNT IN REPORT"+count);
					
					
					
				//List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants, role.getRole_name());
					model.addAttribute("count",c);
					model.addAttribute("offset", offset);
					model.addAttribute("username", names);	
					model.addAttribute("applicantlist", renewals);
					model.addAttribute("role", role);
				
					
					  ModelAndView modelview = new ModelAndView("report/renewal_report");
					
					
					return modelview;
			  
			  
				}  */
		
		
		@RequestMapping(value="/renewal_fee_report", method=RequestMethod.GET)
		@ResponseBody
		public ModelAndView renewalfee_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes)
		
		{
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("USER_NAME"+users);
			List<Users> names=authenticationService.getNamesof();
			role.getRole_name();
			List<RenewalInfo>renewal_fee_list=renewalservice.listofRenewalsbydate(offset, maxResults, param1,param2);
			Long c=(long) renewal_fee_list.size();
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
			model.addAttribute("applicantlist", renewal_fee_list);
			model.addAttribute("role", role);
			ModelAndView modelview = new ModelAndView("report/renewal_fee_report");
			return modelview;
			
		}
		
		
		
		@RequestMapping(value="/reevidencefee_fee_report", method=RequestMethod.GET)
		@ResponseBody
		public ModelAndView reevidencefee_fee_report(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes)
		{
			
			System.out.println("inside reevidence fee controller");
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("USER_NAME"+users);
			List<Users> names=authenticationService.getNamesof();
			role.getRole_name();
			List<ReevidenceInfo>reevidence_fee_list=visaapplicationservice.listbydate_reevidence_payment(offset, maxResults, param1,param2);

			
			//List<RenewalInfo>renewal_fee_list=renewalservice.listofRenewalsbydate(offset, maxResults, param1,param2);
			Long c=(long) reevidence_fee_list.size();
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
			model.addAttribute("reevidencelist", reevidence_fee_list);
			model.addAttribute("role", role);
			ModelAndView modelview = new ModelAndView("report/reevidence_fee_report");
			return modelview;
			
		}
		
		@RequestMapping(value="/renewal_list_report", method=RequestMethod.GET)
		@ResponseBody
		public ModelAndView renewal_list(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false) String officer, Model model,Integer offset,@RequestParam(value= "param1",required=false) Date param1,@RequestParam(value= "param2",required=false) Date param2, Integer maxResults, HttpServletRequest request,RedirectAttributes attributes)
		{
			Long user_id = (Long) request.getSession().getAttribute("USERID");
			Users user = authenticationService.getuser(user_id);
			System.out.println("inside checking");
			Roles role = authenticationService.get_role(user.getRole_id());
			String users=user.getName();
			System.out.println("USER_NAME"+users);
			List<Users> names=authenticationService.getNamesof();
			role.getRole_name();
			List<RenewalInfo>renewal_fee_list=renewalservice.listofRenewalsbydate(offset, maxResults, param1,param2);
			Long c=(long) renewal_fee_list.size();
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
			model.addAttribute("applicantlist", renewal_fee_list);
			model.addAttribute("role", role);
			ModelAndView modelview = new ModelAndView("report/renewal_report");
			return modelview;
			
		}
		
		  @RequestMapping(value="/getInvoicetemplate", method=RequestMethod.POST)
		  public @ResponseBody String getInvoicetemplate(@RequestParam Long app_id){
			  
			  System.out.println("Search Value is "+app_id);
			  
			  RenewalInfo renewal=renewalservice.renewal(app_id);
			  Long id=renewal.getApplicant_id();
			  System.out.println("APplicant id"+id);
			  
			  ApplicantInfo app = visaapplicationservice.getapplicant(id);
			  
			  
			  
			
			  
			  TemplatesInfo templatesInfo = visaapplicationservice.getTemplatebyName("invoice_template");
			  
			  String invoice_template = renewalservice.prepareInvoiceTemplateRenewal(templatesInfo.getTemplate(),app, renewal);
			  
			  return invoice_template;
		  }
		
		

			@RequestMapping(value="/reevidencelistapplications_byofficer", method=RequestMethod.GET)
			public String visa_list_reveidence_byofficer(@RequestParam(value= "status",required=false) String status,@RequestParam(value= "officer",required=false,defaultValue="no") String officer,@RequestParam(value="visaid", required=false, defaultValue="")  Long visaid,@RequestParam(value="passid", required=false, defaultValue="")  Long passid, Model model, HttpServletRequest request){
				//Session session =sessionFactory.getCurrentSession();
				
				VisaInfo visainfo = new VisaInfo();
				 if(visaid!=null)
				 {
						 visainfo=visaapplicationservice.visadetails(visaid);

				 }
				
				System.out.println("INSIDE NEW CONTROLLER");
				System.out.println("outside officer"+status);
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationService.getuser(user_id);
				System.out.println("inside checking");
				Roles role = authenticationService.get_role(user.getRole_id());
				String users=user.getName();
				System.out.println("USER_NAME"+users);
			
				List<Users> names=authenticationService.getNamesof();
				
				
				
				if(status==null)
				{
				System.out.println("inside null status"+status);
				role.getRole_name();
				List<ReevidenceInfo> reevidence = renewalservice.listofReevidence();
				 Collections.reverse(reevidence);
				//List<ApplicantInfo> appls = visaapplicationservice.sortByRole(applicants, role.getRole_name());
				 model.addAttribute("visaid",visaid);
			     model.addAttribute("visainfo", visainfo);
				 model.addAttribute("user", user);
				 model.addAttribute("reevidence", reevidence);
				 model.addAttribute("role", role);
				 model.addAttribute("username", names);
				 model.addAttribute("searchList", searchList);
				
				return "listReevidence";
				}
				
				else if(null !=status && !officer.equals("no")){
					
					System.out.println("inside NOT NULL  officer"+status);
					role.getRole_name();
					List<RenewalInfo> applicants = renewalservice.listofRenewals();
					System.out.println("list"+applicants);
					List<ReevidenceInfo> reevidence=renewalservice.listofReevidence_by_officer_and_status(officer, status);
					Collections.reverse(reevidence);
					System.out.println("Listbyofficername"+reevidence);
					 model.addAttribute("visaid",visaid);
				     model.addAttribute("visainfo", visainfo);
					 model.addAttribute("user", user);
					 model.addAttribute("reevidence", reevidence);
					 model.addAttribute("role", role);
					 model.addAttribute("username", names);	
					 model.addAttribute("role", role);
					 model.addAttribute("stat", status);
					 model.addAttribute("off", officer);
					return "listReevidence";
					
				}
				
				else if(!status.trim().equals(null))
				{
					
					System.out.println("inside NOT NULL  officer"+status);
					role.getRole_name();
					List<RenewalInfo> applicants = renewalservice.listofRenewals();
					System.out.println("list"+applicants);
					List<ReevidenceInfo> reevidence=renewalservice.listofReevidence(status);
					Collections.reverse(reevidence);
					System.out.println("Listbyofficername"+reevidence);
					 model.addAttribute("visaid",visaid);
				     model.addAttribute("visainfo", visainfo);
					 model.addAttribute("user", user);
					 model.addAttribute("reevidence", reevidence);
					 model.addAttribute("role", role);
					 model.addAttribute("username", names);	
					 model.addAttribute("stat", status);
					 model.addAttribute("role", role);
					return "listReevidence";
					
					
				}
				
				
				else
				{
					System.out.println("inside null status"+status);
					role.getRole_name();
					List<ReevidenceInfo> reevidence = renewalservice.listofReevidence();
					 Collections.reverse(reevidence);
					 model.addAttribute("visaid",visaid);
				     model.addAttribute("visainfo", visainfo);
					 model.addAttribute("user", user);
					 model.addAttribute("reevidence", reevidence);
					 model.addAttribute("role", role);
					 model.addAttribute("username", names);	
					
					return "listReevidence";
					
				}
				
				
			
				
			}
			
			

			@RequestMapping(value="/reevidencelistapplications_byofficer1", method=RequestMethod.GET)
			public String visa_list_reveidence_byofficer1(@RequestParam(value= "officer",required=false) String officer,@RequestParam(value= "status",required=false,defaultValue="no") String status, Model model, HttpServletRequest request){
				//Session session =sessionFactory.getCurrentSession();
				System.out.println("INSIDE NEW CONTROLLER");
				System.out.println("outside officer"+officer);
				Long user_id = (Long) request.getSession().getAttribute("USERID");
				Users user = authenticationService.getuser(user_id);
				System.out.println("inside checking");
				Roles role = authenticationService.get_role(user.getRole_id());
				String users=user.getName();
				System.out.println("USER_NAME"+users);
			
				List<Users> names=authenticationService.getNamesof();
				
				
				
				if(officer==null)
				{
				 System.out.println("inside null status"+officer);
				 role.getRole_name();
				 List<ReevidenceInfo> reevidence = renewalservice.listofReevidence();
				 Collections.reverse(reevidence);
				 model.addAttribute("user", user);
				 model.addAttribute("reevidence", reevidence);
				 model.addAttribute("role", role);
				 model.addAttribute("username", names);	
				return "listReevidence";
				}
				
				else if(null !=officer && !status.equals("no")){
					
					System.out.println("inside NOT NULL  officer"+officer);
					role.getRole_name();
					List<RenewalInfo> applicants = renewalservice.listofRenewals();
					System.out.println("list"+applicants);
					List<ReevidenceInfo> reevidence=renewalservice.listofReevidence_by_officer_and_status(officer, status);
					 Collections.reverse(reevidence);
					 System.out.println("Listbyofficername"+reevidence);
					 model.addAttribute("user", user);
					 model.addAttribute("reevidence", reevidence);
					 model.addAttribute("role", role);
					 model.addAttribute("username", names);	
					 model.addAttribute("stat", status);
					 model.addAttribute("off", officer);
					 model.addAttribute("role", role);
					return "listReevidence";
					
				}
				
				
				else if(!officer.trim().equals(null))
				{
					
					System.out.println("inside NOT NULL  officer"+officer);
					role.getRole_name();
					List<RenewalInfo> applicants = renewalservice.listofRenewals();
					System.out.println("list"+applicants);
					List<ReevidenceInfo> reevidence=renewalservice.listofReevidenceByofficer(officer);
					 Collections.reverse(reevidence);
					 System.out.println("Listbyofficername"+reevidence);
					 model.addAttribute("user", user);
					 model.addAttribute("reevidence", reevidence);
					 model.addAttribute("role", role);
					 model.addAttribute("username", names);	
					 model.addAttribute("off", officer);
					 model.addAttribute("role", role);
					return "listReevidence";
					
					
				}
				
				
				else
				{
					System.out.println("inside null status"+officer);
					role.getRole_name();
					List<ReevidenceInfo> reevidence = renewalservice.listofReevidence();
					Collections.reverse(reevidence);
					 model.addAttribute("user", user);
					 model.addAttribute("reevidence", reevidence);
					 model.addAttribute("role", role);
					 model.addAttribute("username", names);	
					 return "listReevidence";
					
				}
				
				
				
				
				
			
				
			}
					
		  
@RequestMapping(value="/reevidenced/visaletter", method=RequestMethod.POST) 
@ResponseBody 
public String getReVisaletter(@RequestParam(value= "rev_id",required=false) Long rev_id){ 
	
	System.out.println("RE-EVIDENCED ID IN REV-VISALETTER"+rev_id);
	
	TemplatesInfo template_info = adminservice.getTembynameandtype("reevidence_template", "visa_letter");
	String template  = template_info.getTemplate();
	String processed_template = renewalservice.prepareReVisaLetter(rev_id, template);
	return processed_template; 
	
}

@RequestMapping(value="/reevidenced/sendvisaemail", method=RequestMethod.POST)
public @ResponseBody String sendRenewalVisaEmail(@RequestParam Long rev_id) throws FileNotFoundException{
	  System.out.println("Applicant Id on send Email is :"+rev_id);
	  ReevidenceInfo info = renewalservice.getReeveidenceDetailsById(rev_id);
	  ApplicantInfo applicant = visaapplicationservice.getapplicant(info.getApplicant_id());
	  
	  
	  
	 // RenewalInfo renewalinfo = visarenewalservice.renewal(renewalid);
	  //ApplicantInfo applicant = visaapplicationservice.getapplicant(renewalinfo.getApplicant_id());
	  String first_name ="";
	  String visa_number = "";
	  String sur_name ="";
	  if(applicant.getEmail() == null || applicant.getEmail() == ""){
		  System.out.println("Applicant Email is Empty");
		  return "no";
	  }else{
		  System.out.println("Applicant Email is not Empty");
	  
	  if(info.getPassport_info().getFirst_name() != ""){
		  first_name = applicant.getPassport_info().getFirst_name();
	  }
	  if(info.getPassport_info().getSur_name() != ""){
		  sur_name = applicant.getPassport_info().getSur_name();
	  }
	  if(applicant.getVisainfo().getVisa_number() !=""){
		  visa_number = applicant.getVisainfo().getVisa_number();
	  }
	  
	  String webappRoot = servletContext.getRealPath("/resources/templates/");
	  String fileName = webappRoot+"welcome.html";
	  
	  //String fileName = "templates/welcome.html";
	  StringBuilder result = new StringBuilder("");

		//Get file from resources folder
		File file1 = new File(fileName);

		try (Scanner scanner = new Scanner(file1)) {

			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				line = line.replace("{{ first_name }}", sur_name +" "+ first_name);
				line = line.replace("{{ visa_number }}", visa_number);
				result.append(line).append("\n");
			}

			scanner.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

		 VisaTypeInfo typeInfo = visaapplicationservice.getvisatypebyId(applicant.getVisainfo().getCategory());
		 TemplatesInfo template =  adminservice.getTembynameandtype("reevidence_template", "visa_letter");
		 String final_template = renewalservice.prepareReVisaLetter(rev_id, template.getTemplate());
		//final String FILE_NAME = "C:\\docs\\visa_letter_reevidence"+rev_id+".pdf";//mirror
			final String FILE_NAME = MediaPath.Mail_letter+"visa_letter_reevidence"+rev_id+".pdf";//mirror

		 //final String FILE_NAME = "D:\\docs\\visa_letter_reevidence"+rev_id+".pdf";//live
		
		 //final String FILE_NAME = "E:\\docs\\visa_letter_reevidence"+rev_id+".pdf";
		 //final String FILE_NAME = "/home/admin9/docs/visa_letter_rev"+ rev_id+".pdf";
		 //final String FILE_NAME = "E:\\docs\\visa_letter_rev"+rev_id+".pdf";
		/** mirror **/
		final_template = final_template.replace("/visa/resources/images/letter_logo.png", MediaPath.UploadPath+"letter_logo.png");
		final_template = final_template.replace("/visa/resources/images/signature_1.jpeg",MediaPath.UploadPath+"signature_1.jpeg");
		
		/** live **/
		//final_template = final_template.replace("/visa/resources/images/letter_logo.png", "C:\\Program Files (x86)\\Apache Software Foundation\\tomcat_new\\webapps\\visa\\resources\\images\\letter_logo.png");
		//final_template = final_template.replace("/visa/resources/images/signature_1.jpeg", "C:\\Program Files (x86)\\Apache Software Foundation\\tomcat_new\\webapps\\visa\\resources\\images\\signature_1.jpeg");
	
		/** QA **/
		//final_template = final_template.replace("/visa/resources/images/letter_logo.png", "http://172.16.100.33:8080/visa/resources/images/letter_logo.png");
		//final_template = final_template.replace("/visa/resources/images/signature_1.jpeg", "http://172.16.100.33:8080/visa/resources/images/signature_1.jpeg");
		System.out.println("File Name :"+FILE_NAME);
		 try
			{
	            OutputStream file = new FileOutputStream(new File(FILE_NAME));
				Document document = new Document();
				PdfWriter writer = PdfWriter.getInstance(document, file);
				StringBuilder htmlString = new StringBuilder();
				
				/** mirror **/
					htmlString.append(new String("<html><head><link rel='stylesheet' type='text/css' href='"+MediaPath.CssPath+"letter_email.css'/></head><body> "));
				/** live **/
				//	htmlString.append(new String("<html><head><link rel='stylesheet' type='text/css' href='C:\\Program Files (x86)\\Apache Software Foundation\\tomcat_new\\webapps\\visa\\resources\\css\\letter_email.css'/></head><body> "));
				/** QA **/
					//htmlString.append(new String("<html><head><link rel='stylesheet' type='text/css' href='http://172.16.100.33:8080/visa/resources/css/letter_email.css'/></head><body> "));
					
				htmlString.append(new String(final_template));
				//htmlString.append(new String("<tr><td>JavaCodeGeeks</td><td><a href='examples.javacodegeeks.com'>JavaCodeGeeks</a> </td></tr>"));				
				htmlString.append(new String("</body></html>"));
				System.out.println(htmlString);
				document.open();
				InputStream is = new ByteArrayInputStream(htmlString.toString().getBytes());
				XMLWorkerHelper.getInstance().parseXHtml(writer, document, is);
				document.close();
				file.close();
			}
			catch (Exception e)
			{
				e.printStackTrace();
			} 
		 String attachName = "visa_letter_reevidence"+rev_id+".pdf";
		 File initialFile = new File(FILE_NAME);
		 String subject = "Visa Approval Notice - "+sur_name +" "+ first_name+"";
		  mailSender.send(new MimeMessagePreparator() {
			  
	            @Override
	            public void prepare(MimeMessage mimeMessage) throws Exception {
	                MimeMessageHelper messageHelper = new MimeMessageHelper(
	                        mimeMessage, true, "UTF-8");
	                messageHelper.setTo(applicant.getEmail());
	                messageHelper.setSubject(subject);
	                messageHelper.setText("", result.toString());
	                
	               messageHelper.addAttachment(attachName, initialFile);
	                 
	                String attachName = "visa_letter_reevidence"+rev_id+".pdf";
	            }
	 
	        });

	  return "ok";
	  
	
	  }

}
			
@RequestMapping(value="/set_renewal_sponsor", method=RequestMethod.GET)
public void renewal_list(Model model, HttpServletRequest request,RedirectAttributes attributes)
{
	Long user_id = (Long) request.getSession().getAttribute("USERID");
	List<RenewalInfo> renewal = reportsService.getRenewalInfos();
	//List<RenewalInfo> renewal = renewalservice.listofRenewals();
	
	for (RenewalInfo renewalInfo : renewal) {
		
		System.out.println(renewalInfo.getApplicant_id());
		ApplicantInfo app=visaapplicationservice.getapplicant(renewalInfo.getApplicant_id());
		
		renewalInfo.setSponsor_name(app.getSponsor_name());
		renewalInfo.setSponsor_other(app.getSponsor_other());
		renewalservice.updateVisaRenewal(renewalInfo);
		
	}
	
	
	
}

@RequestMapping(value="/CheckingRenewalInprogress", method=RequestMethod.POST) 
@ResponseBody 
public int CheckingRenewalInprogress(@RequestParam(value= "visaid",required=false) Long visaid){ 
	System.out.println("INSIDE NEW CONTROLLER");
	int ret=0;
	System.out.println("VISA ID IN RENEWAL INPROGRESS"+visaid);
	List<RenewalInfo> renew=renewalservice.getRenewalInProgress(visaid);
	 int size=renew.size();
	 if(size>0){
		 System.out.println("inside size > 0");
		 ret=1;
	 }
	return ret;
	
}
		  
	


//reevidece letter saving

@RequestMapping(value="/save_reletter",method=RequestMethod.GET)
public void reeletter(Model model,HttpServletRequest request,RedirectAttributes attributes)
{
	System.out.println("inside save controller");
visaapplicationservice.saveExistingReevidenceLetter();
/*List<PaymentInfo> paymentInfo=visaapplicationservice.setinvoice();
for (PaymentInfo paymentInfo2 : paymentInfo) {
	System.out.println("fee in reeevidence:"+paymentInfo2.getTotal_amount());
	System.out.println("is invoiced:"+paymentInfo2.getIs_invoiced());
	paymentInfo2.setIs_invoiced(1);
	visaapplicationservice.updatePaymentinfo(paymentInfo2);*/
	
//}


}

/*AJAX ADDMORE*/

@RequestMapping(value="/renewalAddmore1/{id}", method=RequestMethod.POST)
@ResponseBody
public List<DocumentsInfo> add_more(@RequestParam(value="files", required=false, defaultValue="") MultipartFile files[],
		@RequestParam(value="doc_type", required=false, defaultValue="") String[] doc_type,@PathVariable Long id,
		@RequestParam(value="page_path", required=false, defaultValue="") String page_path){

	System.out.println("INSIDE NEW AJAX CONTROLLER");
	System.out.println("Applicant Id is :"+id);
	System.out.println("Page Path:"+page_path);
	//visaapplicationservice.updateApplicant(applicant);
	List<DocumentsInfo> docs = new ArrayList<DocumentsInfo>();
	System.out.println("Files is "+files.length);
	//String webappRoot = servletContext.getRealPath("/resources/images/");
	String uploadpath=MediaPath.UploadPath;
	System.out.println("Upload Path :"+uploadpath);
	for (int i=0;i<files.length;i++){
		if(!files[i].getOriginalFilename().trim().equals("")){
			MultipartFile multipart = files[i];
			String filename = multipart.getOriginalFilename();
			System.out.println("FileName is "+filename);
			try {
				multipart.transferTo(new File(uploadpath + filename));
			} catch (IllegalStateException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Default value is :"+ doc_type[i]);
			System.out.println("File is :"+files[i].getOriginalFilename());
			DocumentsInfo doc = new DocumentsInfo();
			doc.setDoc_type(doc_type[i]);
			doc.setFile_name(files[i].getOriginalFilename());
			docs.add(doc);
		    doc.setRenewal_id(id);
			//doc.setRenewal_id(id);
		    docs.add(doc);
			
		}
			
	}
	if(docs != null){
		visaapplicationservice.saveDocuments(docs);
	}
	
	
	List<DocumentsInfo> doc = visaapplicationservice.getAllDocuments(id);
	

	
	//return null;
	ModelAndView modelview = new ModelAndView("redirect:"+page_path);
	modelview.addObject("documents", doc);
	System.out.println("document size:"+doc.size());
	
	for (DocumentsInfo d : doc) {
		System.out.println(d.getFile_name());
	}
	return doc;
	
}




		  
}