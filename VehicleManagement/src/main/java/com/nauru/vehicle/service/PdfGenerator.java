package com.nauru.vehicle.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.xhtmlrenderer.pdf.ITextRenderer;

import com.nauru.vehicle.configuration.MediaPath;

@Component
public class PdfGenerator {

	@Autowired
	private TemplateEngine templateEngine;

	public String GeneratePdf(String templateName, Map map) throws Exception {
		Context ctx = new Context();
		if (map != null) {
			Iterator itMap = map.entrySet().iterator();
			while (itMap.hasNext()) {
				Map.Entry pair = (Map.Entry) itMap.next();
				ctx.setVariable(pair.getKey().toString(), pair.getValue());
			}
		}

		String processedHtml = templateEngine.process(templateName, ctx);
		FileOutputStream os = null;
		// String fileName = UUID.randomUUID().toString();
		String fileName = (String) map.get("templateName") + "_" + map.get("id") + ".pdf";
		System.out.println(fileName);
		try {
			File outputFile = new File(MediaPath.PDfPath + fileName);
			os = new FileOutputStream(outputFile);
//	            org.xhtmlrenderer.pdf.ITextRenderer renderer = new ITextRenderer();
			ITextRenderer renderer = new ITextRenderer();
			renderer.getSharedContext().setReplacedElementFactory(
					new MediaReplacedElementFactory(renderer.getSharedContext().getReplacedElementFactory()));
			renderer.setDocumentFromString(processedHtml);

			// SharedContext sharedContext = renderer.getSharedContext();
			// sharedContext.setReplacedElementFactory(new B64ImgReplacedElementFactory());
			// sharedContext.getTextRenderer().setSmoothingThreshold(0);
			renderer.layout();
			renderer.createPDF(os, false);
			renderer.finishPDF();
			System.out.println("PDF created successfully");
		} finally {
			if (os != null) {
				try {
					os.close();
				} catch (IOException e) {
					/* ignore */ }
			}
		}
		return fileName;
	}

	public String GenerateRentalCertificate(String templateName, Map map) {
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

	public String GenerateRentalPdf(String templateName, Map map) throws Exception {
		Context ctx = new Context();
		if (map != null) {
			Iterator itMap = map.entrySet().iterator();
			while (itMap.hasNext()) {
				Map.Entry pair = (Map.Entry) itMap.next();
				ctx.setVariable(pair.getKey().toString(), pair.getValue());
			}
		}
		String processedHtml = templateEngine.process(templateName, ctx);
		// System.out.println(processedHtml);
		FileOutputStream os = null;
		// String fileName = UUID.randomUUID().toString();
		String fileName = (String) map.get("filename") + "_" + map.get("id") + ".pdf";
		System.out.println(fileName);
		try {

			File outputFile = new File(MediaPath.PDfPath + fileName);
			os = new FileOutputStream(outputFile);
			ITextRenderer renderer = new ITextRenderer();
			renderer.getSharedContext().setReplacedElementFactory(
					new RentalMediaReplace(renderer.getSharedContext().getReplacedElementFactory()));
			renderer.setDocumentFromString(processedHtml);
			renderer.layout();
			renderer.createPDF(os, false);
			renderer.finishPDF();
			System.out.println("PDF created successfully");
		} finally {
			if (os != null) {
				try {
					os.close();
				} catch (IOException e) {
					/* ignore */ }
			}
		}
		return fileName;
	}

}
