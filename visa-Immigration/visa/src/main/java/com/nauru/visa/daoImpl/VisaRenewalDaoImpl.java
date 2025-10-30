package com.nauru.visa.daoImpl;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.persistence.criteria.CriteriaBuilder;

import org.hibernate.Criteria;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.itextpdf.text.log.SysoCounter;
import com.itextpdf.text.pdf.PdfStructTreeController.returnType;
import com.nauru.visa.dao.VisaRenewalDao;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.PaymentInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.service.VisaApplicationService;

@Repository("visarenewaldao")
public class VisaRenewalDaoImpl implements VisaRenewalDao {
	
	@Resource(name="sessionFactory")
    protected SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
           this.sessionFactory = sessionFactory;
    }
   
    protected Session getSession(){
           return sessionFactory.openSession();
    }

	@Override
	public void saveVisaRenewal(RenewalInfo renewal) {
		// TODO Auto-generated method stub
		
		sessionFactory.getCurrentSession().save(renewal);

	}
	
	@Autowired
	public VisaApplicationService  visaapplicationservice;

	@SuppressWarnings("unchecked")
	@Override
	public List<RenewalInfo> listRenewals() {
		// TODO Auto-generated method stub
		return (List<RenewalInfo>) sessionFactory.getCurrentSession().createCriteria(RenewalInfo.class).list();
	}

	@Override
	public RenewalInfo renewal(Long id) {
		// TODO Auto-generated method stub
		
		RenewalInfo renewalapplication = (RenewalInfo) sessionFactory.getCurrentSession().get(RenewalInfo.class, id);
		return renewalapplication;
	}
	
	
	
	
	
	@Override
	public PaymentInfo getpayment(Long id) {
		// TODO Auto-generated method stub
		
		PaymentInfo payment=(PaymentInfo)sessionFactory.getCurrentSession().get(PaymentInfo.class, id);
		
		return payment;
	}
	

	@Override
	public void updateVisaRenewal(RenewalInfo renewalInfo) {
		// TODO Auto-generated method stub
		
		System.out.println("RENEWAL ID IN DAOIMPL"+renewalInfo.getId());
		
		sessionFactory.getCurrentSession().update(renewalInfo);

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ApplicantInfo> getRenewalViewhist(@RequestParam (value="passport_num") String passport) {
		// TODO Auto-generated method stub
		

		System.out.println("HELLLOOOOO");
		String passport_num=passport;
		System.out.println("NOOOO:"+passport_num);
		Session session=sessionFactory.openSession();
		
		/*String sql="SELECT app.status,pass.passport_num, pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration,visa.visa_number FROM applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id = visa.id AND app.passport_id = pass.id  AND pass.passport_num= :passport_num";*/
		//String sql="SELECT renew.status,pass.passport_num, pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration,visa.visa_number FROM visa_renewals renew, passport_info pass, visa_info visa, applicant_info app WHERE app.id=renew.applicant_id AND renew.visa_id = visa.id AND app.passport_id = pass.id AND pass.passport_num= :passport_num";
		
/*	working	String sql="SELECT renew.status,pass.passport_num, pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration,visa.visa_number FROM visa_renewals renew, passport_info pass, visa_info visa, applicant_info app WHERE app.id=renew.applicant_id AND renew.visa_id = visa.id AND app.passport_id = pass.id AND renew.status NOT IN('check_eligibility','re_dirapproval1','need_dtl_initial','re_dirapproval2') AND pass.passport_num= :passport_num";
*/		
		//String sql="SELECT renew.status,visa.expiry_date,pass.passport_num, pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration,visa.visa_number FROM visa_renewals renew, passport_info pass, visa_info visa, applicant_info app WHERE app.id=renew.applicant_id AND renew.visa_id = visa.id AND app.passport_id = pass.id AND renew.status NOT IN('check_eligibility','re_dirapproval1','need_dtl_initial','need_dtl_final','re_dirapproval2','re_geninvoice','re_invoiced','re_renew_visa') AND pass.passport_num= :passport_num  UNION ALL SELECT app.status,visa.expiry_date,pass.passport_num, pass.first_name, pass.gender,pass.nationality,visa.visa_type,visa.duration,visa.visa_number FROM passport_info pass, visa_info visa, applicant_info app WHERE app.passport_id=pass.id AND app.visa_id = visa.id AND app.status IN('issued','rejected','cancelled') AND pass.passport_num= :passport_num UNION ALL SELECT DISTINCT cancel.status,visa.expiry_date,pass.passport_num, pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration,visa.visa_number FROM passport_info pass, visa_info visa, applicant_info app , visa_cancel cancel WHERE cancel.passport_id=pass.id AND cancel.visa_id = visa.id AND cancel.status IN('cancelled','Rejected') AND pass.passport_num= :passport_num ";  app.passport_id = pass.id
		
		String sql="SELECT DISTINCT cancel.status,visa.expiry_date,UNIX_TIMESTAMP(cancel.create_date) as date,pass.passport_num, pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration,visa.visa_number,visa.is_renewed,visa.is_expired,visa.is_cancelled FROM passport_info pass, visa_info visa, applicant_info app , visa_cancel cancel WHERE cancel.passport_id=pass.id AND cancel.visa_id = visa.id AND cancel.status IN('cancelled','Rejected') AND pass.passport_num= :passport_num  UNION ALL  "
				+ "SELECT renew.status,visa.expiry_date,UNIX_TIMESTAMP(renew.create_date) as date,pass.passport_num, pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration,visa.visa_number,visa.is_renewed,visa.is_expired,visa.is_cancelled  FROM visa_renewals renew, passport_info pass, visa_info visa, applicant_info app WHERE app.id=renew.applicant_id AND renew.visa_id = visa.id AND renew.passport_id = pass.id AND renew.status NOT IN('check_eligibility','re_dirapproval1','need_dtl_initial','need_dtl_final','re_dirapproval2','re_geninvoice','re_invoiced','re_renew_visa') AND pass.passport_num= :passport_num  UNION ALL "
				+ "SELECT app.status,visa.expiry_date,UNIX_TIMESTAMP(visa.create_date) as date,pass.passport_num, pass.first_name, pass.gender,pass.nationality,visa.visa_type,visa.duration,visa.visa_number,visa.is_renewed,visa.is_expired,visa.is_cancelled FROM passport_info pass, visa_info visa, applicant_info app WHERE app.passport_id=pass.id AND app.visa_id = visa.id AND app.status IN('issued','rejected','cancelled') AND pass.passport_num= :passport_num ORDER BY date DESC ";

		
		System.out.println("Nummmm:"+passport_num);
		SQLQuery query=session.createSQLQuery(sql);
		query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		//return query.list();
		/*List<ApplicantInfo> apps = new ArrayList<ApplicantInfo>();
		while(query.list().isEmpty())
		{
			apps.addAll(query.list());
		}
		Collections.reverse(apps);*/
		//Collections.reverse(query.list());
		
		return  query.list();
		
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ApplicantInfo> getRenewalPassdetails(@RequestParam (value="passport_num")String passport) {
		// TODO Auto-generated method stub
		
		String passport_num=passport;	
		Session session=sessionFactory.openSession();
		String sql1="SELECT DISTINCT pass.passport_num,pass.sur_name,pass.first_name,pass.create_date,pass.write_date,pass.nationality FROM  applicant_info app, passport_info pass, visa_info visa WHERE   app.visa_id = visa.id AND  app.passport_id = pass.id AND pass.passport_num= :passport_num";
		System.out.println("Nummmm:"+passport_num);
		SQLQuery query=session.createSQLQuery(sql1);
		query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		return query.list();

		
	}

	@SuppressWarnings("unchecked")
	 @Override
	 public List<RenewalInfo> listofRenewals() {
	  // TODO Auto-generated method stub
	  Session session=sessionFactory.openSession();
/*        WORKING*/   String sql2="SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.renewal,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,renewal.renewal_requestdate,renewal.officer_name,renewal.create_date,app.id,visa.duration_type,visa.issued_date,visa.expiry_date, renewal.visa_id FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE    app.id=renewal.applicant_id AND renewal.status IS NOT NULL  AND renewal.passport_id = pass.id AND renewal.visa_id=visa.id  ";     /* app.visa_id = visa.id AND */    /* AND (renewal.visa_id=visa.id OR renewal.visa_id=NULL)*/
         
	 // String sql2="SELECT  DISTINCT renewal.id as renewal_id,app.id as app_id,renewal.status,visa.visa_number,pass.passport_num,pass.first_name,renewal.renewal_requestdate,visa.duration,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE  app.id=renewal.applicant_id   AND renewal.passport_id = pass.id AND renewal.visa_id=visa.id ";
	  
	 // String sql2="SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number, pass.passport_num,pass.first_name,renewal.renewal_requestdate,visa.duration,visa.issued_date,visa.expiry_date,app.id FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE app.id=renewal.applicant_id AND renewal.visa_id = visa.id  app.visa_id=visa.id   AND app.passport_id = pass.id   ";
	  
	/*  String sql2="IF EXISTS (SELECT renewal.visa_id FROM visa_renewals renewal ,applicant_info app,visa_info WHERE renewal.visa_id=visa.id  ) "
	  		+ "THEN (SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.renewal_requestdate,renewal.renewal_duration,app.id,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE app.visa_id = visa.id AND    app.id=renewal.applicant_id   AND app.passport_id = pass.id ) "
	  		+ "ELSE  (SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.renewal_requestdate,renewal.renewal_duration,app.id,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE app.visa_id = visa.id AND    app.id=renewal.applicant_id   AND app.passport_id = pass.id )  ";   
	  */
	  SQLQuery query=session.createSQLQuery(sql2);
	  System.out.println("renewal list"+query.toString());
	  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
	  return query.list();
	}

	
	
	

	@SuppressWarnings("unchecked")
	@Override
	public List<RenewalInfo> listofRenewals2() {
		// TODO Auto-generated method stub
		
		
		 Session session=sessionFactory.openSession();
		  String sql3="SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.renewal_requestdate,renewal.renewal_duration,app.id,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE  app.visa_id = visa.id AND app.id=renewal.applicant_id  AND app.passport_id = pass.id AND renewal.visa_id=visa.id  ";
	                    
		  
		  SQLQuery query=session.createSQLQuery(sql3);
		  System.out.println("renewal list"+query.toString());
		  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		  return query.list();
		
		
		
	}

	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<RenewalInfo> getRenewalInfos_bystatus(@RequestParam(value="status") String rstatus) {
		// TODO Auto-generated method stub
		String status=rstatus;
		
		System.out.println("inside staus daoimpl"+status);
	/*	return (List<RenewalInfo>) sessionFactory.getCurrentSession().createCriteria(RenewalInfo.class,status).list();*/
		
		Session session=sessionFactory.openSession();
		
		  String sql3="SELECT DISTINCT  renewal.id as renewal_id,renewal.status,renewal.officer_name,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.renewal_requestdate,renewal.renewal_duration,app.id,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE  app.visa_id = visa.id AND app.id=renewal.applicant_id AND app.passport_id = pass.id AND renewal.status= :status";
		  SQLQuery query=session.createSQLQuery(sql3);
		  query.setParameter("status",status);
		  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		  System.out.println("result"+query.list());
		  return query.list();
		
	}

	@Override
	public Long saveVisabyId(RenewalInfo renewal) {
		// TODO Auto-generated method stub
		
		sessionFactory.getCurrentSession().save(renewal);
		
		return renewal.getId();
	}
	@SuppressWarnings("unused")
	@Override
	public void updateVisaRenewalstatus(Long id) {
		// TODO Auto-generated method stub
	/*	Session session=sessionFactory.openSession();
		long idd=id;
		String newName="check_eligibility";
		System.out.println("inside status update id is"+idd);
		String sql4 = "UPDATE visa_renewals SET status='check_eligibility'   WHERE id=?";
	
		SQLQuery query=session.createSQLQuery(sql4);
		query.setParameter(0,42);
		
	    System.out.println("result"+query.toString());*/
		//query.setParameter(0, newName);
		
	
		Session session = sessionFactory.getCurrentSession();
		RenewalInfo	renewal = (RenewalInfo) session.get(RenewalInfo.class,id);
		renewal.setStatus("check_eligibility");
		session.update(renewal);
		
		
	}

	@Override
	public List<DocumentsInfo> getAllDocumentsRenewal(Long id) {
		// TODO Auto-generated method stub
		Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(DocumentsInfo.class);
		cr.add(Restrictions.eq("renewal_id", id));
		@SuppressWarnings("unchecked")
		List<DocumentsInfo> docs = cr.list();
		return docs;
		
		
	}

	
	
	
	@Override
	public Long saveReevidencebyId(PassportInfo pass) {
		// TODO Auto-generated method stub
		
		
		sessionFactory.getCurrentSession().save(pass);
		
		return pass.getId();
	}

	@Override
	public PassportInfo getPassportDetailsbyId(Long id) {
		// TODO Auto-generated method stub
		
		PassportInfo passport=(PassportInfo) sessionFactory.getCurrentSession().get(PassportInfo.class, id);
		
		return passport;
		
	}

	@Override
	public void updatePassport(PassportInfo pass) {
		// TODO Auto-generated method stub
		
		System.out.println("inside passport updation");
		
		sessionFactory.getCurrentSession().update(pass);
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<RenewalInfo> getRenewalInfos_byofficer(@RequestParam(value="officer") String officer) {
		// TODO Auto-generated method stub
		
		/*Session session=sessionFactory.getCurrentSession();
		
		System.out.println("INSIDE STATUS DAOIMPL");
		System.out.println("inside officer daoimpl"+officer);
		Criteria cr=session.createCriteria(RenewalInfo.class);
		cr.add(Restrictions.eq("officer_name", officer));
		
		@SuppressWarnings("unchecked")
		List<RenewalInfo> renewalInfos = cr.list();
		return renewalInfos;
		*/
		
		
		System.out.println("inside staus daoimpl"+officer);
		/*	return (List<RenewalInfo>) sessionFactory.getCurrentSession().createCriteria(RenewalInfo.class,status).list();*/
			
		    String officer_name=officer;
			Session session=sessionFactory.openSession();
			
			  String sql4="SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.officer_name,renewal.renewal_requestdate,renewal.renewal_duration,app.id,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE  app.visa_id = visa.id AND app.id=renewal.applicant_id AND app.passport_id = pass.id AND renewal.officer_name= :officer_name";
			  SQLQuery query=session.createSQLQuery(sql4);
			  query.setParameter("officer_name",officer_name);
			  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
			  System.out.println("result"+query.list());
			  return query.list();
			
		
		
	}

	/*@Override
	public List<RenewalInfo> listofRenewalsbydate(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		
		
		
		 Session session=sessionFactory.openSession();
		         WORKING   String sql2="SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.renewal_requestdate,renewal.officer_name,app.id,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE    app.id=renewal.applicant_id AND renewal.status IS NOT NULL  AND app.passport_id = pass.id AND renewal.visa_id=visa.id AND  visa.issued_date >= :beginDate and visa.issued_date <= :endDate ";      app.visa_id = visa.id AND      AND (renewal.visa_id=visa.id OR renewal.visa_id=NULL)
		          
		 
		 	  SQLQuery query=session.createSQLQuery(sql2);
		 	 query.setParameter("beginDate", d1);
		 	query.setParameter("endDate", d2);
		 	  System.out.println("renewal list"+query.toString());
		 	  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP).setFirstResult(offset!=null?offset:0)
				.setMaxResults(maxResults!=null?maxResults:10);
		 	  return query.list();
	}*/

	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<RenewalInfo> listofRenewalsbydate(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		
		
		Date da1 =d1;
		Date da2 =d2;
		System.out.println("DAte in renewal:"+da1);
		System.out.println("DAte in renewal:"+da2);
		 Session session=sessionFactory.openSession();															//sum(payment.total_amount)as visa_fee,sum(payment.processing_fee)as process_fee,sum(payment.total_amount + payment.processing_fee) as total,
		 String sql2="SELECT DISTINCT  renewal.id as renewal_id, renewal.status,visa.visa_number,pass.nationality,visa.issued_date,renewal.renewal_requestdate, pass.passport_num,pass.first_name,pass.sur_name,pass.middle_name,renewal.officer_name,app.id,payment.total_amount,payment.processing_fee FROM  applicant_info app, passport_info pass, visa_info visa,payment_info payment, visa_renewals renewal WHERE    app.id=renewal.applicant_id AND renewal.payment_id=payment.id AND renewal.status IS NOT NULL AND renewal.status IN('renewed') AND app.passport_id = pass.id AND renewal.visa_id=visa.id AND visa.issued_date BETWEEN :d1 AND :d2 ";      /*app.visa_id = visa.id AND      AND (renewal.visa_id=visa.id OR renewal.visa_id=NULL)*/
		 	  SQLQuery query=session.createSQLQuery(sql2);
		 	  System.out.println("renewal list"+query.toString());
		 	 query.setParameter("d1",da1);
		 	 query.setParameter("d2",da2);
		 	query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		 	 /* query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP).setFirstResult(offset!=null?offset:0)
				.setMaxResults(maxResults!=null?maxResults:10);*/
		 	  return query.list();
		
	}

	
	@SuppressWarnings("unused")
	@Override
	public String prepareInvoiceTemplateRenewal(String template, ApplicantInfo app,RenewalInfo renewal) {
		// TODO Auto-generated method stub
		
		VisaTypeInfo vti = getvisatypebyId(renewal.getVisainfo().getCategory());
		double total_fee ;
		String getfees="";
		String getprocess_fees;
		String special="";
		String No="2";
		String Process_fee_text="Processing Fee";
		String AUD="AUD";
		String invoice_no;
		
		NumberFormat formatter = new DecimalFormat("#0.00");
		if(renewal.getPaymentinfo().isIs_special_fee()){
			getfees=formatter.format(renewal.getPaymentinfo().getSpecial_fee());
		}else{
			getfees=formatter.format(renewal.getPaymentinfo().getTotal_amount());
		}
		//String getfees=formatter.format(renewal.getPaymentinfo().getTotal_amount());
		System.out.println("procee fee"+renewal.getPaymentinfo().getProcessing_fee());
		 getprocess_fees=formatter.format(renewal.getPaymentinfo().getProcessing_fee());
		
		String invoice_format = vti.getInvoice_format();
		System.out.println("renewal invoice format"+invoice_format);
		
		System.out.println("The Decimal Value is:"+getfees);
		
		double fee=0.00;
		if(renewal.getPaymentinfo().isIs_special_fee()){
			System.out.println("INSIDE SPECIAL FEE");
			
			total_fee = renewal.getPaymentinfo().getSpecial_fee().doubleValue();
			//getprocess_fees=formatter.format(fee);
			getprocess_fees="";
			No="";
			Process_fee_text="";
			AUD="";
			special="";
			
		}else{
			total_fee = renewal.getPaymentinfo().getTotal_amount().doubleValue() +renewal.getPaymentinfo().getProcessing_fee().doubleValue();
		}
		
		
		String total_fees=formatter.format(total_fee);
		
		System.out.println(renewal.getVisainfo().getCategory());
		/*String tablehead = "<table class='table table-striped tableinv'>"
					    	+"<thead><tr><th class='col-md-1'>ITEM</th><th class='col-md-5'>DESCRIPTION</th><th class='col-md-2'>UNIT PRICE</th>"
					        +"<th class='col-md-2'>LINE TOTAL</th></tr></thead>";
					        
		String tablebody = "<tr><td>1</td>"
				+ " <td>"+renewal.getVisainfo().getVisa_type()+" (" +vti.getCategory()+")</td>"
				+ "<td id='amt'><span>AUD "+ getfees+ "</span></td>"
				+" <td id='amt1'><span>AUD "+getfees+" </span></td>"
				+"<tr><td>2</td><td>Processing Fee</td>"
				+" <td id='amtp1'><span>AUD "+getprocess_fees+"</span></td>"
				+"<td id='amtp2'><span>AUD "+getprocess_fees+"</span></td></tr>"
				+"<tr><td>  </td><td>  </td><td>  </td><td>  </td></tr>"
				+"<tr style='border: none; background:none;'><td style='border: none; background:none;text-align: right;' colspan='3'>Sub Total </td>"
				+"<td colspan='1' id='amt3'><span>AUD "+ total_fees +"</span> </td></tr>"
				+"<tr style='border: none;'><td style='border: none; background:none;text-align: right;' colspan='3'>Total </td>"
				+"<td colspan='1' ><span id='amt4'>AUD " + total_fees + "</span></td>"
				+"</tr></tbody>"; */
		
		String tablehead = "<table class='table table-striped tableinv'>"
		    	+"<thead><tr><th class='col-md-1'>ITEM</th><th class='col-md-5'>DESCRIPTION</th><th class='col-md-2'>UNIT PRICE</th>"
		        +"<th class='col-md-2'>LINE TOTAL</th></tr></thead>";
		        
		String tablebody = "<tbody><tr><td>1</td>"
		+ " <td>"+app.getVisainfo().getVisa_type()+" (" +vti.getCategory()+")"+special+"</td>"
		+ "<td id='amt'><span>AUD "+ getfees+ "</span></td>"
		+" <td id='amt1'><span>AUD "+getfees+" </span></td></tr>"
		+"<tr><td>"+No+"</td><td>"+Process_fee_text+"</td>"
		+" <td id='amtp1'><span>"+AUD+" "+getprocess_fees+"</span></td>"
		+"<td id='amtp2'><span>"+AUD+" "+getprocess_fees+"</span></td></tr>"
		+"<tr><td>  </td><td>  </td><td>  </td><td>  </td></tr>"
		+"<tr style='border: none; background:none;'><td style='border: none; background:none;text-align: right;' colspan='3' class='subtotalinv'>Sub Total </td>"
		+"<td colspan='1' id='amt3'><span>AUD "+ total_fees +"</span> </td></tr>"
		+"<tr style='border: none;'><td style='border: none; background:none;text-align: right;' colspan='3' class='totalinv'>Total </td>"
		+"<td colspan='1' ><span id='amt4'>AUD " + total_fees + "</span></td>"
		+"</tr></tbody></table>";     
					         
				
		String table = tablehead+tablebody; 		        
					       
					        
					      
					  
		Date dateNow = new Date();
		 SimpleDateFormat ddMMMyyyyFormat = new SimpleDateFormat("dd-MMM-yyyy");
		 String date_to_string = ddMMMyyyyFormat.format(dateNow);
		 
		 System.out.println(date_to_string);
		 
		 DateFormat dateFormat = new SimpleDateFormat("YY");
			Date date = new Date();
		/* Long payment_id = app.getPaymentinfo().getId();
		
		
		 
		 
		 int payment_no;
		 if( payment_id == null){
			  payment_no = (int) (getLastPaymentNo() + 1); 
		 }else{
			  payment_no = (int) app.getPaymentinfo().getId();
		 }
		 */
		Map<String, String> invoice_array = new HashMap<String, String>();
		//String sponsor=app.getSponsor_name();
		String sponsor=renewal.getSponsor_name();

		if(null !=sponsor){
			
			if(sponsor.equalsIgnoreCase("Other")){
				sponsor=renewal.getSponsor_other();
				
			}
			invoice_array.put("{{sponsor}}",sponsor);

		}
		else{
			invoice_array.put("{{sponsor}}"," ");
		}
		
		
		String visa_type=renewal.getVisainfo().getVisa_type();
		    Long countofvisa=visaapplicationservice.getCountofInvoicedinIssued2(visa_type,renewal.getVisainfo().getClassification());
			System.out.println("COUNT OF VISA IN INVOICED"+countofvisa);
			String counts=String.format("%04d",countofvisa+1);
			
			String invoice_number=renewal.getPaymentinfo().getInvoice_no();
			System.out.println("INVOICE NUMBER IN DB"+invoice_number);
			if(renewal.getStatus().equals("re_geninvoice")){
				System.out.println("inside null invoive number");
				invoice_no=invoice_format+"-"+dateFormat.format(date)+"-"+counts;
					
			}else{
				if(null==invoice_number){
					System.out.println("inside invoice number  null");
					invoice_no="";
				}
				else{
					System.out.println("invoice number not null");
					invoice_no=invoice_number;
				}
			}
			
			/*if(null==invoice_number){
				System.out.println("inside null invoive number");
				invoice_no=invoice_format+"-"+dateFormat.format(date)+"-"+counts;
				
			}
			else{
				System.out.println("inside invoice number not null");
				invoice_no=invoice_number;
			}*/
			
			System.out.println("APPENDING COUNT IS"+counts);
		 
		
		
		invoice_array.put("{{name}}", app.getPassport_info().getSur_name()+' '+app.getPassport_info().getFirst_name() +' ' + app.getPassport_info().getMiddle_name());
		invoice_array.put("{{current_date}}", date_to_string);
		invoice_array.put("{{invoice_no}}",invoice_no);
		invoice_array.put("{{content}}", table);
		invoice_array.put("<br>", "<br/>");
		invoice_array.put("align='bottom'>", "align='bottom'/>");
		invoice_array.put("alt='signature'>", "alt='signature'/>");
		invoice_array.put("align=\"bottom\">", "align=\"bottom\"/>");
		invoice_array.put("alt=\"signature\">", "alt=\"signature\"/>");
		String new_string = template;
		for(Map.Entry<String, String> entry:invoice_array.entrySet()){
			new_string = new_string.replace(entry.getKey(), entry.getValue());
		}
		
		return new_string;
	}
	@Override
	public VisaTypeInfo getvisatypebyId(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaTypeInfo.class);
		cr.add(Restrictions.eq("id", id));
		VisaTypeInfo typeinfo = (VisaTypeInfo) cr.uniqueResult();
		return typeinfo;
	}
	
	
	@Override
	public PassportInfo setReevidenceId(String passno) {
		// TODO Auto-generated method stub
		
		Long revid=(long) 1;
		
		String passport_num=passno;	
		Session session=sessionFactory.openSession();
		String sql1="UPDATE  passport_info SET rev_id =1 WHERE passport_num= :passport_num";
		System.out.println("Nummmm:"+passport_num);
		SQLQuery query=session.createSQLQuery(sql1);
		query.setParameter("passport_num", passport_num);
		//query.setParameter("revid", revid);
        query.executeUpdate();
		System.out.println("update query"+query.toString());
		
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		
		
		return null;

	}

	@Override
	public Long saveReevidenceInfobyId(ReevidenceInfo rev) {
		// TODO Auto-generated method stub
         sessionFactory.getCurrentSession().save(rev);
		
		return rev.getId();
	}

	@Override
	public void updateReevidenceInfo(ReevidenceInfo rev) {
		// TODO Auto-generated method stub
		
System.out.println("RENEWALINFO ID IN  DAOIMPL"+rev.getReevidence_requestdate());
		
		//sessionFactory.getCurrentSession().update(rev);
sessionFactory.getCurrentSession().update(rev);
//return applicant.getId();
		
	}

	@Override
	public List<DocumentsInfo> getAllDocumentsReevidence(Long id) {
		// TODO Auto-generated method stub
		Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(DocumentsInfo.class);
		cr.add(Restrictions.eq("reevidence_id", id));
		@SuppressWarnings("unchecked")
		List<DocumentsInfo> docs = cr.list();
		return docs;
	}

	@Override
	public ReevidenceInfo getReeveidenceDetailsById(Long id) {
		// TODO Auto-generated method stub
		ReevidenceInfo reevidenceapplication = (ReevidenceInfo) sessionFactory.getCurrentSession().get(ReevidenceInfo.class, id);
		return reevidenceapplication;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ReevidenceInfo> listofReevidence() {
		// TODO Auto-generated method stub
		Session session=sessionFactory.openSession();  /*SELECT DISTINCT  rev.id as rev_id,rev.status, pass.passport_num,pass.first_name,rev.reevidence_requestdate,rev.officer_name,app.id FROM  applicant_info app,reevidence_info rev  WHERE  rev.passport_id = pass.id AND rev.status IS NOT NULL */
		/*        WORKING*/   String sql2="SELECT rev.id,rev.re_visaid as visaid,rev.re_passid as passid,pass.sur_name,pass.middle_name,pass.country_name,pass.first_name,pass.nationality,pass.passport_num,rev.reevidence_requestdate,rev.officer_name,rev.create_date,rev.status,rev.applicant_id,visa.visa_number,visa.renewal FROM reevidence_info rev,passport_info pass,visa_info visa WHERE rev.passport_id=pass.id AND visa.id=re_visaid ";  
/*		                                   
*/			
			  SQLQuery query=session.createSQLQuery(sql2);
			  System.out.println("reveidence list"+query.toString());
			  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
			  return query.list();}

	@Override
	public List<ReevidenceInfo> listofReevidence(String status) {
		// TODO Auto-generated method stub
	String rstatus=status;
		
		System.out.println("inside staus daoimpl"+status);
	/*	return (List<RenewalInfo>) sessionFactory.getCurrentSession().createCriteria(RenewalInfo.class,status).list();*/
		
		Session session=sessionFactory.openSession();
		
		 // String sql3="SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.renewal_requestdate,renewal.renewal_duration,app.id,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE  app.visa_id = visa.id AND app.id=renewal.applicant_id AND app.passport_id = pass.id AND renewal.status= :status";
/*        WORKING*/   String sql2="SELECT rev.id,rev.create_date,rev.officer_name,pass.sur_name,pass.middle_name,pass.country_name,pass.first_name,pass.passport_num,rev.reevidence_requestdate ,rev.status,rev.applicant_id FROM reevidence_info rev,passport_info pass WHERE rev.passport_id=pass.id AND rev.status =:rstatus";  

		  SQLQuery query=session.createSQLQuery(sql2);
		  query.setParameter("rstatus",rstatus);
		  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		  System.out.println("result"+query.list());
		  return query.list();
			}

	@Override
	public List listofReevidenceByofficer(String officer) {
		// TODO Auto-generated method stub
		String officer_name=officer;System.out.println("inside staus daoimpl"+officer);
		/* return (List) sessionFactory.getCurrentSession().createCriteria(RenewalInfo.class,status).list();*/
		Session session=sessionFactory.openSession();
		// String sql3="SELECT DISTINCT renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.renewal_requestdate,renewal.renewal_duration,app.id,visa.issued_date,visa.expiry_date FROM applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE app.visa_id = visa.id AND app.id=renewal.applicant_id AND app.passport_id = pass.id AND renewal.status= :status";
		/* WORKING*/
		 String sql2="SELECT rev.id,pass.sur_name,pass.middle_name,rev.create_date,rev.officer_name,pass.country_name,pass.first_name,pass.passport_num,rev.reevidence_requestdate ,rev.status,rev.applicant_id FROM reevidence_info rev,passport_info pass WHERE rev.passport_id=pass.id AND rev.officer_name =:officer_name";
		SQLQuery query=session.createSQLQuery(sql2);
		query.setParameter("officer_name",officer_name);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		System.out.println("result"+query.list());
		return query.list();
	}

	@Override
	public Integer getpaymentId(Long id) {
		// TODO Auto-generated method stub
	Session session=sessionFactory.openSession();
		
		//String sql="SELECT DISTINCT pass.rev_id,pass.passport_num,pass.create_date,pass.write_date,pass.nationality FROM  applicant_info app, passport_info pass WHERE   app.passport_id = pass.id AND pass.passport_num= :passport_num GROUP BY pass.passport_num";

		
		
		String sql="SELECT renewal.payment_id FROM visa_renewals renewal WHERE renewal.id =:id  ";
		System.out.println("Nummmm:"+id);
		SQLQuery query=session.createSQLQuery(sql);
		query.setParameter("id", id);
		//query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		System.out.println("Payment id:"+query.uniqueResult());
		
		
		//Map<Integer,Integer>pay=(Map<Integer,Integer>) query.uniqueResult();
		
		if(query.uniqueResult()!=null)
		{
			return (Integer) query.uniqueResult();

		}
		else
		{
			return  0;
		
		}

	}
	
	@Override
	public String prepareReVisaLetter(Long id, String template) {
		ReevidenceInfo info = getReeveidenceDetailsById(id);
		if( null == info.getReevidence_letter() ){
			System.out.println("Inside GENERATE TEMPLATE");
		// TODO Auto-generated method stub
		System.out.println("Ajax Id is :"+id);
		String name ="";
		String dob ="";
		String nationality = "";
		String country_name = "";
		String newPassportNumber ="";
		String oldPassportNumber = "";
		String visaNumber = "";
		String visaType = "";
		String visaClassification ="";
		String entries ="";
		String sponsorName ="";
		String issuedDate = "";
		String reEvidencedDate = "";
		String visaExpiryDate = "";
		
		//Get values and assign to String
		//ReevidenceInfo info = getReeveidenceDetailsById(id);
		System.out.println("VISA ID IN RE-EVIDNCE"+info.getRe_visaid());
		VisaInfo visainfo=visadetails(info.getRe_visaid());
		VisaInfo vdir=visadetails(info.getVisainfo().getId());
	
		System.out.println("NEW VISA NUMBER"+visainfo.getVisa_number());
		System.out.println("Applicant Id is :"+info.getApplicant_id());
		Long applicant_id = info.getApplicant_id();
		ApplicantInfo applicant = getApplicant(applicant_id);
		//VisaTypeInfo vti = getvisatypebyId(applicant.getVisainfo().getCategory());
		VisaTypeInfo vti =getvisatypebyId(visainfo.getCategory());
		if(applicant.getPassport_info().getPrevious_passid() != null){
			Long oldPassportId = applicant.getPassport_info().getPrevious_passid();
			PassportInfo oldPassportInfo = getPassportById(oldPassportId);
			oldPassportNumber = oldPassportInfo.getPassport_num();
		}else{
			oldPassportNumber =  applicant.getPassport_info().getPassport_num();
		}
		
		name = info.getPassport_info().getSur_name()+" "+info.getPassport_info().getFirst_name()+" "+info.getPassport_info().getMiddle_name();
		System.out.println("Name is:"+ name);
		SimpleDateFormat ddMMMyyyyFormat = new SimpleDateFormat("dd-MMM-yyyy");
		dob = ddMMMyyyyFormat.format(info.getPassport_info().getDob());
		nationality = info.getPassport_info().getNationality();
		country_name=info.getPassport_info().getCountry_name();
		newPassportNumber = info.getPassport_info().getPassport_num();
		
		visaNumber = visainfo.getVisa_number();
		//visaNumber = applicant.getVisainfo().getVisa_number();
		//visaType = applicant.getVisainfo().getVisa_type();
		visaType =visainfo.getVisa_type();
/*		visaClassification  = applicant.getVisainfo().getClassification();
*/		visaClassification  = visainfo.getClassification();
		sponsorName = applicant.getSponsor_name();
		if(sponsorName.equalsIgnoreCase("Other")){
			sponsorName=applicant.getSponsor_other();
		}
		entries = vti.getCategory();
		//issuedDate= ddMMMyyyyFormat.format(applicant.getVisainfo().getIssued_date());
		issuedDate=ddMMMyyyyFormat.format(visainfo.getIssued_date());
		
		if(info.getReevidenced_date() != null){
			reEvidencedDate = ddMMMyyyyFormat.format(info.getReevidenced_date());
		}else{
			reEvidencedDate = ddMMMyyyyFormat.format(new Date());
		}
		//reEvidencedDate = ddMMMyyyyFormat.format(info.getReevidenced_date());
		//visaExpiryDate = ddMMMyyyyFormat.format(applicant.getVisainfo().getExpiry_date());
		visaExpiryDate = ddMMMyyyyFormat.format(visainfo.getExpiry_date());
		
		Long dir_id=vdir.getDirector_id();
		System.out.println("dir id in reevidence letter:"+dir_id);
		
		//Get Director Name and Signature
		 String directorName = "";
		 String directorSignature  = "";
		 String designation="";
		 Users dir_user=new Users();
		 if(null== dir_id || dir_id == 0){
			 directorName ="Rajeev Keerthiyil";
			 directorSignature = "signature_1.jpeg";
			 designation="DIRECTOR OF IMMIGRATION";
		 }
		 else
		 {
			  dir_user = getDirectorUser(dir_id);
			 System.out.println("Director Name is :"+dir_user.getName());
			 System.out.println("Signature is :"+dir_user.getSignature());
			 directorName = dir_user.getName();
			 directorSignature = dir_user.getSignature();
			 designation=dir_user.getDesignation();
		 }
		
		/* 
		 if(dir_user.getName().equals("") || null == dir_user.getSignature() ||  dir_user.getSignature().equals("") ){
			 System.out.println("FROM PREPARE VISA LETTER");
			 directorName ="Rajeev Keerthiyil";
			 directorSignature = "signature_1.jpeg";
			 designation="Director Of Immigration";
		 }else{
			 System.out.println("Director Name is :"+dir_user.getName());
			 directorName = dir_user.getName();
			 directorSignature = dir_user.getSignature();
			 designation=dir_user.getDesignation();
		 }*/
		
		System.out.println("New passport number:"+newPassportNumber);
		System.out.println("old passportnumber:"+oldPassportNumber);
		
	
		
		Map<String, String> template_array = new HashMap<String, String>();
		template_array.put("{{name}}", name);
		template_array.put("{{dob}}", dob);
		template_array.put("{{newPassportNumber}}", newPassportNumber);
		template_array.put("{{oldPassportNumber}}", oldPassportNumber);
		template_array.put("{{country_name}}", country_name);
		template_array.put("{{nationality}}", nationality);
		template_array.put("{{visaNumber}}", visaNumber);
		template_array.put("{{visaType}}", visaType);
		template_array.put("{{visaClassification}}", visaClassification);
		template_array.put("{{entries}}", entries);
		template_array.put("{{sponsorName}}", sponsorName);
		template_array.put("{{issuedDate}}", issuedDate);
		template_array.put("{{reEvidencedDate}}", reEvidencedDate);
		template_array.put("{{visaExpiryDate}}", visaExpiryDate);
		template_array.put("<br>", "<br/>");
		/*template_array.put("align='bottom'>", "align='bottom'/>");
		template_array.put("alt='signature'>", "alt='signature'/>");*/
		template_array.put("align=\"bottom\">", "align=\"bottom\"/>");
		template_array.put("alt=\"signature\">", "alt=\"signature\"/>");

		//For Temp Director
		template_array.put("{{director_name}}", directorName);
		template_array.put("{{director_signature}}", directorSignature);
		template_array.put("{{director_designation}}", designation);
		String new_string = template;
		for(Map.Entry<String, String> entry:template_array.entrySet()){
			new_string = new_string.replace(entry.getKey(), entry.getValue());
		}
		return new_string;
		}else{
			System.out.println("Outside GENERATE TEMPLATE");
			return info.getReevidence_letter();
		}
	}

	
	public ApplicantInfo getApplicant(Long id) {
		// TODO Auto-generated method stub
		ApplicantInfo applicant = (ApplicantInfo) sessionFactory.getCurrentSession().get(ApplicantInfo.class, id);
		return applicant;
	}

	
	public PassportInfo getPassportById(Long id){
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		cr.add(Restrictions.eq("id", id));
		PassportInfo passport = (PassportInfo) cr.setMaxResults(1).uniqueResult();
		return passport;
	}

	@Override
	public boolean Isrenewal(Long app_id) {
		// TODO Auto-generated method stub
		
		Session session = sessionFactory.getCurrentSession();
		String sql="SELECT DISTINCT renewal.applicant_id FROM visa_renewals renewal,visa_info visa WHERE applicant_id =:applicant_id AND renewal.visa_id=visa.id AND status ='renewed '";
		SQLQuery query=session.createSQLQuery(sql);
		query.setParameter("applicant_id", app_id);
		System.out.println("applicant_id"+query.list());
		System.out.println("SIZE OF QUERY"+query.list().size());
		
		if(query.list().size()>0)
		{
			return true;
			
		}
		else
			return false;
		
		
		
		
		
	}

	@Override
	public Long getRenewalIdbyApplicant(Long app_id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		String sql="SELECT DISTINCT renewal.id FROM visa_renewals renewal,visa_info visa WHERE applicant_id =:applicant_id AND renewal.visa_id=visa.id AND renewal.status ='renewed '";
		SQLQuery query=session.createSQLQuery(sql);
		query.setParameter("applicant_id", app_id);	
		
		//System.out.println("RENEWAL ID:"+query.uniqueResult());
		
		if(query.list().size()>0)
		{
			System.out.println("inside not null");
			
			System.out.println("renewal id"+ query.list());
			ArrayList<Long> alist = (ArrayList<Long>) query.list();
			System.out.println(alist.get(0));
			Long id = Long.parseLong(String.valueOf(alist.get(0)));
			return id;

		}
		else{
			System.out.println("inside null");
			return (long) 0;

		}
		
		
	}

	@Override
	public VisaInfo visadetails(Long visaid) {
		// TODO Auto-generated method stub
		VisaInfo visainfo = (VisaInfo) sessionFactory.getCurrentSession().get(VisaInfo.class, visaid);
		return visainfo;
	}

	@Override
	public List<ApplicantInfo> getVisaDetailsbyOldPass(String passport_id) {
		// TODO Auto-generated method stub
		System.out.println("Passport Number is :"+passport_id);
		Session session = sessionFactory.getCurrentSession();
		List<ApplicantInfo> applicant_infos = new ArrayList<ApplicantInfo>();
		List<PassportInfo> pass_his = getPassportHistory(passport_id);
		System.out.println("Passport History is :"+pass_his.toString());
		List<ReevidenceInfo> revInfos = getRevbyPassport(pass_his);
		System.out.println("Revevidence is :"+revInfos.toString());
		
		
		
		for (ReevidenceInfo reevidenceInfo : revInfos) {
			if(null !=reevidenceInfo){
			
			System.out.println("size"+reevidenceInfo.toString());
			PassportInfo passport = getPassportById(reevidenceInfo.getRe_passid());
			System.out.println("Passport is :"+passport.getPassport_num());
			Criteria cr = session.createCriteria(VisaInfo.class);
			cr.add(Restrictions.eq("id", reevidenceInfo.getRe_visaid()));
			VisaInfo visa = (VisaInfo) cr.setMaxResults(1).uniqueResult();
			System.out.println("Visa is :"+visa.getVisa_number());
			ApplicantInfo app = new ApplicantInfo();
			System.out.println("HELLOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO");
			System.out.println("RENEWED"+passport.getRev_id());
			if(null ==passport.getRev_id() || null == reevidenceInfo.getStatus()){
				String status=GetstatusbyId(passport, visa);
				System.out.println("STATUS IN HISTORY"+status);
				if(status !="no"){
					app.setStatus(status);
					
				}
			}
			else{
			app.setStatus(reevidenceInfo.getStatus());
			}
			app.setPassport_info(passport);
			app.setVisainfo(visa);
			applicant_infos.add(app);
			}
			
		}
		System.out.println("Applicant Infos is :"+applicant_infos.toString());
		return applicant_infos;
	}
	
	
	public List<ReevidenceInfo> getRevbyPassport(List<PassportInfo> passports){
		Session session = sessionFactory.getCurrentSession();
		List<ReevidenceInfo> listRevRecs = new ArrayList<ReevidenceInfo>();
		for (PassportInfo passportInfo : passports) {
			Criteria cr = session.createCriteria(ReevidenceInfo.class);
			/*cr.add(Restrictions.disjunction().add(Restrictions.eq("re_passid", passportInfo.getId()))
					.add(Restrictions.eq("passport_info", passportInfo)));*/
			cr.add(Restrictions.eq("re_passid", passportInfo.getId()));
			//cr.add(Restrictions.eq("passport_id", passportInfo.getId()));
			ReevidenceInfo revinfo = (ReevidenceInfo) cr.setMaxResults(1).uniqueResult();
			listRevRecs.add(revinfo);
		}
		return listRevRecs;
		
	}
	
	
	
	public List<PassportInfo> getPassportHistory(String passport_num) {
		// TODO Auto-generated method stub
		PassportInfo passport = getPassport(passport_num);
		List<PassportInfo> passportHistory = new ArrayList<PassportInfo>();
		System.out.println("Passport Num is from Daompl:"+passport.getPassport_num());
		System.out.println("Previous Pass Id is :"+passport.getPrevious_passid());
		passportHistory.add(passport);
	/*	if ( null == passport.getPrevious_passid() ){
			//Do Nothing
			
			
		}else{
			//do {
	*/		while (null != passport.getPrevious_passid()){
		System.out.println("Pass Id is :"+passport.getPrevious_passid());
		System.out.println("Passport Num is from Daompl:"+passport.getPassport_num());
				Long id = passport.getPrevious_passid();
				passport = getPassportById(id);
				passportHistory.add(passport);
			} 
		//}
		return passportHistory;
	}


	public PassportInfo getPassport(String passport_num){
		
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		cr.add(Restrictions.eq("passport_num", passport_num));
		PassportInfo passport = (PassportInfo) cr.setMaxResults(1).uniqueResult();
		return passport;
		
	}


	public String GetstatusbyId(PassportInfo passport, VisaInfo visa) {
		// TODO Auto-generated method stub
		//PassportInfo passportInfo = getPassportById(passid);
		//VisaInfo visainfo = visadetails(visaid);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(ApplicantInfo.class);
		cr.add(Restrictions.eq("visainfo", visa));
		cr.add(Restrictions.eq("passport_info", passport));
		ApplicantInfo app=(ApplicantInfo) cr.setMaxResults(1).uniqueResult();
		if(null != app && null !=app.getStatus()){
		return app.getStatus();	
			
		}
		/*String sql="SELECT app.status from applicant_info app,passport_info pass,visa_info visa where app.visa_id =:visaid AND app.passport_id =:passid ";
		SQLQuery query=session.createSQLQuery(sql);
		query.setParameter("passid", passid);	
		query.setParameter("visaid", visaid);	
		System.out.println("issunce status"+query.toString());
		if(query.list().size()>0){
			
			return (String) query.setMaxResults(1).uniqueResult();
		}*/
		else{
			
			
			/*System.out.println("inside else for renewal");
			//Session session = sessionFactory.getCurrentSession();
			String sql1="SELECT renew.status from visa_renewals renew,passport_info pass,visa_info visa where renew.visa_id =:visaid AND renew.passport_id =:passid ";
			SQLQuery query1=session.createSQLQuery(sql1);
			query1.setParameter("passid", passid);	
			query1.setParameter("visaid", visaid);	
			System.out.println("renewal status"+query1.toString());

			if(query1.list().size()>0){
				
				return (String) query1.setMaxResults(1).uniqueResult();
			}*/
			Criteria cr1=session.createCriteria(RenewalInfo.class);
			cr1.add(Restrictions.eq("visainfo", visa));
			cr1.add(Restrictions.eq("passport_id", passport));
			RenewalInfo renew=(RenewalInfo) cr1.setMaxResults(1).uniqueResult();
			if(null !=renew.getStatus()){
			return renew.getStatus();	
				
			}
			else{
				
				return "no";
			}
			
		}

		
		
	}

	@Override
	public Long getCountofInvoicedinRenewed2(String visatype, String classification) {
		// TODO Auto-generated method stub
		Date date=new Date();
		int year = Calendar.getInstance().get(Calendar.YEAR);	
		System.out.println("year"+year);
		
		String type=visatype;
		String classi=classification;
		Session session=sessionFactory.openSession();
		String sql="SELECT COUNT(*) FROM visa_renewals renew,applicant_info app,visa_info visa WHERE renew.status NOT IN('check_eligibility','re_dirapproval1')  AND visa.visa_type =:type AND app.old_record !=1 AND renew.applicant_id=app.id AND visa.classification =:classi AND renew.visa_id=visa.id AND YEAR(visa.issued_date) =:year";
		SQLQuery query=session.createSQLQuery(sql);
		query.setParameter("type", type);
		query.setParameter("classi", classi);
		query.setParameter("year", year);

		
		BigInteger totalCount = (BigInteger) query.setMaxResults(1).uniqueResult();
		System.out.println("TotalCountBy Type :"+totalCount);
		
		if(totalCount.equals(BigInteger.ZERO) ){
			return (long) 0;
		}else{
			Long average = totalCount.longValue();
			return average;
		}
		
	}
	
	
	@Override
	public Long getCountofInvoicedinReevidence(String visatype, String classification) {
		// TODO Auto-generated method stub
		Date date=new Date();
		int year = Calendar.getInstance().get(Calendar.YEAR);	
		System.out.println("year"+year);
		
		String type=visatype;
		String classi=classification;
		Session session=sessionFactory.openSession();
		//String sql="SELECT COUNT(*) FROM reevidence_info rev,applicant_info app,visa_info visa WHERE rev.status NOT IN('check')  AND visa.visa_type =:type AND app.old_record !=1  AND rev.applicant_id=app.id AND visa.classification =:classi AND rev.re_visaid=visa.id AND YEAR(rev.create_date) =:year";
		
		//String sql="SELECT COUNT(*) FROM reevidence_info rev JOIN visa_info visa ON rev.re_visaid=visa.id WHERE rev.status NOT IN('reevidence_check_eligibility')  AND visa.visa_type =:type AND visa.classification =:classi  AND  YEAR(rev.create_date) =:year ";

		String sql="SELECT COUNT(*) FROM reevidence_info rev WHERE rev.status NOT IN('reevidence_check_eligibility')  AND  YEAR(rev.create_date) =:year ";
		SQLQuery query=session.createSQLQuery(sql);
		//query.setParameter("type", type);
		//query.setParameter("classi", classi);
		query.setParameter("year", year);

		
		BigInteger totalCount = (BigInteger) query.setMaxResults(1).uniqueResult();
		System.out.println("TotalCountBy Type :"+totalCount);
		
		if(totalCount.equals(BigInteger.ZERO) ){
			return (long) 0;
		}else{
			Long average = totalCount.longValue();
			System.out.println("Average is :"+average);
			return average;
		}
		
	}

	@Override
	public Long countpagination() {
		// TODO Auto-generated method stub
		return (Long)sessionFactory.openSession()
				.createCriteria(RenewalInfo.class)
				.setProjection(Projections.rowCount())
				.uniqueResult();	}

	@Override
	public List<RenewalInfo> getRenewalSearchResult(String searchValue,
			String filterBy) {
		// TODO Auto-generated method stub
		System.out.println("RENEWAL FILTER BY"+filterBy);
		Session session = sessionFactory.getCurrentSession();
		String hql = "";
		if(filterBy.equals("visa_number")){                                                                                                                                                                                              
			hql = "SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.renewal,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,renewal.renewal_requestdate,renewal.officer_name,renewal.create_date,app.id,visa.duration_type,visa.issued_date,visa.expiry_date,renewal.visa_id FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE app.id=renewal.applicant_id AND renewal.status IS NOT NULL  AND renewal.passport_id = pass.id AND renewal.visa_id=visa.id AND visa."+filterBy+" like '"+searchValue+"%' ";  
		}else{
			hql = "SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.renewal,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,renewal.renewal_requestdate,renewal.officer_name,renewal.create_date,app.id,visa.duration_type,visa.issued_date,visa.expiry_date,renewal.visa_id FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE app.id=renewal.applicant_id AND renewal.status IS NOT NULL  AND renewal.passport_id = pass.id AND renewal.visa_id=visa.id AND pass."+filterBy+" like '"+searchValue+"%' ";
		}
		
		//String hql = "SELECT v.id from visa_renewals v JOIN passport_info p ON v.passport_id = p.id JOIN visa_info visa ON v.visa_id = visa.id WHERE p.sur_name = 'KUMAR'";
		SQLQuery query=session.createSQLQuery(hql);
	 	System.out.println("renewal list"+query.toString());
	 	query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
	 	return query.list();
		}

	@Override
	public List<ReevidenceInfo> getReevidenceSearchResult(String searchValue,
			String filterBy) {
		// TODO Auto-generated method stub
		Session session=sessionFactory.openSession();  /*SELECT DISTINCT  rev.id as rev_id,rev.status, pass.passport_num,pass.first_name,rev.reevidence_requestdate,rev.officer_name,app.id FROM  applicant_info app,reevidence_info rev  WHERE  rev.passport_id = pass.id AND rev.status IS NOT NULL */
		String sql2 = "";
		if(filterBy.equals("visa_number")){
			sql2="SELECT rev.id,rev.re_visaid as visaid,rev.re_passid as passid,pass.sur_name,pass.middle_name,pass.country_name,pass.first_name,pass.nationality,pass.passport_num,rev.reevidence_requestdate,rev.officer_name,rev.create_date,rev.status,rev.applicant_id,visa.visa_number,visa.renewal FROM reevidence_info rev,passport_info pass,visa_info visa WHERE rev.passport_id=pass.id AND visa.id=re_visaid AND visa."+filterBy+" like '"+searchValue.trim()+"%'";
		}else{
			sql2="SELECT rev.id,rev.re_visaid as visaid,rev.re_passid as passid,pass.sur_name,pass.middle_name,pass.country_name,pass.first_name,pass.nationality,pass.passport_num,rev.reevidence_requestdate,rev.officer_name,rev.create_date,rev.status,rev.applicant_id,visa.visa_number,visa.renewal FROM reevidence_info rev,passport_info pass,visa_info visa WHERE rev.passport_id=pass.id AND visa.id=re_visaid AND pass."+filterBy+" like '"+searchValue+"%' ";
		}
		  
		SQLQuery query=session.createSQLQuery(sql2);
		System.out.println("reveidence list"+query.toString());
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		return query.list();}

	@Override
	public boolean deleteReceipt(Long id) {
		// TODO Auto-generated method stub
		System.out.println("id in delete receipt:"+id);
		//return false;
		
			// TODO Auto-generated method stub
			boolean del = false;
			Session session = sessionFactory.getCurrentSession();
			
			String sql3="update payment_info set receipt= null where id =:id";
			
			SQLQuery query=session.createSQLQuery(sql3);
			query.setParameter("id",id);
			//query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
			int deleted = query.executeUpdate();
			
			if(deleted >= 1){
				del = true;
	
		}
		return del;
	}

	@Override
	public List<RenewalInfo> getRenewalInfos_byofficer_and_status(String status, String officer) {
		// TODO Auto-generated method stub
		System.out.println("inside staus daoimpl renewal both"+officer);
		/*	return (List<RenewalInfo>) sessionFactory.getCurrentSession().createCriteria(RenewalInfo.class,status).list();*/
			
		    String officer_name=officer;
			Session session=sessionFactory.openSession();
			
			  String sql4="SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.officer_name,renewal.renewal_requestdate,renewal.renewal_duration,app.id,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE  app.visa_id = visa.id AND app.id=renewal.applicant_id AND app.passport_id = pass.id AND renewal.officer_name= :officer_name AND renewal.status=:status ";
			  SQLQuery query=session.createSQLQuery(sql4);
			  query.setParameter("officer_name",officer_name);
			  query.setParameter("status",status);
			  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
			  System.out.println("result"+query.list());
			  return query.list();
	}

	@Override
	public Long countpagination_officer_and_status(String status, String Officer) {
		// TODO Auto-generated method stub
		return (Long)sessionFactory.openSession()
				.createCriteria(RenewalInfo.class)
				.add(Restrictions.eqOrIsNull("officer_name", Officer))
				.add(Restrictions.eq("status", status))
				.setProjection(Projections.rowCount())
				.uniqueResult();	

	}

	@Override
	public List<ReevidenceInfo> listofReevidence_by_officer_and_status(String officer, String status) {
		// TODO Auto-generated method stub
         String rstatus=status;
		 String officer_name=officer; 
		 System.out.println("inside staus daoimpl"+status);
		 Session session=sessionFactory.openSession();
		 // String sql3="SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,renewal.renewal_requestdate,renewal.renewal_duration,app.id,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE  app.visa_id = visa.id AND app.id=renewal.applicant_id AND app.passport_id = pass.id AND renewal.status= :status";
/*        WORKING*/   String sql2="SELECT rev.id,rev.create_date,rev.officer_name,pass.sur_name,pass.middle_name,pass.country_name,pass.first_name,pass.passport_num,rev.reevidence_requestdate ,rev.status,rev.applicant_id FROM reevidence_info rev,passport_info pass WHERE rev.passport_id=pass.id AND rev.status =:rstatus AND rev.officer_name=:officer_name";  
		  SQLQuery query=session.createSQLQuery(sql2);
		  query.setParameter("rstatus",rstatus);
		  query.setParameter("officer_name",officer_name);
		  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		  System.out.println("result"+query.list());
		  return query.list();
	}
	
	public Users getDirectorUser(Long dir_id){
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(Users.class);
		cr.add(Restrictions.eq("id", dir_id));
		Users user = (Users) cr.setMaxResults(1).uniqueResult();
		System.out.println("user name is :"+user.getName());
		return user;
	}

	
	@Override
	public boolean deletedoc(Long id) {
		// TODO Auto-generated method stub
		boolean del = false;
		Session session = sessionFactory.getCurrentSession();
		
		String sql3="DELETE from applicant_docs WHERE id=:id";
		
		SQLQuery query=session.createSQLQuery(sql3);
		query.setParameter("id",id);
		//query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		int deleted = query.executeUpdate();
		
		if(deleted >= 1){
			del = true;
		}
		return del;
		
		
	}

	@Override
	public List<RenewalInfo> getRenewalInProgress(Long visaid) {
		// TODO Auto-generated method stub
		System.out.println("visa id in DAOIMPL"+visaid);
		String status="Rejected";
		String status1="renewed";
		String status3="cancelled";
		Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(RenewalInfo.class);
		cr.add(Restrictions.ne("status", status));
		cr.add(Restrictions.ne("status", status1));
		cr.add(Restrictions.ne("status", status3));
		cr.add(Restrictions.eq("id", visaid));
		List<RenewalInfo> app=cr.list();
		System.out.println("applicant"+app.size());
		return app;
		
	}
}
	
	
	


	
	
	

