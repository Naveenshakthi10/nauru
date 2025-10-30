package com.nauru.visa.dao;

import java.util.Date;
import java.util.List;

import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.VisaInfo;

public interface VisaCancelDao 
{
	public void saveVisaCancel(CancelInfo cancel);
	public CancelInfo getVisaDetails(Long visaId);
	public List<CancelInfo> list();
	public CancelInfo cancel(Long id);
	public void updateVisaCancel(CancelInfo cancelInfo);
//	---------jeen-------------
	public void updateDateReason(CancelInfo cancel);
//	---------------------------
	public List<CancelInfo> getCancelInfo_byStatus(String status);
	public List<DocumentsInfo> getAllDocumentsCancel(Long id);
	public Long saveVisabyId(CancelInfo cancel);
	public List<CancelInfo> getofficer_name(String officer);
	public List<CancelInfo> getofficer_name_and_status(String status,String officer);
	public List<CancelInfo> listbydate(Integer offset, Integer maxResults, Date d1,Date d2);
	public void updatevisainfo(VisaInfo visainfo);
	
	public List<CancelInfo> listSearchResults(String filterBy, String searchValue);
	
	
}
