package com.nauru.visa.controller;
import java.io.File;

import java.util.HashMap;
    




import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.nauru.visa.utils.MediaPath;
    
@Controller
public class FileController {
	
	@Autowired
	ServletContext servletContext;
	
	
    
    @RequestMapping(value = "/echofile", method = RequestMethod.POST, produces = {"application/json"})
    public @ResponseBody HashMap<String, Object> echoFile(MultipartHttpServletRequest request,
            HttpServletResponse response) throws Exception {
    	String filename;
         System.out.println("inside filecontroller");   
        MultipartFile multipartFile = request.getFile("file");
        System.out.println("File processed");
        
        if(multipartFile!=null)
        {
        filename = multipartFile.getOriginalFilename();
        System.out.println("File Name :"+filename);
        
       
     //   String webappRoot = servletContext.getRealPath("/resources/images/");
       String uploadpath=MediaPath.UploadPath; 
        System.out.println("Web App Root is "+uploadpath);
        multipartFile.transferTo(new File(uploadpath + filename));
//        Long size = multipartFile.getSize();
//        String contentType = multipartFile.getContentType();
//        InputStream stream = multipartFile.getInputStream();
        String name=multipartFile.getOriginalFilename();
        System.out.println("Name is :"+name);
       // byte[] bytes = IOUtils.toByteArray(stream);
      
        HashMap<String, Object> map = new HashMap<String, Object>();
        //map.put("fileoriginalsize", size);
       // map.put("contenttype", contentType);
        map.put("filename", name);
        //map.put("base64", new String(Base64Utils.encode(bytes)));
//        System.out.println("keys"+map.keySet());
//        System.out.println("values"+map.entrySet());
//        String s = map.get("filename").toString();
//        System.out.println("filename"+s);
       
        return map;

        }
        System.out.println("INSIDE RETURN NULL");
       return null;

    }
    
    
    @RequestMapping(value = "renewal/echofile", method = RequestMethod.POST, produces = {"application/json"})
    public @ResponseBody HashMap<String, Object> RenewalechoFile(MultipartHttpServletRequest request,
            HttpServletResponse response) throws Exception {
         System.out.println("inside renewal fileupload filecontroller");   
        MultipartFile multipartFile = request.getFile("file");
        System.out.println("File processed");
        String filename = multipartFile.getOriginalFilename();
        System.out.println("File Name :"+filename);
     //   String webappRoot = servletContext.getRealPath("/resources/images/");
       String uploadpath=MediaPath.UploadPath; 
        System.out.println("Web App Root is "+uploadpath);
        multipartFile.transferTo(new File(uploadpath + filename));
//        Long size = multipartFile.getSize();
//        String contentType = multipartFile.getContentType();
//        InputStream stream = multipartFile.getInputStream();
        String name=multipartFile.getOriginalFilename();
        System.out.println("Name is :"+name);
       // byte[] bytes = IOUtils.toByteArray(stream);
    
        HashMap<String, Object> map = new HashMap<String, Object>();
        //map.put("fileoriginalsize", size);
       // map.put("contenttype", contentType);
        map.put("filename", name);
        //map.put("base64", new String(Base64Utils.encode(bytes)));
//        System.out.println("keys"+map.keySet());
//        System.out.println("values"+map.entrySet());
//        String s = map.get("filename").toString();
//        System.out.println("filename"+s);
       
        
        return map;
    }
}
