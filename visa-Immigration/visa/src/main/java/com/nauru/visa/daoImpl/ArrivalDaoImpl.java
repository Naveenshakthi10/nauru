package com.nauru.visa.daoImpl;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.hibernate.Criteria;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.AliasToEntityMapResultTransformer;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.nauru.visa.dao.ArrivalDao;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.ArrivalHelper;
import com.nauru.visa.models.BlacklIstedInfo;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.DeportedInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.OverStayedInfo;
import com.nauru.visa.models.PassengerInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.ScanInfo;
import com.nauru.visa.models.TravelBanInfo;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.models.inOut;

@Repository("arrivaldao")
public class ArrivalDaoImpl implements ArrivalDao {
	
	
	@Resource(name="sessionFactory")
    protected SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
           this.sessionFactory = sessionFactory;
    }
   
    protected Session getSession(){
           return sessionFactory.openSession();
    }

	@Override
	public boolean visa_required(String country_code) {
		// TODO Auto-generated method stub
		
		boolean is_required = true;
		System.out.println("Value from Dao is"+country_code);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CountryInfo.class);
		//cr.add(Restrictions.like("country", "%"+value+"%"));
		cr.add(Restrictions.eq("country_code", country_code));
		CountryInfo country = (CountryInfo) cr.uniqueResult();
		if(country.getIs_visarequired() == 0){
			is_required = false;
		}
		
		
		return is_required;
	}

	@Override
	public boolean isVisa_available(String passport_num) {
		// TODO Auto-generated method stub
		boolean is_blacklisted = false;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		cr.add(Restrictions.eq("passport_num", passport_num));
		List<PassportInfo> passport = cr.list();
		if(passport.get(passport.size()-1).getIs_blacklisted() == 1){
			is_blacklisted = true;
		}
		return is_blacklisted;
	}

	@Override
	public boolean isBlacklisted(String passport_num) {
		// TODO Auto-generated method stub
		System.out.println("Inside Black Listed");
		boolean is_blacklisted = false;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(BlacklIstedInfo.class);
		cr.add(Restrictions.eq("passport_num", passport_num));
		cr.add(Restrictions.eq("status", 0));
		//BlacklIstedInfo bkInfo = (BlacklIstedInfo) cr.list();
		List<BlacklIstedInfo> bk_list = cr.list();
		if(bk_list.size() > 0){
			is_blacklisted = true;
		}
		/*Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(BlacklIstedInfo.class);
		cr.add(Restrictions.eq("passport_num", passport_num));
		@SuppressWarnings("unchecked")
		List<PassportInfo> passport = cr.list();
		System.out.println(passport.size());
		
		//System.out.println("Passport Blacklisted is :"+passport.get(passport.size()-1).getIs_blacklisted());
		if(passport.size() > 0){
			if(passport.get(passport.size()-1).getIs_blacklisted() == 1){
				is_blacklisted = true;
			}
		}
		System.out.println("Blacklisted is :"+is_blacklisted);*/
		return is_blacklisted;
	}

	@Override
	public List<Map<String, Object>> getVisaDetails(String passport_num, String nationality) {
		// TODO Auto-generated method stub
		
		System.out.println("Inside Dao Impl");
		Session session = sessionFactory.getCurrentSession();
		//Criteria cr = session.createCriteria(PassportInfo.class);
		//return null;
		/*String SQL_QUERY =  "SELECT  * FROM"
							+"( SELECT VI.id, VI.category,VI.duration,AI.status as applicantstatus,"
							+"case when VC.id is null then '' else VC.status end as visacancelstatus,"
							+"case when VR.id is null then VI.expiry_date else VR.renewed_date  end as enddate,"
							+"case when VR.id is null then 'nil' else VR.status end as visarenewalstatus"
							+"FROM visa_info VI"
							+"inner join applicant_info AI on AI.visa_id=VI.id and AI.status='issued'"
							+"inner join passport_info PI on PI.id=AI.passport_id"
							+"left outer join visa_cancel VC on VC.visa_id=VI.id"
							+"left outer join visa_renewals VR on VR.visa_id=VI.id"
							+"where PI.passport_num=? and PI.nationality=?" 
									+") as sqlquery where visacancelstatus!='cancel' and enddate <=CURDATE() and (visarenewalstatus='renewed' or visarenewalstatus='nil')"
									+"ORDER BY id DESC" 
									+"LIMIT 1}";*/
//		
//		String SQL_QUERY =  "SELECT * FROM"
//								+" ( SELECT VI.id, VI.issued_date, VI.visa_type, VI.expiry_date, VI.visa_number, VI.is_expired,VI.is_cancelled,VI.is_entered, VI.category,VI.duration,AI.status as applicantstatus,"
//								+" case when VC.id is null then '' else VC.status end as visacancelstatus,"
//								+" case when VR.id is null then VI.expiry_date else VR.renewed_date  end as enddate,"
//								+" case when VR.id is null then 'nil' else VR.status end as visarenewalstatus"
//								+" FROM visa_info VI"
//								+" inner join applicant_info AI on AI.visa_id=VI.id and AI.status='issued'"
//								+" inner join passport_info PI on PI.id=AI.passport_id"
//								+" left outer join visa_cancel VC on VC.visa_id=VI.id"
//								+" left outer join visa_renewals VR.applicant_id =AI.id"
//								+" where PI.passport_num=? and PI.nationality=? "
//								+" ) as sqlquery "
//								+" ORDER BY id DESC" 
//								+" LIMIT 1";
		String SQL_QUERY="SELECT * FROM (SELECT VI.id, VI.issued_date, VI.visa_type, VI.expiry_date, VI.visa_number, VI.is_expired,VI.is_cancelled,VI.is_entered, VI.category,VI.duration,AI.status as applicantstatus," + 
				"								case when VC.id is null then '' else VC.status end as visacancelstatus," + 
				"						 case when VR.id is null then VI.expiry_date else VR.renewed_date  end as enddate," + 
				"								case when VR.id is null then 'nil' else VR.status end as visarenewalstatus" + 
				"								FROM visa_info VI \n" + 
				"								 inner join applicant_info AI on AI.visa_id=VI.id and AI.status='issued'" + 
				"								 inner join passport_info PI on PI.id=AI.passport_id" + 
				"								 left outer join visa_cancel VC on VC.visa_id=VI.id" + 
				"								 left outer join visa_renewals VR on VR.visa_id=VI.id where VI.is_expired = 0 AND PI.passport_num=? and PI.nationality=? " + 
				"                                  union" + 
				"                                  SELECT VI.id, VI.issued_date, VI.visa_type, VI.expiry_date, VI.visa_number, VI.is_expired,VI.is_cancelled,VI.is_entered, VI.category,VI.duration,AI.status as applicantstatus," + 
				"								case when VC.id is null then '' else VC.status end as visacancelstatus," + 
				"						        case when VR.id is null then VI.expiry_date else VR.renewed_date  end as enddate," + 
				"								case when VR.id is null then 'nil' else VR.status end as visarenewalstatus" + 
				"								FROM visa_info VI " + 
				"                                 left join visa_renewals VR on VR.visa_id=VI.id " +
				"								 inner join applicant_info AI on AI.id=VR.applicant_id  and AI.status='issued'" + 
				"								 inner join passport_info PI on PI.id=AI.passport_id" + 
				"								 left outer join visa_cancel VC on VC.visa_id=VI.id" + 
				"								 where VI.is_expired=0 AND  PI.passport_num=? and PI.nationality=? " + 
				"								  ) as sqlquery  " + 
				"								  ORDER BY expiry_date DESC  " + 
				"								  LIMIT 1";
		System.out.println(SQL_QUERY);
		//Query query = (Query) session.createQuery(SQL_QUERY);
		SQLQuery query = session.createSQLQuery(SQL_QUERY);
		query.setParameter(0,passport_num);
		query.setParameter(1,nationality);
		query.setParameter(2,passport_num);
		query.setParameter(3,nationality);
		query.setResultTransformer(AliasToEntityMapResultTransformer.INSTANCE);
		@SuppressWarnings("unchecked")
		List<Map<String,Object>> aliasToValueMapList= query.list();
		
		
		/*if(aliasToValueMapList.size() > 0){
			return aliasToValueMapList.get(0);
		}else{
			return null;
		}*/
		return aliasToValueMapList;
		
	}

	@Override
	public boolean eligibleOnArrival(String passport_num, String nationality) {
		// TODO Auto-generated method stub
		boolean found = false;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CountryInfo.class);
		cr.add(Restrictions.eq("country_code", nationality));
		CountryInfo country = (CountryInfo) cr.uniqueResult();
		if(country.getIs_arrival() == 1){
			found = true;
		}
		System.out.println("Retrun from Eligible is :"+found);
		return found;
	}

	@Override
	public PassportInfo getpassportDetails(String passport_num) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		//cr.add(Restrictions.eq("passport_num", passport_num)).uniqueResult();
		cr.add(Restrictions.eq("passport_num", passport_num));
		//PassportInfo passportInfo = (PassportInfo) cr.list();
		List<PassportInfo> passportInfo = cr.list();
		if(passportInfo.size() >= 1){
			return passportInfo.get(passportInfo.size() -1);
		}else{
			return null;
		}
		
	}

	@Override
	public Long SavePassportInfo(PassportInfo passport) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(passport);
		return passport.getId();
		
	}

	@Override
	public Long SavePassengerInfo(PassengerInfo passenger) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(passenger);
		return passenger.getId();
	}

	@Override
	public ArrayList<ArrivalHelper> getAllArrivals() {
		// TODO Auto-generated method stub
	
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassengerInfo.class);
		cr.add(Restrictions.ne("status","inprogress"));
		List<PassengerInfo> passenger = cr.list();
		
		
		//for
		ArrayList<ArrivalHelper> listarrivals = new ArrayList<ArrivalHelper>();
		if(!passenger.isEmpty()){
			
			for (PassengerInfo passengerInfo : passenger) {
				System.out.println("Passport Id is :"+passengerInfo.getPassport_id());
				String mivalue="";
				PassportInfo passport = (PassportInfo) sessionFactory.getCurrentSession().get(PassportInfo.class, passengerInfo.getPassport_id());
				ArrivalHelper helper = new ArrivalHelper();
				mivalue=passport.getMiddle_name();
				if(null== mivalue)
				{
					mivalue="";
				}
				else
				{
					mivalue=passport.getMiddle_name();
				}
				System.out.println("middle name:"+mivalue);
				helper.setId(passengerInfo.getId());
				//helper.setName(passport.getSur_name() +" " +passport.getFirst_name()+ " "+passport.getMiddle_name());
				helper.setName(passport.getSur_name() +" " +passport.getFirst_name()+ " "+mivalue);
				helper.setNationality(passport.getNationality());
				helper.setPassport_num(passport.getPassport_num());
				helper.setStatus(passengerInfo.getStatus());
				helper.setType(passengerInfo.getType());
				helper.setFlight_num(passengerInfo.getFlight_num());
				helper.setDelete_id(passengerInfo.getDelete_id());
				helper.setDocumentupload(passengerInfo.getDocumentupload());
				DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			    Date date = null;
				try {
					date = dateFormat.parse(passengerInfo.getCreated_date());
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			   
				helper.setCreated_date(date);
				listarrivals.add(helper);
			
		}
		
		}
		
		
		
		
		return listarrivals;
	}

	@Override
	public Long saveScanInfo(ScanInfo scan) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(scan);
		return scan.getId();
	}

	@Override
	public ScanInfo getLastInserted() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		ScanInfo result = (ScanInfo) session.createQuery("from ScanInfo ORDER BY id DESC")
                .setMaxResults(1)
                .uniqueResult();
		if(result!=null)
		{
		if(result.getIs_processed() == 0){
			result.setIs_processed(1);
			return result;
		}else{
			return null;
		}
		}
		else
		{
			return null;
		}
		
		
	}

	@Override
	public PassengerInfo getPassenger(Long id) {
		// TODO Auto-generated method stub
		PassengerInfo passenger = (PassengerInfo) sessionFactory.getCurrentSession().get(PassengerInfo.class, id);
		return passenger;
	}

	@Override
	public Long updatePassenger(PassengerInfo passenger) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().saveOrUpdate(passenger);
		return passenger.getId();
	}

	@Override
	public boolean pollDB() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		ScanInfo result = (ScanInfo) session.createQuery("from ScanInfo ORDER BY id DESC")
                .setMaxResults(1)
                .uniqueResult();
		if(result.getIs_processed() == 0){
			return true;
		}else{
			return false;
		}
		
	}
	
	public void updateScanInfo(ScanInfo scan){
		sessionFactory.getCurrentSession().update(scan);
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<ArrivalHelper> getbyStatus(@RequestParam(value="status")String Status) {
		// TODO Auto-generated method stub
		
		return (List<ArrivalHelper>) sessionFactory.getCurrentSession().createCriteria(ArrivalHelper.class,Status).list();
		
	}

	@Override
	public PassportInfo getPassportrow(Long id) {
		// TODO Auto-generated method stub
		PassportInfo passport = (PassportInfo) sessionFactory.getCurrentSession().get(PassportInfo.class, id);
		return passport;
	}

	@Override
	public VisaInfo getVisaByID(Long id) {
		// TODO Auto-generated method stub
		VisaInfo visa = (VisaInfo) sessionFactory.getCurrentSession().get(VisaInfo.class, id);
		return visa;
	}

	@Override
	public Long getLastVisaNumber() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		ApplicantInfo result = (ApplicantInfo) session.createQuery("from ApplicantInfo ORDER BY id DESC")
                .setMaxResults(1)
                .uniqueResult();
		return result.getId();
	}

	@Override
	public ArrayList<ArrivalHelper> getAllArrivalsbydate( Date d1, Date d2,String fn)  { 
		// TODO Auto-generated method stub
		/*
		
		String startDate="07-01-2017";
		String startDate1="07-08-2017";*/
		   SimpleDateFormat sdf1 = new SimpleDateFormat("MM-dd-yyyy");
		  
		
			  
		   Date sqlDate11 = new Date();
		   Date d=new Date();
		   
		 
		    Date da1 =d1;
			Date da2 =d2;
			String flightno=fn;
			System.out.println("DAte in renewal:"+da1);
			System.out.println("DAte in renewal:"+da2);
            System.out.println("Flight no in renewal"+fn); 
			
            
			
		   Session session = sessionFactory.getCurrentSession();  
		   String sql="select inp.status,inp.create_date,inp.flight_num,inp.checking_officer,inp.type,pass.first_name,pass.middle_name,pass.sur_name,pass.nationality ,pass.passport_num from in_passengers inp,passport_info pass WHERE inp.passport_id=pass.id AND inp.create_date  BETWEEN :d1 AND :d2 AND inp.flight_num ='"+fn+"'";
		   SQLQuery query=session.createSQLQuery(sql);
		 	 System.out.println("renewal list"+query.toString());
		 	 query.setParameter("d1",da1);
		 	 query.setParameter("d2",da2);
		 	// query.setParameter("fn",flightno.trim().toLowerCase());
		 	  System.out.println("RESULT"+query.toString());
		 	  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		 	  return (ArrayList<ArrivalHelper>) query.list();
		   
		   
		   
	}	
	
	@Override
	public Long getCategoryID(String visatype, String category) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaTypeInfo.class);
		//cr.add(Restrictions.eq("passport_num", passport_num)).uniqueResult();
		cr.add(Restrictions.eq("visa_type", visatype)).add(Restrictions.eq("category", category));
		//cr.add(Restrictions.eq("category", category));
		VisaTypeInfo vt = (VisaTypeInfo) cr.uniqueResult();
		if(vt != null){
			return vt.getId();
		}else{
			return null;
		}
		
		
	}

	@Override
	public ArrayList<ArrivalHelper> getAllArrivalsbydate(Date d1, Date d2) {
		// TODO Auto-generated method stub
		   Date da1 =d1;
					Date da2 =d2;
					
					System.out.println("DAte in renewal:"+da1);
					System.out.println("DAte in renewal:"+da2);
		          
					System.out.println("INSIDE TWO PARAM");
					
				   Session session = sessionFactory.getCurrentSession();  
				   String sql="select inp.status,inp.flight_num,inp.create_date,inp.checking_officer,inp.type,pass.first_name,pass.middle_name,pass.sur_name,pass.nationality ,pass.passport_num from in_passengers inp,passport_info pass WHERE inp.passport_id=pass.id AND inp.create_date >= :d1 AND inp.create_date <= :d2 ";
				   SQLQuery query=session.createSQLQuery(sql);
				 	  System.out.println("renewal list"+query.toString());
				 	 query.setParameter("d1",da1);
				 	 query.setParameter("d2",da2);
				 	
				 	  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
				 	  return (ArrayList<ArrivalHelper>) query.list();
				   
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Flight_info> getallFlights() {
		// TODO Auto-generated method stub
		return (List<Flight_info>) sessionFactory.getCurrentSession().createCriteria(Flight_info.class).list();
	}

	@Override
	public ArrayList<ArrivalHelper> getAllArrivalsbydateFlight(String flightno) {
		// TODO Auto-generated method stub
		System.out.println("INSIDE FLIGHT ONLY");
		
		Date da1=new Date();
		java.sql.Date date = new java.sql.Date(Calendar.getInstance().getTime().getTime());		
		System.out.println("DATE IN FLIGHT"+date);
		
		   Session session = sessionFactory.getCurrentSession();  
		   String sql="select inp.status,inp.create_date,inp.flight_num,inp.checking_officer,inp.type,pass.first_name,pass.middle_name,pass.sur_name,pass.nationality ,pass.passport_num from in_passengers inp,passport_info pass WHERE inp.passport_id=pass.id AND inp.create_date like '"+date+"%' AND inp.flight_num ='"+flightno+"' ";
		   SQLQuery query=session.createSQLQuery(sql);
		 	  System.out.println("renewal list"+query.toString());
		 	// query.setParameter("d1",da1);
		 	// query.setParameter("d2",da2);
		 	
		 	  query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		 	  return (ArrayList<ArrivalHelper>) query.list();
	}

	@Override
	public Flight_info getFlightType(String flight_num) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(Flight_info.class);
		cr.add(Restrictions.eq("flight_no", flight_num));
		Flight_info flight = (Flight_info) cr.setMaxResults(1).uniqueResult();
		return flight;
	}

	@Override
	public boolean isDeported(String passport_num, String nationality) {
		// TODO Auto-generated method stub

				System.out.println("Inside Black Listed");
				boolean is_deported = false;
				Session session = sessionFactory.getCurrentSession();
				Criteria cr = session.createCriteria(DeportedInfo.class);
				cr.add(Restrictions.eq("passport_num", passport_num));
				cr.add(Restrictions.eq("status", 0));
				//BlacklIstedInfo bkInfo = (BlacklIstedInfo) cr.list();
				//List<BlacklIstedInfo> bk_list = cr.list();
				List<DeportedInfo> dp_list = cr.list();
				System.out.println("Size of Deported Model :"+dp_list.size());
				if(dp_list.size() > 0){
					is_deported = true;
				}
		
		return is_deported ;
		
	}

	@Override
	public boolean isTravelban(String passport_num, String nationality) {
		// TODO Auto-generated method stub
		System.out.println("Inside Black Listed");
		boolean is_travelban = false;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(TravelBanInfo.class);
		cr.add(Restrictions.eq("passport_num", passport_num));
		cr.add(Restrictions.eq("status", 0));
		//BlacklIstedInfo bkInfo = (BlacklIstedInfo) cr.list();
		//List<BlacklIstedInfo> bk_list = cr.list();
		List<TravelBanInfo> tl_list = cr.list();
		if(tl_list.size() > 0){
			is_travelban = true;
		}

			return is_travelban ;
	}
	
	
	//inout passenegers

    @Override
    public Long SaveinOutPassengers(inOut inout) {
        // TODO Auto-generated method stub
        Session session = sessionFactory.getCurrentSession();
        session.save(inout);
        return inout.getId();
    }

    @Override
    public Long updateinOutPassengers(inOut inout) {
        // TODO Auto-generated method stub
        Session session = sessionFactory.getCurrentSession();
        session.update(inout);
        return inout.getId();
        }

    @Override
    public inOut getinOutByID(Long id) {
        // TODO Auto-generated method stub
        inOut inout = (inOut) sessionFactory.getCurrentSession().get(inOut.class, id);
        return inout;

    }

    @Override
    public inOut getinOutBypassportID(Long id) {
        // TODO Auto-generated method stub
     Session session= sessionFactory.getCurrentSession();
    Criteria cr=session.createCriteria(inOut.class);
    cr.add(Restrictions.eq("passport_id", id));
    cr.add(Restrictions.eq("status", 0));
    inOut inout= (inOut) cr.setMaxResults(1).uniqueResult();
    return  (inOut) inout;
    }

    @Override
    public inOut getAllinOut() {
        // TODO Auto-generated method stub
        inOut inout = (inOut) sessionFactory.getCurrentSession().get(inOut.class, null);
        return inout;
    }

	@Override
	public VisaInfo getVisaByNumber(String  visa_number) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaInfo.class);
		cr.add(Restrictions.eq("visa_number", visa_number));
		VisaInfo visa = (VisaInfo) cr.setMaxResults(1).uniqueResult();
		return visa;
	}

	@Override
	public int getOverstayedStatus(Long pass_id, Long visa_id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(OverStayedInfo.class);
		cr.add(Restrictions.eq("passport_id", pass_id));
		cr.add(Restrictions.eq("visa_id", visa_id));
		OverStayedInfo overstayed = (OverStayedInfo) cr.uniqueResult();
		if(overstayed == null){
			return 0;
		}else{
			return overstayed.getStatus();
		}
		
	}

	@Override
	public boolean blacklistedConditions(String firstname, String surname,
			String dob) {
		// TODO Auto-generated method stub
		System.out.println("Dob is :"+dob);
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
		Date pdate = null;
		try {
			pdate = formatter.parse(dob);
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		boolean find = false;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(BlacklIstedInfo.class);
		cr.add(Restrictions.eq("surname", surname.toString()));
		cr.add(Restrictions.eq("firstName", firstname.toString()));
		cr.add(Restrictions.eq("dob", pdate));
		cr.add(Restrictions.eq("status", 0));
		BlacklIstedInfo bk = (BlacklIstedInfo) cr.uniqueResult();
		if(bk != null){
			find = true;
		}
		return find;
	}

	@Override
	public List<ArrivalHelper> getArrivalSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		Long id = (long) 0;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassengerInfo.class);
		cr.add(Restrictions.ne("status", "inprogress"));
		List<PassengerInfo> passenger = cr.list();
		// for
		System.out.println("filter by " + filterBy);

		if ("passport_num".equals(filterBy)) {
			id = (Long) sessionFactory.openSession().createCriteria(PassportInfo.class)
					.add(Restrictions.eq("passport_num", searchValue)).setProjection(Projections.property("id"))
					.uniqueResult();
			System.out.println("PASSPORT ID" + id);

			Session session1 = sessionFactory.getCurrentSession();
			Criteria cr1 = session1.createCriteria(PassengerInfo.class);
			cr1.add(Restrictions.eq("passport_id", id));

			List<PassengerInfo> passe = cr1.list();
			Collections.reverse(passe);

			ArrayList<ArrivalHelper> listarrivals = new ArrayList<ArrivalHelper>();
			if (!passe.isEmpty()) {

				for (PassengerInfo passengerInfo : passe) {

					System.out.println("Passport Id is :" + passengerInfo.getPassport_id());
					PassportInfo passport = (PassportInfo) sessionFactory.getCurrentSession()
							// .add(Restrictions.like("passport."+filterBy,searchValue.toLowerCase()+"%"));
							.get(PassportInfo.class, id);
					ArrivalHelper helper = new ArrivalHelper();
					helper.setId(passengerInfo.getId());
					helper.setName(
							passport.getSur_name() + " " + passport.getFirst_name() + " " + passport.getMiddle_name());
					helper.setNationality(passport.getNationality());
					helper.setPassport_num(passport.getPassport_num());
					helper.setStatus(passengerInfo.getStatus());
					helper.setType(passengerInfo.getType());
					helper.setFlight_num(passengerInfo.getFlight_num());
					DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					Date date = null;
					try {
						date = dateFormat.parse(passengerInfo.getCreated_date());
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

					helper.setCreated_date(date);
					listarrivals.add(helper);

				}

			}

			return listarrivals;
		}
		if ("first_name".equals(filterBy)) {
			String sql = "SELECT p.id, CONCAT(pp.sur_name, ' ', pp.first_name, ' ', pp.middle_name)AS name, pp.nationality, pp.passport_num, p.status, p.type, p.flight_num, p.create_date AS created_date FROM passport_info pp"
					+ " INNER JOIN in_passengers p ON pp.id = p.passport_id " + "WHERE pp.first_name = " + '"'
					+ searchValue + '"';

			SQLQuery query = session.createSQLQuery(sql);
			query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);

			System.out.println(sql.toString());
			return (ArrayList<ArrivalHelper>) query.list();
		}

		if ("sur_name".equals(filterBy)) {
			String sql = "SELECT p.id, CONCAT(pp.sur_name, ' ', pp.first_name, ' ', pp.middle_name)AS name, pp.nationality, pp.passport_num, p.status, p.type, p.flight_num, p.create_date AS created_date FROM passport_info pp"
					+ " INNER JOIN in_passengers p ON pp.id = p.passport_id " + "WHERE pp.sur_name = " + '"'
					+ searchValue + '"';

			SQLQuery query = session.createSQLQuery(sql);
			query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);

			System.out.println(sql.toString());
			return (ArrayList<ArrivalHelper>) query.list();

		}
		return null;

	}

	@Override
	public Long updateVisaInfo(VisaInfo visa) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
        session.update(visa);
        return visa.getId();
	}

	@Override
	public Long RemovePassenger(Long id) {
		// TODO Auto-generated method stub
		
		 Session session = sessionFactory.openSession();
		 PassengerInfo pass = (PassengerInfo) session.load(PassengerInfo.class, id);
		 pass.setDelete_id(1);
		 session.flush();
		 Serializable ids = session.getIdentifier(pass);  
		 session.close();  
		 return (Long) ids;
	}

	@Override
	public CountryInfo getCountyByCode(String code) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CountryInfo.class);
		cr.add(Restrictions.eq("country_code", code));
		CountryInfo conty = (CountryInfo) cr.setMaxResults(1).uniqueResult();
		return conty;
	}

	@Override
	public List<Map<String, Object>> getreNewVisaDetails(String passport_num, String nationality) {
		// TODO Auto-generated method stub
		return null;
	}



}
