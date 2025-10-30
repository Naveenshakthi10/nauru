package com.nauru.vehicle.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.Dao.RegistrationDao;
import com.nauru.vehicle.model.RegistrationInfo;
import com.nauru.vehicle.model.RegistrationMeta;
import com.nauru.vehicle.repository.RegistrationMetaRepository;
import com.nauru.vehicle.repository.RegistrationRepository;

@Service("registrationservice")
public class ResgistrationserviceImpl implements RegistrationService {

	@Autowired
	private RegistrationRepository registrationRepository;
	
	@Autowired
	private RegistrationMetaRepository registrationMetaRepository;
	
	@Autowired
	private RegistrationDao registrationdao;
	
	@Override
	public void SaveRegistration(RegistrationInfo register) {
		// TODO Auto-generated method stub
		registrationRepository.save(register);

	}

	@Override
	public List<RegistrationInfo> listApplications() {
		// TODO Auto-generated method stub
		return registrationRepository.findAll();
	}

	@Override
	public List<RegistrationMeta> listAll() {
		// TODO Auto-generated method stub
		return registrationMetaRepository.findAll();
	}

	@Override
	public RegistrationMeta getRegistrationMetabyId(Long id) {
		// TODO Auto-generated method stub
		return registrationMetaRepository.findOne(id);
	}

	@Override
	public RegistrationInfo getRegistrationInfobyId(Long id) {
		// TODO Auto-generated method stub
		return registrationRepository.findOne(id);
		
	}

	@Override
	public void SaveRegistrationMeta(RegistrationMeta rMeta) {
		// TODO Auto-generated method stub
		registrationMetaRepository.save(rMeta);
	}

	@Override
	public List<RegistrationMeta> listAllInvoicedbyId(int id) {
		// TODO Auto-generated method stub
		return registrationMetaRepository.findByInvoiceId(id);
	}

	@Override
	public List<Object[]> getSortedClassfication(int[] ids) {
		// TODO Auto-generated method stub
		return registrationdao.getSortedClassfication(ids);
	}
	

	@Override
	public List<Object[]> getSortedOtherFees(int[] ids) {
		// TODO Auto-generated method stub
		return registrationdao.getSortedOtherFees(ids);
	}
}
