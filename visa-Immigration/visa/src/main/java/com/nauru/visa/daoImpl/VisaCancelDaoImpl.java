package com.nauru.visa.daoImpl;

import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.nauru.visa.dao.VisaCancelDao;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.VisaInfo;
@Repository("visacanceldao")
public class VisaCancelDaoImpl implements VisaCancelDao
{
	@Resource(name="sessionFactory")
	protected SessionFactory sessionFactory;

	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	@Override
	public void saveVisaCancel(CancelInfo cancel) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().save(cancel);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<CancelInfo> list() {
		  // TODO Auto-generated method stub
		  //return (List<CancelInfo>) sessionFactory.getCurrentSession().createCriteria(CancelInfo.class).list();
		  Session session=sessionFactory.openSession();
		 /* String sql2="SELECT DISTINCT cancel.id, cancel.status,visa.visa_number, pass.passport_num,pass.first_name,pass.nationality, visa.issued_date, visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_cancel cancel WHERE  app.visa_id = visa.id AND app.id=cancel.applicant_id AND app.passport_id = pass.id ";AND app.id=cancel.applicant_id
		  */
		  
		  String sql2="SELECT DISTINCT cancel.id as cid,cancel.visa_id,cancel.passport_id ,app.id as aid,cancel.officer_name, cancel.status,visa.visa_number, pass.passport_num,pass.first_name,pass.sur_name,pass.nationality, visa.issued_date, visa.expiry_date, cancel.cancelled_date,cancel.create_date,visa.renewal FROM  applicant_info app, passport_info pass, visa_info visa, visa_cancel cancel WHERE  cancel.visa_id = visa.id AND app.id=cancel.applicant_id AND cancel.status IS NOT NULL  AND cancel.passport_id = pass.id group by cancel.id";
		  
		  
		  SQLQuery query=session.createSQLQuery(sql2);
		  System.out.println(query);
		  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		  return query.list();
	}
	@Override
	public CancelInfo cancel(Long id) {
		// TODO Auto-generated method stub
		CancelInfo cancelInfo=(CancelInfo)sessionFactory.getCurrentSession().get(CancelInfo.class,id);
		return cancelInfo;
	}

	@Override
	public void updateVisaCancel(CancelInfo cancelInfo) {
		// TODO Auto-generated method stub
		System.out.println("cancel id in DAO"+cancelInfo.getId());
		sessionFactory.getCurrentSession().update(cancelInfo);
		
	}
	
	@Override
	public void updateDateReason(CancelInfo cancel) {
		System.out.println("--------------updateDateReason---------------");
		
		System.out.println("---"+cancel.getId());
		System.out.println("---"+cancel.getRemarks());
		System.out.println("---"+cancel.getReason());
		// TODO Auto-generated method stub
//		sessionFactory.getCurrentSession().update(cancel);
		
		Session session = sessionFactory.openSession();
//		Transaction tx = null;
		String hql = "UPDATE CancelInfo set cancel_requestdate = :cancelDate, remark_details = :remarksDetails, remarks = :remarks, reason = :reason "  + 
	             "WHERE id = :id";
	Query query = session.createQuery(hql);
	query.setParameter("reason", cancel.getReason());
	query.setParameter("remarks", cancel.getRemarks());
	query.setParameter("remarksDetails", cancel.getRemark_details());
	query.setParameter("cancelDate", cancel.getCancel_requestdate());
	query.setParameter("id", cancel.getId());
	
//	query.setParameter("cancelDate", cancel.getcrea);
	int result = query.executeUpdate();
	System.out.println("Rows affected: " + result);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<CancelInfo> getCancelInfo_byStatus(@RequestParam(value="status1")String status) {
		// TODO Auto-generated method stub
		
		String status1= status;
		Session session=sessionFactory.openSession();
		
		  String sql3="SELECT DISTINCT  cancel.id as cid,cancel.officer_name,cancel.status,visa.visa_number, pass.passport_num,pass.first_name,pass.nationality,visa.issued_date,visa.expiry_date,cancel.cancelled_date,app.id FROM  applicant_info app, passport_info pass, visa_info visa, visa_cancel cancel WHERE  app.visa_id = visa.id AND app.id=cancel.applicant_id AND app.passport_id = pass.id AND cancel.status= :status1";
		  SQLQuery query=session.createSQLQuery(sql3);
		  query.setParameter("status1",status1);
		  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		  System.out.println("result"+query.list());
		  return query.list();
		
	
		
	}

	@Override
	public List<DocumentsInfo> getAllDocumentsCancel(Long id) {
		// TODO Auto-generated method stub
		Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(DocumentsInfo.class);
		cr.add(Restrictions.eq("cancel_id", id));
		@SuppressWarnings("unchecked")
		List<DocumentsInfo> docs = cr.list();
		return docs;
	}

	@Override
	public Long saveVisabyId(CancelInfo cancel) {
		// TODO Auto-generated method stub
		
		sessionFactory.getCurrentSession().save(cancel);
		return cancel.getId();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<CancelInfo> getofficer_name(@RequestParam(value="officer") String officer) {
		// TODO Auto-generated method stub
		
		String officer_name=officer;
		System.out.println("OFFIVER NAME IN CANCEL dao:"+officer_name);
		Session session=sessionFactory.openSession();
		 String sql4="SELECT DISTINCT  cancel.id as cid,cancel.status,cancel.officer_name,visa.visa_number, pass.passport_num,pass.first_name,pass.nationality,visa.issued_date,visa.expiry_date,cancel.cancelled_date,app.id FROM  applicant_info app, passport_info pass, visa_info visa, visa_cancel cancel WHERE  app.visa_id = visa.id AND app.id=cancel.applicant_id AND app.passport_id = pass.id AND cancel.officer_name= :officer_name";
		 SQLQuery query=session.createSQLQuery(sql4);
		 query.setParameter("officer_name",officer_name);
		 query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		 System.out.println("result"+query.list());
		 return query.list();
	}


	@Override
	public List<CancelInfo> listbydate(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		
		Date da1 =d1;
		Date da2 =d2;
		System.out.println("DAte in renewal:"+da1);
		System.out.println("DAte in renewal:"+da2);
		 Session session=sessionFactory.openSession();															//sum(payment.total_amount)as visa_fee,sum(payment.processing_fee)as process_fee,sum(payment.total_amount + payment.processing_fee) as total,
		 String sql2="SELECT DISTINCT  cancel.id as cancel_id, cancel.status,visa.visa_number,pass.nationality,cancel.cancelled_date,cancel.cancel_requestdate, pass.passport_num,pass.first_name,pass.sur_name,pass.middle_name,cancel.officer_name,app.id FROM  applicant_info app, passport_info pass, visa_info visa, visa_cancel cancel WHERE    app.id=cancel.applicant_id AND cancel.status IS NOT NULL AND cancel.status IN('cancelled') AND cancel.passport_id = pass.id AND cancel.visa_id=visa.id AND cancel.cancel_requestdate BETWEEN :d1 AND :d2 ";   
		 SQLQuery query=session.createSQLQuery(sql2);
		 	  System.out.println("cancel list"+query.toString());
		 	 query.setParameter("d1",da1);
		 	 query.setParameter("d2",da2);
		 	 /* query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP).setFirstResult(offset!=null?offset:0)
				.setMaxResults(maxResults!=null?maxResults:10);*/
		 	query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		 	  return query.list();
	}

	@Override
	public void updatevisainfo(VisaInfo visainfo) {
		// TODO Auto-generated method stub
		
		sessionFactory.getCurrentSession().update(visainfo);
	}

	@Override
	public List<CancelInfo> listSearchResults(String filterBy,
			String searchValue) {
		// TODO Auto-generated method stub
		Session session=sessionFactory.openSession();
		String sql2="";
		  if(filterBy.equals("visa_number")){
			  sql2="SELECT DISTINCT cancel.id as cid,cancel.visa_id,cancel.passport_id ,app.id as aid,cancel.officer_name, cancel.status,visa.visa_number, pass.passport_num,pass.first_name,pass.sur_name,pass.nationality, visa.issued_date, visa.expiry_date, cancel.cancelled_date,cancel.create_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_cancel cancel WHERE  cancel.visa_id = visa.id  AND cancel.status IS NOT NULL  AND cancel.passport_id = pass.id AND visa."+filterBy+" like '"+searchValue+"%' group by cancel.id";
		  }else{
			  sql2="SELECT DISTINCT cancel.id as cid,cancel.visa_id,cancel.passport_id ,app.id as aid,cancel.officer_name, cancel.status,visa.visa_number, pass.passport_num,pass.first_name,pass.sur_name,pass.nationality, visa.issued_date, visa.expiry_date, cancel.cancelled_date,cancel.create_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_cancel cancel WHERE  cancel.visa_id = visa.id  AND cancel.status IS NOT NULL  AND cancel.passport_id = pass.id AND pass."+filterBy+" like '"+searchValue+"%' group by cancel.id";
		  }
		  SQLQuery query=session.createSQLQuery(sql2);
		  System.out.println(query);
		  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		  return query.list();
	}

	@Override
	public List<CancelInfo> getofficer_name_and_status(String status, String officer) {
		// TODO Auto-generated method stub
		String officer_name=officer;
		String status1=status;
		System.out.println("OFFIVER NAME IN CANCEL dao:"+officer_name);
		Session session=sessionFactory.openSession();
		 String sql4="SELECT DISTINCT  cancel.id as cid,cancel.status,cancel.officer_name,visa.visa_number, pass.passport_num,pass.first_name,pass.nationality,visa.issued_date,visa.expiry_date,cancel.cancelled_date,app.id FROM  applicant_info app, passport_info pass, visa_info visa, visa_cancel cancel WHERE  app.visa_id = visa.id AND app.id=cancel.applicant_id AND app.passport_id = pass.id AND cancel.officer_name= :officer_name AND cancel.status=:status";
		 SQLQuery query=session.createSQLQuery(sql4);
		 query.setParameter("officer_name",officer_name);
		 query.setParameter("status",status1);
		 query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		 System.out.println("result"+query.list());
		 return query.list();
	}

	@Override
	public CancelInfo getVisaDetails(Long visaId) {
		// TODO Auto-generated method stub
//		CancelInfo visainfo = (CancelInfo) sessionFactory.getCurrentSession().get(CancelInfo.class, visaId);
		Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(CancelInfo.class);
		cr.add(Restrictions.eq("visa_id", visaId));
		CancelInfo cancel=(CancelInfo) cr.setMaxResults(1).uniqueResult();
		return cancel;
	}

	
	
		
	
	
	
}
