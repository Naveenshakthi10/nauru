package com.nauru.vehicle.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.xhtmlrenderer.pdf.ITextRenderer;

import com.nauru.vehicle.configuration.MediaPath;

@Component
public class GeneratePdfReport {
	
	@Autowired
	private TemplateEngine templateEngine;
	
	
	
	public String GeneratePdf(String templateName, Map map) throws Exception{
		Context ctx = new Context();
		final HttpServletResponse response=null;
		ResponseEntity<byte[]> responses =null;
		if (map != null) {
		     Iterator itMap = map.entrySet().iterator();
		       while (itMap.hasNext()) {
		    	   System.out.println("Map-->>"+map.toString());
			  Map.Entry pair = (Map.Entry) itMap.next();
		          ctx.setVariable(pair.getKey().toString(), pair.getValue());
		         
			}
		}
		
		System.out.println(":::------Close Map----------------------------:::");
		System.out.println(":::processedHtml:::"+templateName+":::"+ctx);
		
		System.out.println(":::-----------------------------------:::");
		
		String processedHtml = templateEngine.process(templateName, ctx);
		 
		  System.out.println("<<<<:processedHtml>>>>>>>>:::"+processedHtml);
		  System.out.println(":::-----<<<<<<<<<<------------------------------.>>>>>>>>>>>>>>>>>:");
		FileOutputStream os = null;
		  //String fileName = UUID.randomUUID().toString();
		  String fileName = (String) map.get("templateName")+"_"+map.get("id")+".pdf";
		  System.out.println(fileName);
	        try {
	        	 final ByteArrayOutputStream baos = new ByteArrayOutputStream();
	        	File outputFile = new File(MediaPath.PDfPath+fileName);
	            os = new FileOutputStream(outputFile);
//	            org.xhtmlrenderer.pdf.ITextRenderer renderer = new ITextRenderer();
	           ITextRenderer renderer = new ITextRenderer();
	            renderer.getSharedContext().setReplacedElementFactory(new MediaReplacedElementFactory(renderer.getSharedContext().getReplacedElementFactory()));
	            renderer.setDocumentFromString(processedHtml);
	            
	            //SharedContext sharedContext = renderer.getSharedContext();
	            //sharedContext.setReplacedElementFactory(new B64ImgReplacedElementFactory());
	            //sharedContext.getTextRenderer().setSmoothingThreshold(0);
	            renderer.layout();
	            renderer.createPDF(os, false);
	            renderer.finishPDF();
//	            ((ServletResponse) responses).setContentType("Content-Type: text/html");
//	            ((HttpServletResponse) responses).addHeader(
//	  	          "Content-Disposition",
//	  	          "attachment; filename=employee_details.pdf");
//	  	      ((ServletResponse) responses).setContentLength(baos.size());
//	  	      baos.writeTo(os);
	            System.out.println("PDF created successfully");
	        }
	        finally {
	            if (os != null) {
	                try {
	                    os.close();
	                } catch (IOException e) { /*ignore*/ }
	            }
	        }
		return fileName;
		
	}
	
	public String GenerateRentalCertificate(String templateName,Map map) {
		
		Context ctx = new Context();
		if (map != null) {
		     Iterator itMap = map.entrySet().iterator();
		       while (itMap.hasNext()) {
			  Map.Entry pair = (Map.Entry) itMap.next();
		          ctx.setVariable(pair.getKey().toString(), pair.getValue());
		         
			}
		}
		
		String certificateHtml = templateEngine.process(templateName, ctx);
		
		
		return certificateHtml;
	}
	
	public String GenerateRentalPdf(String templateName, Map map) throws Exception{
		Context ctx = new Context();
		if (map != null) {
		     Iterator itMap = map.entrySet().iterator();
		       while (itMap.hasNext()) {
			  Map.Entry pair = (Map.Entry) itMap.next();
		          ctx.setVariable(pair.getKey().toString(), pair.getValue());
		         
		         
			}
		}
		
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
		formatter = new SimpleDateFormat("yyyy-MM-dd");
		String strDate = formatter.format(date);
		String processedHtml = templateEngine.process(templateName, ctx);
		  FileOutputStream os = null;
		  //String fileName = UUID.randomUUID().toString();
		  
		  String fileName = (String) map.get("filename")+"_"+strDate+"_"+map.get("id")+".pdf";
		  System.out.println(fileName);
	        try {
	        	File outputFile = new File(MediaPath.PDfPath+fileName);
	            os = new FileOutputStream(outputFile);
	            org.xhtmlrenderer.pdf.ITextRenderer renderer = new ITextRenderer();
	            renderer.getSharedContext().setReplacedElementFactory(new RentalMediaReplace(renderer.getSharedContext().getReplacedElementFactory()));
	            renderer.setDocumentFromString(processedHtml);

	            renderer.layout();
	            renderer.createPDF(os, false);
	            renderer.finishPDF();
	            System.out.println("PDF created successfully");
	        }
	        finally {
	            if (os != null) {
	                try {
	                    os.close();
	                } catch (IOException e) { /*ignore*/ }
	            }
	        }
		return fileName;
		
	}


}
