package com.nauru.visa.serviceImpl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.visa.dao.VisaCancelDao;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.service.VisaCancelService;

@Service("visacancelservice")
@Transactional
public class VisaCancelServiceImpl implements VisaCancelService {

	@Autowired
	private VisaCancelDao visacanceldao;
	
	@Override
	public void saveVisaCancel(CancelInfo cancel) {
		// TODO Auto-generated method stub
		visacanceldao.saveVisaCancel(cancel);
		
	}

	@Override
	public List<CancelInfo> list() {
		// TODO Auto-generated method stub
		return visacanceldao.list();
	}

	@Override
	public CancelInfo cancel(Long id) {
		// TODO Auto-generated method stub
		return visacanceldao.cancel(id);
	}
	
	@Override
	public void updateVisaDateReason(CancelInfo cancel) {
		// TODO Auto-generated method stub
		visacanceldao.updateDateReason(cancel);
	}

	@Override
	public void updateVisaCancel(CancelInfo cancelInfo) {
		// TODO Auto-generated method stub
		visacanceldao.updateVisaCancel(cancelInfo);
	}

	public VisaCancelDao getVisacanceldao() {
		return visacanceldao;
	}

	public void setVisacanceldao(VisaCancelDao visacanceldao) {
		this.visacanceldao = visacanceldao;
	}

	@Override
	public List<CancelInfo> getCancelInfo_byStatus(String status) {
		// TODO Auto-generated method stub
		
		return visacanceldao.getCancelInfo_byStatus(status);
	}

	@Override
	public List<DocumentsInfo> getAllDocumentsCancel(Long id) {
		// TODO Auto-generated method stub
		return visacanceldao.getAllDocumentsCancel(id);
	}

	@Override
	public Long saveVisabyId(CancelInfo cancel) {
		// TODO Auto-generated method stub
		
		System.out.println("visa cancel service impl");
		return visacanceldao.saveVisabyId(cancel);
	}

	@Override
	public List<CancelInfo> getofficer_name(String officer) {
		// TODO Auto-generated method stub
		return visacanceldao.getofficer_name(officer);
	}

	/*@Override
	public void updatevisacancel(Long id) {
		// TODO Auto-generated method stub
		visacanceldao.updateVisaCancel(id);
	}*/
	@Override
	public List<CancelInfo> listbydate(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		return visacanceldao.listbydate(offset, maxResults, d1, d2);
	}

	@Override
	public void updatevisainfo(VisaInfo visainfo) {
		// TODO Auto-generated method stub
		 visacanceldao.updatevisainfo(visainfo);
	}

	@Override
	public List<CancelInfo> listSearchResults(String filterBy,
			String searchValue) {
		// TODO Auto-generated method stub
		return visacanceldao.listSearchResults(filterBy, searchValue);
	}

	@Override
	public List<CancelInfo> getofficer_name_and_status(String status, String officer) {
		// TODO Auto-generated method stub
		return visacanceldao.getofficer_name_and_status(status, officer);
	}


	@Override
	public CancelInfo getVisaInfo(Long visaId) {
		// TODO Auto-generated method stub
		return visacanceldao.getVisaDetails(visaId);
	}

	

	
}
