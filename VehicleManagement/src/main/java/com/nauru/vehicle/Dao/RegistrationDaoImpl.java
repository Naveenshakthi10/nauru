package com.nauru.vehicle.Dao;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.nauru.vehicle.model.FeeTypes;

@Repository
@Transactional
public class RegistrationDaoImpl implements RegistrationDao {
	
	@PersistenceContext
	private EntityManager entitymanager;

	@Override
	public List<Object[]> getSortedClassfication(int[] ids) {
		// TODO Auto-generated method stub
		String SQL_QUERY ="SELECT DISTINCT (v.reg_classification) as id, c.classification as classification, count(*) as count , c.fees, SUM(c.fees) as sum  FROM registration_meta r INNER JOIN vehicle_details v ON r.vehicle_id = v.id JOIN vehicle_classification c ON v.reg_classification = c.id  WHERE r.id IN("+ Arrays.toString(ids).replace("[","").replace("]","")+") GROUP BY v.reg_classification";
		@SuppressWarnings("unchecked")
		List<Object[]> resultList =  entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<Object[]> getSortedOtherFees(int[] ids) {
		// TODO Auto-generated method stub
		/*String SQL_QUERY = "SELECT DISTINCT(f.other_fee_type),count(*) ,m.name,m.extra_fee, f.other_fee FROM " +
				"payment_info_fee_types p JOIN fee_type f ON f.id = p.fee_types_id JOIN miscellaneous_fee m ON m.id = f.other_fee_type"
				+ " WHERE p.payment_info_id IN(SELECT payment_id FROM registration_meta WHERE id IN("+ids+")) GROUP BY f.other_fee_type";*/
		String SQL_QUERY = " SELECT DISTINCT(f.other_fee_type),count(*) as count ,m.name,m.extra_fee, SUM(extra_fee) as sum FROM payment_info_fee_types p JOIN fee_type f ON f.id = p.fee_types_id JOIN miscellaneous_fee m ON m.id = f.other_fee_type WHERE p.payment_info_id IN(SELECT payment_id FROM registration_meta WHERE id IN("+ Arrays.toString(ids).replace("[","").replace("]","") +")) GROUP BY f.other_fee_type"; 
		@SuppressWarnings("unchecked")
		List<Object[]> resultList = entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		return resultList;
	}

	@Override
	public List<FeeTypes> getFeeTypesbyPaymentId(int id) {
		// TODO Auto-generated method stub
		List<FeeTypes> feetypes = new ArrayList<FeeTypes>();
		String SQL_QUERY = "select m.id,f.other_fee,m.name from fee_type f Join miscellaneous_fee m ON f.other_fee_type=m.id WHERE f.id IN(SELECT fee_types_id from payment_info_fee_types where payment_info_id="+id+")";
		@SuppressWarnings("unchecked")
		List<Object[]> results = entitymanager.createNativeQuery(SQL_QUERY).getResultList();
		if(results.size() > 0) {
			for(Object[] object : results) {
				FeeTypes feetype = new FeeTypes();
				feetype.setId(((BigInteger) object[0]).longValue());
				feetype.setOtherFee((double) object[1]);
				feetype.setOtherFeeType((String) object[2]); 
				feetypes.add(feetype);
			}
		}
		return feetypes;

}

	@Override
	public void updateInvoiceNumber() {
		String SQL_QUERY="update Settings set invoiceNumber=0,policy_number=0";		
		entitymanager.createQuery(SQL_QUERY).executeUpdate();	
	
		//return null;
	}
}
