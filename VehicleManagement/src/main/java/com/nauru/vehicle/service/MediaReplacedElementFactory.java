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

public class MediaReplacedElementFactory implements ReplacedElementFactory {
	
	/*@Autowired
	MediaPath mediapath;*/
	
	private final ReplacedElementFactory superFactory;

    public MediaReplacedElementFactory(ReplacedElementFactory superFactory) {
        this.superFactory = superFactory;
    }

    @Override
    public ReplacedElement createReplacedElement(LayoutContext layoutContext, BlockBox blockBox, UserAgentCallback userAgentCallback, int cssWidth, int cssHeight) {
    	MediaPath mediapath=new MediaPath();
    	Element element = blockBox.getElement();
        if (element == null) {
            return null;
        }
        String nodeName = element.getNodeName();
        String className = element.getAttribute("class");
        if (nodeName.equals("img")) {
            if (!element.hasAttribute("src")) {
                throw new RuntimeException("An element with class `media` is missing a `data-src` attribute indicating the media file.");
            }
            InputStream input = null;
            try {
            	System.out.println(element.getAttribute("class"));
            	//System.out.println(mediapath.getPDfPath()+"preview_logo.png");
            	if(element.getAttribute("class").equals("logo-img")) {
            		//System.out.println(MediaPath.PDfPath+"preview_logo.png");
            		input = new FileInputStream(MediaPath.PDfPath+"preview_logo.png");
            		
            	}else {
            		//System.out.println(("192.168.2.23:8080"+element.getAttribute("src")));
                   String sign=element.getAttribute("src");
                   String sign1=sign.substring(6);
            		input = new FileInputStream(MediaPath.SignaturePath+sign1);
            		//input = new URL("192.168.2.23:8080"+element.getAttribute("src")).openStream();
            	}
            	
                final byte[] bytes = IOUtils.toByteArray(input);
                final Image image = Image.getInstance(bytes);
                final FSImage fsImage = new ITextFSImage(image);
                if (fsImage != null) {
                		cssWidth = 900*3;
                		cssHeight = 500*3;
                		if(element.getAttribute("class").equals("logo-img")) {
                			System.out.println("Logo Image:::"+fsImage.getHeight());
                			cssWidth = 900*3;
                    		cssHeight = 900*3;
                		}
                    if ((cssWidth != -1) || (cssHeight != -1)) {
                        fsImage.scale(cssWidth, cssHeight);
                    }
                    return new ITextImageElement(fsImage);
                }
            } catch (Exception e) {
//                throw new RuntimeException("There was a problem trying to read a template embedded graphic.", e);
            } finally {
                IOUtils.closeQuietly(input);
            }
        }
        return this.superFactory.createReplacedElement(layoutContext, blockBox, userAgentCallback, cssWidth, cssHeight);
    }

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

