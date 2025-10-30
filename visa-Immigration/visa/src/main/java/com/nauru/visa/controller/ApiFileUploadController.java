package com.nauru.visa.controller;

import java.io.File;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.nauru.visa.models.FileInfo;
import com.nauru.visa.utils.MediaPath;

@Controller
@RequestMapping(value="/upload")
public class ApiFileUploadController {
	@Autowired
	ServletContext context;

	 @RequestMapping(value = "/document", headers=("content-type=multipart/*"), method = RequestMethod.POST)
	 public ResponseEntity<FileInfo> upload(@RequestParam("file") MultipartFile inputFile) {
	  FileInfo fileInfo = new FileInfo();
	  HttpHeaders headers = new HttpHeaders();
	  if (!inputFile.isEmpty()) {
	   try {
	    String originalFilename = inputFile.getOriginalFilename();
	    String modifiedFileName = "doc_"+originalFilename;
	   // File destinationFile = new File(context.getRealPath("/resources/images")+  File.separator + modifiedFileName);
	    File destinationFile = new File(MediaPath.UploadPath+  File.separator + modifiedFileName);

	    inputFile.transferTo(destinationFile);
	    fileInfo.setFileName(modifiedFileName);
	    fileInfo.setFileSize(inputFile.getSize());
	    headers.add("File Uploaded Successfully - ", originalFilename);
	    return new ResponseEntity<FileInfo>(fileInfo, headers, HttpStatus.OK);
	   } catch (Exception e) {    
	    return new ResponseEntity<FileInfo>(HttpStatus.BAD_REQUEST);
	   }
	  }else{
	   return new ResponseEntity<FileInfo>(HttpStatus.BAD_REQUEST);
	  }
	 }

	 
}
