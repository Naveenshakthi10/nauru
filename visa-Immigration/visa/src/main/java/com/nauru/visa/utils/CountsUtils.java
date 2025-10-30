package com.nauru.visa.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.visa.service.VisaApplicationService;

@Component
public class CountsUtils {
	
	@Autowired
	public VisaApplicationService visaapplicationservice;
	
	@Transactional
    public synchronized Long getCountOfIssuedVisa(String visaType, String classification) {
        // Ensure that the count operation and update operation are atomic
        Long count = visaapplicationservice.getCountofIssuedVisa(visaType, classification);
        return count;
    }
    
}
