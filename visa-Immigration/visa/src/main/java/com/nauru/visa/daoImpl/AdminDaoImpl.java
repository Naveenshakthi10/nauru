package com.nauru.visa.daoImpl;

import java.io.Serializable;
import java.util.List;

import javax.annotation.Resource;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import com.nauru.visa.dao.AdminDao;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.BlacklIstedInfo;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.DeportedInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.OverStayedInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.Sponsorinfo;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.TravelBanInfo;
import com.nauru.visa.models.UserToken;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;

public class AdminDaoImpl implements AdminDao {
	
	@Resource(name="sessionFactory")
    protected SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
           this.sessionFactory = sessionFactory;
    }
   
    protected Session getSession(){
           return sessionFactory.openSession();
    }

	@SuppressWarnings("unchecked")
	@Override
	public List<Users> getAllUsers() {
		// TODO Auto-generated method stub
		return (List<Users>) sessionFactory.getCurrentSession().createCriteria(Users.class).addOrder(Order.desc("id")).list();
	}

	@Override
	public Long saveBlackListed(BlacklIstedInfo blacklistedInfo) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(blacklistedInfo);
		Boolean upPassportTable = updateBLPassport(blacklistedInfo.getPassport_num());
		System.out.println("UPdated Passport Table is :"+upPassportTable);
		return (long) blacklistedInfo.getId();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<BlacklIstedInfo> getAllBlacklisted() {
		// TODO Auto-generated method stub
		return (List<BlacklIstedInfo>) sessionFactory.getCurrentSession().createCriteria(BlacklIstedInfo.class).list();
	}

	@Override
	public BlacklIstedInfo getBlacklistedbyID(Long id) {
		// TODO Auto-generated method stub
		System.out.println("BlackListed Id is :"+id);
		BlacklIstedInfo bk_info = (BlacklIstedInfo) sessionFactory.getCurrentSession().get(BlacklIstedInfo.class, id);
		return bk_info;
	}

	@Override
	public Users getUser(Long id) {
		// TODO Auto-generated method stub
		System.out.println("BlackListed Id is :"+id);
		Users user = (Users) sessionFactory.getCurrentSession().get(Users.class, id);
		return user;
	}

	@Override
	public Long updateUser(Users User) {
		// TODO Auto-generated method stub
		System.out.println("New user Password is:"+User.getPassword());

		//set all issue director to 0
		if(User.getIssue_director() == 1){
			String sql_query = "update Users set issue_director=0";
			sessionFactory.getCurrentSession().createQuery(sql_query).executeUpdate();
		}
		sessionFactory.getCurrentSession().update(User);
		return User.getId();
	}

	@Override
	public Long deleteUser(Long id) {
		// TODO Auto-generated method stub
		 Session session = sessionFactory.openSession();
		 Users user = (Users) session.load(Users.class, id);
		 System.out.println("User Id is :"+user.getId());
		 session.delete(user);
		 session.flush();
		 Serializable ids = session.getIdentifier(user);  
		  session.close();  
		  return (Long) ids; 
	}

	@Override
	public Long deleteBlacklisted(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		 BlacklIstedInfo bk_listed = (BlacklIstedInfo) session.load(BlacklIstedInfo.class, id);
		 session.delete(bk_listed);
		 session.flush();
		 Serializable ids = session.getIdentifier(bk_listed);  
		  session.close();  
		  return (Long) ids;
	}

	@Override
	public Long saveVisaTypes(VisaTypeInfo visatype) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(visatype);
		return (long) visatype.getId();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<VisaTypeInfo> getAllVisaTypes() {
		// TODO Auto-generated method stub
		return (List<VisaTypeInfo>) sessionFactory.getCurrentSession().createCriteria(VisaTypeInfo.class).list();
	}

	@Override
	public VisaTypeInfo getVisaType(Long id) {
		// TODO Auto-generated method stub
		System.out.println("BlackListed Id is :"+id);
		VisaTypeInfo visa_type = (VisaTypeInfo) sessionFactory.getCurrentSession().get(VisaTypeInfo.class, id);
		return visa_type;
	}

	@Override
	public Long updateVisaType(VisaTypeInfo visatype) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(visatype);
		return visatype.getId();
	}

	@Override
	public Long deleteVisaType(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		 VisaTypeInfo vk_info = (VisaTypeInfo) session.load(VisaTypeInfo.class, id);
		 session.delete(vk_info);
		 session.flush();
		 Serializable ids = session.getIdentifier(vk_info);  
		  session.close();  
		  return (Long) ids;
	}

	@Override
	public List<PassportInfo> getPassportList(String value) {
		// TODO Auto-generated method stub
		System.out.println("Value from Dao is"+value);
		Session session = sessionFactory.getCurrentSession();
		String Query = "from PassportInfo WHERE passport_num like '"+value+"%' GROUP BY passport_num";
		Query query = session.createQuery(Query);
		/*Criteria cr = session.createCriteria(PassportInfo.class)
				.add(Restrictions.like("passport_num",value+"%")); 
				//.setProjection(Projections.distinct(Projections.property("passport_num")));
				
		cr.add(Restrictions.like("passport_num",value+"%"));
		cr.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);*/
		@SuppressWarnings("unchecked")
		List<PassportInfo> passport_list = query.list();
		return passport_list;
	}
	
	//Helper method
	public boolean updateBLPassport(String Passport_num){
		boolean updated = false;
		Session session = sessionFactory.openSession();

		String hqlUpdate = "update passport_info c set c.is_blacklisted = ? where c.passport_num = ?";
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		Query.setParameter(0, 1);
		Query.setParameter(1, Passport_num);
		int updatedEntities = Query.executeUpdate();
		if(updatedEntities != 0 ){
	
			updated = true;
		}
		return updated;
	
	}

	@Override
	public Users getUserByEmail(String email) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(Users.class);
		cr.add(Restrictions.eq("email", email));
		Users user = (Users) cr.uniqueResult();
		return user;
	}

	@Override
	public Long saveUserToken(UserToken usertk) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(usertk);
		return (long) usertk.getId();
	}

	@Override
	public Long updateUserToken(UserToken usertk) {
		// TODO Auto-generated method stub
		System.out.println("New user Password is:"+usertk.getUser_token());
		sessionFactory.getCurrentSession().update(usertk);
		return usertk.getId();
	}

	@Override
	public UserToken getutByToken(String usertoken) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(UserToken.class);
		cr.add(Restrictions.eq("user_token", usertoken));
		UserToken ut = (UserToken) cr.uniqueResult();
		return ut;
	}

	@Override
	public boolean updateUserPassword(String password, Long user_id) {
		// TODO Auto-generated method stub
		boolean updated = false;
		Session session = sessionFactory.openSession();

		String hqlUpdate = "update users c set c.password = ? where c.id = ?";
		// or String hqlUpdate = "update Customer set name = :newName where name = :oldName";
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		Query.setParameter(0, password);
		Query.setParameter(1, user_id);
		int updatedEntities = Query.executeUpdate();
	
		if(updatedEntities != 0 ){
			updated = true;
		}
		return updated;
	
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<CountryInfo> getallCountries() {
		// TODO Auto-generated method stub
		return (List<CountryInfo>) sessionFactory.getCurrentSession().createCriteria(CountryInfo.class).list();
	}

	@Override
	public CountryInfo getCountry(Long id) {
		// TODO Auto-generated method stub
		CountryInfo country = (CountryInfo) sessionFactory.getCurrentSession().get(CountryInfo.class, id);
		return country;
	}

	@Override
	public Long saveCountry(CountryInfo country) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().save(country);
		return country.getId();
	}

	@Override
	public Long updateCountry(CountryInfo country) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(country);
		return country.getId();
	}
	
	
	//template
	
	@Override
	public Long saveTemplate(TemplatesInfo template) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().save(template);
		return template.getId();
	}

	@Override
	public TemplatesInfo getTemplate(Long id) {
		// TODO Auto-generated method stub
		TemplatesInfo templateinfo = (TemplatesInfo) sessionFactory.getCurrentSession().get(TemplatesInfo.class, id);
		return templateinfo;
	}

	@Override
	public Long updateTemplate(TemplatesInfo templateinfo) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(templateinfo);
		return templateinfo.getId();
	}

	@Override
	public TemplatesInfo getTemplatebyName(String template_name) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(TemplatesInfo.class);
		cr.add(Restrictions.eq("template_name", template_name));
		TemplatesInfo ut = (TemplatesInfo) cr.uniqueResult();
		return ut;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Flight_info> getallFlights() {
		// TODO Auto-generated method stub
		return (List<Flight_info>) sessionFactory.getCurrentSession().createCriteria(Flight_info.class).list();
	}

	@Override
	public Long saveFlightInfo(Flight_info flight_info) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(flight_info);
		return (long) flight_info.getId();
	}

	@Override
	public Flight_info getFlight(Long id) {
		// TODO Auto-generated method stub
		Flight_info flightInfo = (Flight_info) sessionFactory.getCurrentSession().get(Flight_info.class, id);
		return flightInfo;
	}

	@Override
	public Long updateFlightInfo(Flight_info flight) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(flight);
		return flight.getId();
	}

	@Override
	public Long deleteFlight(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		 Flight_info f_info = (Flight_info) session.load(Flight_info.class, id);
		 session.delete(f_info);
		 session.flush();
		 Serializable ids = session.getIdentifier(f_info);  
		  session.close();  
		  return (Long) ids;
	}

	@Override
	public Long saveSponsor(Sponsorinfo sponsorinfo) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(sponsorinfo);
		return (long) sponsorinfo.getId();	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<Sponsorinfo> getallSponsor() {
		// TODO Auto-generated method stub
		return (List<Sponsorinfo>) sessionFactory.getCurrentSession().createCriteria(Sponsorinfo.class).list();
	}

	@Override
	public Sponsorinfo getSponsor(Long id) {
		// TODO Auto-generated method stub
		Sponsorinfo sponsorinfo = (Sponsorinfo) sessionFactory.getCurrentSession().get(Sponsorinfo.class, id);
		return sponsorinfo;	
		}

	@Override
	public Long updateSponsorInfo(Sponsorinfo sponsor) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(sponsor);
		return sponsor.getId();	}

	@Override
	public Long deleteSponsor(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		 Sponsorinfo sponsor = (Sponsorinfo) session.load(Sponsorinfo.class, id);
		 session.delete(sponsor);
		 session.flush();
		 Serializable ids = session.getIdentifier(sponsor);  
		  session.close();  
		  return (Long) ids;
	}

	@Override
	public BlacklIstedInfo getbyPassportnum(String passport_num) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(BlacklIstedInfo.class);
		cr.add(Restrictions.eq("passport_num", passport_num));
		BlacklIstedInfo bt = (BlacklIstedInfo) cr.setMaxResults(1).uniqueResult();
		return bt;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<TemplatesInfo> getAllTemplates(String template_type) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(TemplatesInfo.class);
		cr.add(Restrictions.eq("type", template_type));
		List<TemplatesInfo> ut = cr.list();
		return ut;
	}

	@Override
	public TemplatesInfo getTembynameandtype(String template_name, String template_type) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(TemplatesInfo.class);
		//cr.add(Restrictions.disjunction().(Restrictions.eq("type", template_type), Restrictions.eq("template_name", template_name)));
		cr.add(Restrictions.eq("type", template_type));
		cr.add(Restrictions.eq("template_name", template_name));
		TemplatesInfo tmplinfo = (TemplatesInfo) cr.setMaxResults(1).uniqueResult();
		return tmplinfo;
	}

	@Override
	public CountryInfo getCountryCodebyName(String country_name) {
		// TODO Auto-generated method stub
		System.out.println("country code"+country_name);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CountryInfo.class);
		cr.add(Restrictions.like("country",country_name.toLowerCase()+"%"));
		CountryInfo country = (CountryInfo) cr.setMaxResults(1).uniqueResult();
		return country;
	}

	@Override
	public List<TemplatesInfo> getTemplatebyType(String type) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(TemplatesInfo.class);
		cr.add(Restrictions.eq("type", type));
		List<TemplatesInfo> tmplinfo = cr.list();
		return tmplinfo;
	}


	
	@Override
	public Long getCategoryName(String visa_type, String classification,
			String category) {
		// TODO Auto-generated method stub
		System.out.println("Visa type is :"+visa_type);
		System.out.println("Classification is :"+classification);
		System.out.println("Category is :"+category);
		
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaTypeInfo.class);
		cr.add(Restrictions.like("visa_type",visa_type.toLowerCase()+"%"));
		cr.add(Restrictions.like("category",category.toLowerCase()+"%"));
		cr.add(Restrictions.like("classification",classification.toLowerCase()+"%"));
		VisaTypeInfo vt = (VisaTypeInfo) cr.setMaxResults(1).uniqueResult();
		if(vt != null){
			return vt.getId();
		}else{
			return null;
		}
		
	}

	@Override
	public Long getAppIdbyVisaNum(String visaString) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaInfo.class);
		cr.add(Restrictions.eq("visa_number", visaString));
		VisaInfo vsinfo = (VisaInfo) cr.setMaxResults(1).uniqueResult();
		if(vsinfo != null){
			Criteria cr1 = session.createCriteria(ApplicantInfo.class);
			cr1.add(Restrictions.eq("visa_id", vsinfo));
			ApplicantInfo app = (ApplicantInfo) cr1.setMaxResults(1).uniqueResult();
			if(app != null){
				return app.getId();
			}else{
				return null;
			}
		}else{
			return null;
		}
	}

	@Override
	public PassportInfo getPassportbyNum(String value) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		cr.add(Restrictions.eq("passport_num", value));
		PassportInfo passport =  (PassportInfo) cr.setMaxResults(1).uniqueResult();
		return passport;
	}

	@Override
	public Long saveDeported(DeportedInfo deported) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(deported);
		//Boolean upPassportTable = updateBLPassport(deported.getPassport_num());
		//System.out.println("UPdated Passport Table is :"+upPassportTable);
		return (long) deported.getId();	}

	@Override
	public List<DeportedInfo> getAllDeported() {
		// TODO Auto-generated method stub
		return (List<DeportedInfo>) sessionFactory.getCurrentSession().createCriteria(DeportedInfo.class).list();

	}

	@Override
	public Long saveTravelBanned(TravelBanInfo travel) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		session.save(travel);
		//Boolean upPassportTable = updateBLPassport(deported.getPassport_num());
		//System.out.println("UPdated Passport Table is :"+upPassportTable);
		return (long) travel.getId();	
	}

	@Override
	public List<TravelBanInfo> getAllTravelBanned() {
		// TODO Auto-generated method stub
		return (List<TravelBanInfo>) sessionFactory.getCurrentSession().createCriteria(TravelBanInfo.class).list();
	}

	@Override
	public DeportedInfo getDeportById(Long id) {
		// TODO Auto-generated method stub
		System.out.println("deport id in daoimpl"+id);
		DeportedInfo deportinfo=(DeportedInfo) sessionFactory.getCurrentSession().get(DeportedInfo.class, id);
		
		return deportinfo;
	}

	@Override
	public TravelBanInfo getTravelBanById(Long id) {
		// TODO Auto-generated method stub
		System.out.println("travelban id in daoimpl"+id);

		TravelBanInfo travelbaninfo=(TravelBanInfo) sessionFactory.getCurrentSession().get(TravelBanInfo.class, id);
		return travelbaninfo;
	}

	@Override
	public Long updateBlacklisted(BlacklIstedInfo blacklistedinfo) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(blacklistedinfo);
		return blacklistedinfo.getId();
	}

	@Override
	public Long updateDeported(DeportedInfo deportinfo) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(deportinfo);
		return deportinfo.getId();
	}

	@Override
	public Long updateTravelbaned(TravelBanInfo travelbaninfo) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(travelbaninfo);
		return travelbaninfo.getId();
	}

	@Override
	public boolean isCountryNameExists(String country_name) {
		// TODO Auto-generated method stub
		boolean country=false;
		Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(CountryInfo.class);
		cr.add(Restrictions.eq("country", country_name));
		List<CountryInfo> con=cr.list();
		if(con.size()>0){
			country=true;
		}
		return country;
	}

	@Override
	public boolean isCountryCodeExists(String country_code) {
		// TODO Auto-generated method stub
		boolean con_code=false;
		Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(CountryInfo.class);
		cr.add(Restrictions.eq("country_code", country_code));
		List<CountryInfo> con=cr.list();
		if(con.size()>0){
			con_code=true;
		}
		return con_code;
	}

	@Override
	public List<CountryInfo> CountryFilter(String value) {
		// TODO Auto-generated method stub
		Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(CountryInfo.class);
		cr.add(Restrictions.like("country",value.toLowerCase()+"%"));
		List<CountryInfo> con=cr.list();
		return con;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OverStayedInfo> getAllOverstayed() {
		// TODO Auto-generated method stub
		return (List<OverStayedInfo>) sessionFactory.getCurrentSession().createCriteria(OverStayedInfo.class).list();
	}

	@Override
	public OverStayedInfo getOverstayed(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(OverStayedInfo.class);
		cr.add(Restrictions.eq("id", id));
		OverStayedInfo ot = (OverStayedInfo) cr.setMaxResults(1).uniqueResult();
		return ot;
	}

	@Override
	public PassportInfo getPassport(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		cr.add(Restrictions.eq("id", id));
		PassportInfo passport = (PassportInfo) cr.setMaxResults(1).uniqueResult();
		return passport;
	}

	@Override
	public VisaInfo getVisaInfo(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaInfo.class);
		cr.add(Restrictions.eq("id", id));
		VisaInfo visa = (VisaInfo) cr.setMaxResults(1).uniqueResult();
		return visa;
	}

	@Override
	public Long updateOverstayed(OverStayedInfo overstayed) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(overstayed);
		return overstayed.getId();
	}

	@Override
	public Long saveOverstayed(OverStayedInfo overstayed) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().save(overstayed);
		return overstayed.getId();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OverStayedInfo> list(Integer offset, Integer maxResults) {
		// TODO Auto-generated method stub
		return sessionFactory.openSession()
				.createCriteria(OverStayedInfo.class).addOrder(Order.desc("id"))
				.setFirstResult(offset!=null?offset:0)
				.setMaxResults(maxResults!=null?maxResults:100)
				.list();
	}

	@Override
	public Long getOverstayedCount() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Query query = session.createQuery("select count(*) from OverStayedInfo");

		Long count = (Long)query.uniqueResult();
		return count;
	}


	@Override
	public CountryInfo getCountryNamebyCode(String country_code) {
		// TODO Auto-generated method stub
		System.out.println("country code"+country_code);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CountryInfo.class);
		cr.add(Restrictions.like("country_code",country_code.toLowerCase()+"%"));
		CountryInfo country = (CountryInfo) cr.setMaxResults(1).uniqueResult();
		return country;
	}

	@Override
	public List<BlacklIstedInfo> getBlacklistedSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		
		
		System.out.println("FILTER BY"+filterBy);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(BlacklIstedInfo.class, "blaclisted");
			cr.add(Restrictions.like(filterBy,searchValue.toLowerCase()+"%"));
		@SuppressWarnings("unchecked")
		List<BlacklIstedInfo> searchResults = cr.list();
		return searchResults;
		
		
		
		
		
		
		
	}

	@Override
	public List<TravelBanInfo> getTravelbanSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		System.out.println("FILTER BY"+filterBy);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(TravelBanInfo.class, "travelban");
			cr.add(Restrictions.like(filterBy,searchValue.toLowerCase()+"%"));
		@SuppressWarnings("unchecked")
		List<TravelBanInfo> searchResults = cr.list();
		return searchResults;
		
	}

	@Override
	public List<DeportedInfo> getDeportSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		System.out.println("FILTER BY"+filterBy);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(DeportedInfo.class, "deported");
			cr.add(Restrictions.like(filterBy,searchValue.toLowerCase()+"%"));
		@SuppressWarnings("unchecked")
		List<DeportedInfo> searchResults = cr.list();
		return searchResults;
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OverStayedInfo> getOverstayedSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		System.out.println("FILTER BY"+filterBy);
		Session session = sessionFactory.getCurrentSession();
		//String sql1="select o.visa_id,o.passport_id,o.status,o.remarks,o.removal_date,o.removal_reason,o.removal_filename,o.create_date FROM overstayed_info o JOIN passport_info pass ON o.passport_id=pass.id JOIN visa_info visa "
						//+ "ON o.visa_id=visa.id WHERE o.passport_id=pass.id AND o.visa_id = visa.id AND pass."+filterBy+" like '"+searchValue+"%'" ;
		String sql="select o.id,o.visa_id,o.passport_id,pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,visa.visa_number,visa.expiry_date,o.status FROM passport_info pass,visa_info visa,overstayed_info o "
				+ "WHERE o.passport_id=pass.id AND o.visa_id = visa.id AND pass."+filterBy+" like '"+searchValue+"%'  ";
	//	@SuppressWarnings("unchecked")
		
		/*List resultWithAliasedBean = getSession().createQuery(
				  "select o.visa_id,o.passport_id,o.status,o.remarks,o.removal_date,o.removal_reason,o.removal_filename,o.create_date"
				  + " FROM overstayed_info o JOIN passport_info  as pass  "
				  + " JOIN visa_info visa ON o.visa_id=visa.id "
						+ "WHERE o.passport_id=pass.id AND o.visa_id = visa.id AND pass."+filterBy+" like '"+searchValue+"%'")
				  .setResultTransformer( Transformers.aliasToBean(OverStayedInfo.class))
				  .list();*/
		
		SQLQuery query=session.createSQLQuery(sql);
		System.out.println("overstayed list"+query.toString());
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		List<OverStayedInfo> list=query.list();
       // return resultWithAliasedBean;
		return list;
		
	}

	@Override
	public List<Sponsorinfo> getSearchResultSponsor(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		System.out.println("FILTER BY"+filterBy);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(Sponsorinfo.class, "sponsor");
			cr.add(Restrictions.like(filterBy,searchValue.toLowerCase()+"%"));
		@SuppressWarnings("unchecked")
		List<Sponsorinfo> searchResults = cr.list();
		return searchResults;
		
	}

	@Override
	public List<VisaInfo> getvisaList(String value) {
		// TODO Auto-generated method stub
		System.out.println("Value from Dao is"+value);
		Session session = sessionFactory.getCurrentSession();
		String Query = "from VisaInfo WHERE visa_number like '"+value+"%' GROUP BY visa_number";
		Query query = session.createQuery(Query);
		@SuppressWarnings("unchecked")
		List<VisaInfo> visa_list = query.list();
		return visa_list;
	}

	@Override
	public Long deactivateVisa(Long visanumber) {
		// TODO Auto-generated method stub
		System.out.println("Value inside deactivating visa"+visanumber);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaInfo.class);
		cr.add(Restrictions.eq("id", visanumber));
		VisaInfo visa = (VisaInfo) cr.setMaxResults(1).uniqueResult();
		System.out.println("visa id in deactivation in daoimpl"+visa.getId());
		visa.setRenewal(true);
		sessionFactory.getCurrentSession().update(visa);
		return visa.getId();
	}
	
	@Override
	public Long deactivateApplication(Long visa_id) {
		System.out.println("Value inside deactivating visa IDDDDDDDDDDD"+visa_id);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(ApplicantInfo.class);
		cr.add(Restrictions.eq("visainfo.id", visa_id));
		ApplicantInfo applicantInfo = (ApplicantInfo) cr.setMaxResults(1).uniqueResult();
	
		System.out.println("visa id in deactivation in daoimpl"+  applicantInfo.getId());
		applicantInfo.setIs_inactive(1);
		sessionFactory.getCurrentSession().update(applicantInfo);
		return applicantInfo.getId();
	}
	

	@Override
	public List<ApplicantInfo> listDeactivatedVisa() {
		
		// TODO Auto-generated method stub
		/*Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(ApplicantInfo.class)
		.createCriteria("visainfo","visa");
		cr.add(Restrictions.eq("visa.renewal", true));
		List<ApplicantInfo> app=cr.list();
		System.out.println("applicant"+app.size());
		return app;*/
		
		Session session = sessionFactory.getCurrentSession();
		/*String sql="select visa.visa_number,pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,"
				+ "visa.renewal from visa_info visa,passport_info pass,applicant_info app where app.pass_id=pass.id"
				+ " AND app.visa_id=visa.id AND visa.renewal='1' union select vi.visa_number,pa.passport_num,"
				+ "pa.first_name,pa.sur_name,pa.nationality from passport_info pa,visainfo vi,renewal_info re "
				+ "where re.visa_id=vi.id AND re.passport_id=pas.id AND vi.renewal='1'";
		*/
		
		String sql="select app.visa_id ,visa.visa_number,pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,visa.renewal"
				+ " from visa_info visa,passport_info pass,applicant_info app where app.passport_id=pass.id "
				+ "AND app.visa_id=visa.id AND visa.renewal='1' union select re.visa_id,vi.visa_number,pa.passport_num,"
				+ "pa.first_name,pa.sur_name,pa.nationality,vi.renewal from passport_info pa,visa_info vi,visa_renewals re"
				+ " where re.visa_id=vi.id AND re.passport_id=pa.id AND vi.renewal='1' union  select c.visa_id,v.visa_number,"
				+ "p.passport_num,p.first_name,p.sur_name,p.nationality,v.renewal from passport_info p, visa_info v,"
				+ "visa_cancel c where c.passport_id=p.id AND c.visa_id=v.id and v.renewal='1'";
		SQLQuery query=session.createSQLQuery(sql);
		System.out.println("overstayed list"+query.toString());
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		List<ApplicantInfo> list=query.list();
      		
		return list;
	}

	@Override
	public VisaInfo activateVisa(Long visaid) {
		// TODO Auto-generated method stub
		System.out.println("Value inside activating visa"+visaid);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaInfo.class);
		cr.add(Restrictions.eq("id", visaid));
		VisaInfo visa = (VisaInfo) cr.setMaxResults(1).uniqueResult();
		System.out.println("visa id in activation in daoimpl"+visa.getId());
		visa.setRenewal(false);
		sessionFactory.getCurrentSession().update(visa);
		System.out.println("after activating visa "+visa.isRenewal());
		return visa;
	}

	@Override
	public List<ApplicantInfo> getDeactivatedSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		System.out.println("Deactivation  FILTER BY"+filterBy);
		Session session = sessionFactory.getCurrentSession();
		String hql = "";
		if(filterBy.equals("visa_number")){                                                                                                                                                                                              
			//hql = "SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,renewal.renewal_requestdate,renewal.officer_name,renewal.create_date,app.id,visa.duration_type,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE app.id=renewal.applicant_id AND renewal.status IS NOT NULL  AND renewal.passport_id = pass.id AND renewal.visa_id=visa.id AND visa."+filterBy+" like '"+searchValue+"%' ";
			
			hql="select app.visa_id ,visa.visa_number,pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,visa.renewal"
					+ " from visa_info visa,passport_info pass,applicant_info app where app.passport_id=pass.id "
					+ "AND app.visa_id=visa.id AND visa.renewal='1' AND visa."+filterBy+" like '"+searchValue+"%'"
					+ " union select re.visa_id,vi.visa_number,pa.passport_num,pa.first_name,pa.sur_name,pa.nationality,"
					+ "vi.renewal from passport_info pa,visa_info vi,visa_renewals re where re.visa_id=vi.id AND"
					+ " re.passport_id=pa.id AND vi.renewal='1' AND vi."+filterBy+" like '"+searchValue+"%' "
					+ "union  select c.visa_id,v.visa_number,p.passport_num,p.first_name,p.sur_name,p.nationality,"
					+ "v.renewal from passport_info p, visa_info v,visa_cancel c where c.passport_id=p.id AND "
					+ "c.visa_id=v.id and v.renewal='1' AND v."+filterBy+" like '"+searchValue+"%'";
			
		}else{
			//hql = "SELECT DISTINCT  renewal.id as renewal_id,renewal.status,visa.visa_number,visa.duration, pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,renewal.renewal_requestdate,renewal.officer_name,renewal.create_date,app.id,visa.duration_type,visa.issued_date,visa.expiry_date FROM  applicant_info app, passport_info pass, visa_info visa, visa_renewals renewal WHERE app.id=renewal.applicant_id AND renewal.status IS NOT NULL  AND renewal.passport_id = pass.id AND renewal.visa_id=visa.id AND pass."+filterBy+" like '"+searchValue+"%' ";
			hql="select app.visa_id ,visa.visa_number,pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,visa.renewal"
					+ " from visa_info visa,passport_info pass,applicant_info app where app.passport_id=pass.id "
					+ "AND app.visa_id=visa.id AND visa.renewal='1' AND pass."+filterBy+" like '"+searchValue+"%'"
					+ " union select re.visa_id,vi.visa_number,pa.passport_num,pa.first_name,pa.sur_name,pa.nationality,"
					+ "vi.renewal from passport_info pa,visa_info vi,visa_renewals re where re.visa_id=vi.id AND"
					+ " re.passport_id=pa.id AND vi.renewal='1' AND pa."+filterBy+" like '"+searchValue+"%' "
					+ "union  select c.visa_id,v.visa_number,p.passport_num,p.first_name,p.sur_name,p.nationality,"
					+ "v.renewal from passport_info p, visa_info v,visa_cancel c where c.passport_id=p.id AND "
					+ "c.visa_id=v.id and v.renewal='1' AND p."+filterBy+" like '"+searchValue+"%'";
			
		}
		
		SQLQuery query=session.createSQLQuery(hql);
	 	System.out.println("renewal list"+query.toString());
	 	query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
	 	return query.list();
	}
	
	@Override
	public PassportInfo getPassportInfo(String passport_num) {
		// TODO Auto-generated method stub
		Session session =  sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		cr.add(Restrictions.eq("passport_num", passport_num));
		PassportInfo passport = (PassportInfo) cr.setMaxResults(1).uniqueResult();
		return passport;
	}

	@Override
	public boolean isFlightExists(String fname, String fnum) {
		// TODO Auto-generated method stub
		boolean flight=false;
		Session session=sessionFactory.getCurrentSession();
		Criteria cr=session.createCriteria(Flight_info.class);
		cr.add(Restrictions.eq("flight_name", fname));
		cr.add(Restrictions.eq("flight_no", fnum));
		List<Flight_info> con=cr.list();
		System.out.println("size if flight:"+con.size());
		if(con.size()>0){
			flight=true;
		}
		System.out.println("flight in daoimpl:"+flight);
		return flight;
		
	}

	@Override
	public ApplicantInfo activateApplication(Long visaid) {
		System.out.println("Value inside activating visa"+visaid);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(ApplicantInfo.class);
		cr.add(Restrictions.eq("visainfo.id", visaid));
		ApplicantInfo applicantInfo = (ApplicantInfo) cr.setMaxResults(1).uniqueResult();
		System.out.println("visa id in activation in daoimpl"+applicantInfo.getId());
		applicantInfo.setIs_inactive(0);;
		sessionFactory.getCurrentSession().update(applicantInfo);
		System.out.println("after activating visa "+applicantInfo.getIs_inactive());
		return applicantInfo;
	}
	
	
	
	
	
	
	
}	
	
	
	


