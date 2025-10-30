package com.nauru.vehicle.Dao;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.vehicle.model.InsuranceMeta;

@Repository
@Transactional
public class InsuranceDaoImpl implements InsuranceDao{
	
	@PersistenceContext
	private EntityManager entitymanager;
	
	/*@PersistenceContext
	private Session session;*/
	
	@Override
	public List<Object[]> getSortedClassfication(int[] ids) {
		// TODO Auto-generated method stub
		String SQL_QUERY ="SELECT DISTINCT (v.classification) as id, c.classification as classification, count(*) as count , c.fees, SUM(c.fees) as sum  FROM insurance_meta i INNER JOIN vehicle_details v ON i.vehicle_id = v.id JOIN vehicle_classification c ON v.classification = c.id  WHERE i.id IN("+ Arrays.toString(ids).replace("[","").replace("]","")+") GROUP BY v.classification";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<Object[]> getSortedOtherFees(int[] ids) {
		// TODO Auto-generated method stub
		String SQL_QUERY = " SELECT DISTINCT(f.other_fee_type),count(*) as count ,m.name,m.extra_fee, SUM(extra_fee) as sum FROM payment_info_fee_types p JOIN fee_type f ON f.id = p.fee_types_id JOIN miscellaneous_fee m ON m.id = f.other_fee_type WHERE p.payment_info_id IN(SELECT payment_id FROM insurance_meta WHERE id IN("+ Arrays.toString(ids).replace("[","").replace("]","") +")) GROUP BY f.other_fee_type"; 
		@SuppressWarnings("unchecked")
		List<Object[]> resultList = entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		System.out.println("after");
		return resultList;
	}

	@Override
	public void SaveInsuranceMeta(InsuranceMeta insuranceMeta) {
		//TODO Auto-generated method stub
		SessionFactory sessionFactory = entitymanager.unwrap(SessionFactory.class);
		Session session = sessionFactory.getCurrentSession();
		session.saveOrUpdate(insuranceMeta);
	}
		
	
	

}
