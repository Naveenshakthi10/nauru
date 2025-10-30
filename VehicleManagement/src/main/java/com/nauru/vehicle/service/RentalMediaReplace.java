package com.nauru.vehicle.service;

import java.io.FileInputStream;
import java.io.InputStream;

import org.apache.commons.io.IOUtils;
import org.w3c.dom.Element;
import org.xhtmlrenderer.extend.FSImage;
import org.xhtmlrenderer.extend.ReplacedElement;
import org.xhtmlrenderer.extend.ReplacedElementFactory;
import org.xhtmlrenderer.extend.UserAgentCallback;
import org.xhtmlrenderer.layout.LayoutContext;
import org.xhtmlrenderer.pdf.ITextFSImage;
import org.xhtmlrenderer.pdf.ITextImageElement;
import org.xhtmlrenderer.render.BlockBox;
import org.xhtmlrenderer.simple.extend.FormSubmissionListener;

import com.lowagie.text.Image;
import com.nauru.vehicle.configuration.MediaPath;

public class RentalMediaReplace implements ReplacedElementFactory {

	private final ReplacedElementFactory superFactory;

	public RentalMediaReplace(ReplacedElementFactory superFactory) {
		this.superFactory = superFactory;
	}

	@Override
	public ReplacedElement createReplacedElement(LayoutContext c, BlockBox box, UserAgentCallback uac, int cssWidth,
			int cssHeight) {
		InputStream input = null;
		Element element = box.getElement();
		if (element == null) {
			return null;
		}
		String nodeName = element.getNodeName();
		if (nodeName.equals("img")) {
			if (!element.hasAttribute("src")) {
				throw new RuntimeException(
						"An element with class `media` is missing a `data-src` attribute indicating the media file.");
			}
			try {
				if (element.getAttribute("class").equals("logo-img1")) {
					input = new FileInputStream(MediaPath.PDfPath + "preview_logo.png");

				} else {
					// System.out.println(("192.168.2.23:8080"+element.getAttribute("src")));
					String backgrounds = element.getAttribute("src").substring(5);
					input = new FileInputStream(MediaPath.SignaturePath + backgrounds);
				}
				final byte[] bytes = IOUtils.toByteArray(input);
				final Image image = Image.getInstance(bytes);
				final FSImage fsImage = new ITextFSImage(image);
				if (fsImage != null) {
//            cssWidth=1720*9;
//            cssHeight=2850*7;
					cssWidth = 900 * 3;
					cssHeight = 500 * 5;
					fsImage.scale(cssWidth, cssHeight);
					return new ITextImageElement(fsImage);
				}
			} catch (Exception e) {
				throw new RuntimeException("There was a problem trying to read a template embedded graphic.", e);
			} finally {
				IOUtils.closeQuietly(input);
			}
		}
		return this.superFactory.createReplacedElement(c, box, uac, cssWidth, cssHeight);

	}

	/*
	 * 
	 * MediaPath mediapath=new MediaPath(); Element element = blockBox.getElement();
	 * if (element == null) { return null; } String nodeName =
	 * element.getNodeName(); String className = element.getAttribute("class"); if
	 * (nodeName.equals("img")) { if (!element.hasAttribute("src")) { throw new
	 * RuntimeException("An element with class `media` is missing a `data-src` attribute indicating the media file."
	 * ); } InputStream input = null; try {
	 * System.out.println(element.getAttribute("class"));
	 * if(element.getAttribute("class").equals("logo-img")) { input = new
	 * FileInputStream(MediaPath.PDfPath+"preview_logo.png");
	 * 
	 * }else {
	 * //System.out.println(("192.168.2.23:8080"+element.getAttribute("src")));
	 * String sign=element.getAttribute("src"); String sign1=sign.substring(6);
	 * input = new FileInputStream(MediaPath.SignaturePath+sign1); //input = new
	 * URL("192.168.2.23:8080"+element.getAttribute("src")).openStream(); }
	 * 
	 * final byte[] bytes = IOUtils.toByteArray(input); final Image image =
	 * Image.getInstance(bytes); final FSImage fsImage = new ITextFSImage(image); if
	 * (fsImage != null) {
	 * 
	 * System.out.println("nul value---"+fsImage.getHeight());
	 * System.out.println(fsImage.getWidth()); // cssWidth=1720*9; //
	 * cssHeight=2850*7; cssWidth = 900*3; cssHeight = 500*5;
	 * 
	 * fsImage.scale(cssWidth, cssHeight);
	 * 
	 * return new ITextImageElement(fsImage); } } catch (Exception e) { // throw new
	 * RuntimeException("There was a problem trying to read a template embedded graphic."
	 * , e); } finally { IOUtils.closeQuietly(input); } } return
	 * this.superFactory.createReplacedElement(layoutContext, blockBox,
	 * userAgentCallback, cssWidth, cssHeight); }
	 */
	@Override
	public void reset() {
		this.superFactory.reset();
	}

	@Override
	public void remove(Element e) {
		this.superFactory.remove(e);
	}

	@Override
	public void setFormSubmissionListener(FormSubmissionListener listener) {
		this.superFactory.setFormSubmissionListener(listener);
	}

}
