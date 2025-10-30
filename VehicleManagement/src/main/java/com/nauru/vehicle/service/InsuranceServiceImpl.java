package com.nauru.vehicle.service;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.vehicle.Dao.InsuranceDao;
import com.nauru.vehicle.model.InsuranceInfo;
import com.nauru.vehicle.model.InsuranceMeta;
import com.nauru.vehicle.repository.InsuranceMetaRepository;
import com.nauru.vehicle.repository.InsuranceRepository;



@Service("insuranceservice")
@Transactional
public class InsuranceServiceImpl implements InsuranceService {

	@Autowired
	private InsuranceRepository insuranceRepository;
	
	@Autowired
	private InsuranceMetaRepository insuranceMetaRepository;
	
	@Autowired
	private InsuranceDao insurancedao;
	
	@PersistenceContext
	private EntityManager entitymanager;
	
	@Override
	public void saveInsurace(InsuranceInfo insurance) {
		// TODO Auto-generated method stub
		insuranceRepository.save(insurance);
	}

	@Override
	public List<InsuranceInfo> listInsurance() {
		// TODO Auto-generated method stub
		
		return insuranceRepository.findAll();
	}

	@Override
	public InsuranceInfo getapplicant(Long id) {
		// TODO Auto-generated method stub
		
		return insuranceRepository.findOne(id);
	}
	
	@Override
	public InsuranceMeta getInsuranceMetabyId(Long id) {
		// TODO Auto-generated method stub
		System.out.println("Meta id::"+id);
		return insuranceMetaRepository.findOne(id);
	}

	@Override
	public void updateInsurance(InsuranceMeta insurancemeta) {
		// TODO Auto-generated method stub
		insuranceMetaRepository.save(insurancemeta);
	}

	@Override
	public List<InsuranceMeta> listAll() {
		// TODO Auto-generated method stub
		return insuranceMetaRepository.findAll();
	}

	@Override
	public List<InsuranceMeta> getStatus(int status) {
		// TODO Auto-generated method stub
		return insuranceMetaRepository.findBystatus(status);
	}

	@Override
	public List<InsuranceMeta> listAllInvoicedbyId(int id) {
		// TODO Auto-generated method stub
		return insuranceMetaRepository.findByInvoiceId(id);
	}

	@Override
	public List<Object[]> getSortedClassfication(int[] ids) {
		// TODO Auto-generated method stub
		return insurancedao.getSortedClassfication(ids);
	}

	@Override
	public List<Object[]> getSortedOtherFees(int[] ids) {
		// TODO Auto-generated method stub
		return insurancedao.getSortedOtherFees(ids);
	}

	@Override
	public void saveInsuranceMeta(InsuranceMeta insuranceMeta) {
		// TODO Auto-generated method stub
		 //insuranceMetaRepository.saveAndFlush(insuranceMeta);
		//insurancedao.saveInsurancemeta(insuranceMeta);
		 InsuranceMeta imeta = entitymanager.merge(insuranceMeta);
		 insuranceMetaRepository.save(imeta);
		//insurancedao.saveInsurancemeta(insuranceMeta);
		//insurancedao.SaveInsuranceMeta(insuranceMeta);
	}

	
	
	

	

	



}
