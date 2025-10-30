package com.nauru.visa.daoImpl;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.Format;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import javax.annotation.Resource;

import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import com.nauru.visa.dao.VisaApplicationDao;
import com.nauru.visa.models.ApplicantInfo;
import com.nauru.visa.models.CancelInfo;
import com.nauru.visa.models.CountryInfo;
import com.nauru.visa.models.DocumentsInfo;
import com.nauru.visa.models.Flight_info;
import com.nauru.visa.models.OverStayedInfo;
import com.nauru.visa.models.PassportInfo;
import com.nauru.visa.models.PaymentInfo;
import com.nauru.visa.models.ReevidenceInfo;
import com.nauru.visa.models.RenewalInfo;
import com.nauru.visa.models.TemplatesInfo;
import com.nauru.visa.models.Users;
import com.nauru.visa.models.VisaInfo;
import com.nauru.visa.models.VisaTypeInfo;
import com.nauru.visa.models.inOut;
import com.nauru.visa.service.AdminService;
import com.nauru.visa.service.VisaRenewalService;
import com.nauru.visa.utils.NumberToWords;

@SuppressWarnings({ "unchecked" })
@Repository("visaapplicationdao")

public class VisaApplicationDaoImpl implements VisaApplicationDao {

	@Autowired
	public VisaRenewalService renewalservice;
	@Autowired
	public AdminService adminservice;

	private final Object lock = new Object();

	private static final DateFormat df = new SimpleDateFormat("dd-mm-yyyy HH:mm:ss sss");

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	protected Session getSession() {
		return sessionFactory.openSession();
	}

	@Override
	public Long saveVisaApplication(ApplicantInfo applicant) {
		// TODO Auto-generated method stub

		PassportInfo passport = getPassport(applicant.getPassport_info().getPassport_num());
		if (passport != null) {
			applicant.setPassport_info(passport);
		}

		sessionFactory.getCurrentSession().save(applicant);
//		Session session = sessionFactory.openSession();
//		session.saveOrUpdate(applicant);
//		session.close();
		return applicant.getId();

	}

	@SuppressWarnings("unchecked")
	public List<ApplicantInfo> getApplicantInfos() {
		// TODO Auto-generated method stub
		return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class)
				.addOrder(Order.desc("id")).list();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ApplicantInfo> getApplicantInfos_bystatus(@RequestParam(value = "status") String status) {
		// TODO Auto-generated method stub
		return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class, status)
				.list();

	}

	@Override
	public ApplicantInfo getApplicant(Long id) {
		// TODO Auto-generated method stub
		ApplicantInfo applicant = (ApplicantInfo) sessionFactory.getCurrentSession().get(ApplicantInfo.class, id);
		return applicant;
	}

	@Override
	@Transactional
	public Long updateApplicant(ApplicantInfo applicant) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(applicant);
		return applicant.getId();
	}

	@SuppressWarnings("unchecked")

	public List<ApplicantInfo> getViewhist(@RequestParam(value = "passport_num") String passport,
			@RequestParam(value = "rev_id") Long revid) {

		String passport_num = passport;
		Long rev_id = revid;
		Session session = sessionFactory.openSession();

		// String sql="SELECT DISTINCT app.status,pass.passport_num,visa.visa_number,
		// pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration
		// FROM applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id
		// = visa.id AND app.passport_id = pass.id AND app.status NOT
		// IN('check','pending_approval1','need_dtl_initial','need_dtl_final') AND
		// pass.passport_num= :passport_num OR pass.id =62 ";

		/* workinh */ String sql = "SELECT DISTINCT pass.rev_id,pass.sur_name,pass.first_name,pass.passport_num,pass.create_date,pass.write_date,pass.nationality FROM  applicant_info app, passport_info pass WHERE app.passport_id = pass.id AND pass.passport_num= :passport_num OR pass.id = :revid GROUP BY pass.passport_num ";

		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("passport_num", passport_num);
		query.setParameter("revid", rev_id);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		return query.list();

		/* return ((Criteria) query).addOrder(Order.desc("")).list(); */

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ApplicantInfo> getdetails(@RequestParam(value = "passport_num") String passport) {

		String passport_num = passport;
		Session session = sessionFactory.openSession();
		String sql1 = "SELECT DISTINCT pass.rev_id,pass.sur_name,pass.first_name,pass.passport_num,pass.create_date,pass.write_date,pass.nationality FROM  applicant_info app, passport_info pass WHERE   app.passport_id = pass.id AND  pass.passport_num= :passport_num  ";
		SQLQuery query = session.createSQLQuery(sql1);
		query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);

		return query.list();

	}

	/* SEARCHING BY VISA NUMBER */

	@SuppressWarnings("unchecked")
	public List<ApplicantInfo> search(@RequestParam(value = "visa_no") String visano) {
		// TODO Auto-generated method stub

		String visa_no = visano;
		Session session = sessionFactory.openSession();

		// String sql2="SELECT DISTINCT app.id as
		// aid,app.status,visa.visa_number,visa.is_cancelled,visa.is_expired,visa.expiry_date,pass.rev_id,pass.gender,
		// pass.passport_num,pass.first_name,pass.sur_name,pass.nationality FROM
		// applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id =
		// visa.id AND app.passport_id = pass.id AND app.status IS NOT NULL AND(
		// pass.passport_num= :visa_no OR visa.visa_number= :visa_no)";
		/*
		 * working String
		 * sql2="SELECT DISTINCT app.id as aid,app.passport_id,app.status,visa.visa_number,visa.is_cancelled,visa.is_expired,visa.expiry_date,pass.rev_id,pass.gender, pass.passport_num,pass.first_name,pass.sur_name,pass.nationality FROM  applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id = visa.id  AND app.passport_id = pass.id AND app.status IS NOT NULL  AND( pass.passport_num= :visa_no OR visa.visa_number= :visa_no) union all  select distinct r.id as rid ,r.applicant_id as raid,r.status,v.visa_number,v.is_cancelled,v.is_expired,v.expiry_date,p.rev_id,p.gender,p.passport_num,p.first_name,p.sur_name,p.nationality from applicant_info a, passport_info p, visa_info v,visa_renewals r WHERE r.visa_id = v.id  AND r.passport_id = p.id AND r.status IS NOT NULL  AND( p.passport_num= :visa_no OR v.visa_number= :visa_no)"
		 * ;
		 */
		// String sql2="SELECT DISTINCT app.id as aid,app.passport_id as passid,'' as
		// rid,app.visa_id as
		// visaid,visa.is_renewed,app.status,visa.visa_number,visa.is_cancelled,visa.is_expired,visa.expiry_date,pass.rev_id,pass.gender,
		// pass.passport_num,pass.first_name,pass.sur_name,pass.nationality,UNIX_TIMESTAMP(visa.create_date)
		// as date FROM applicant_info app, passport_info pass, visa_info visa WHERE
		// app.visa_id = visa.id AND app.passport_id = pass.id AND app.status IS NOT
		// NULL AND( pass.passport_num =:visa_no OR visa.visa_number = :visa_no) union
		// select distinct r.applicant_id as aid,r.passport_id as passid,r.id as rid
		// ,r.visa_id as
		// visaid,v.is_renewed,r.status,v.visa_number,v.is_cancelled,v.is_expired,v.expiry_date,p.rev_id,p.gender,p.passport_num,p.first_name,p.sur_name,p.nationality,UNIX_TIMESTAMP(v.create_date)
		// as date from applicant_info a, passport_info p, visa_info v,visa_renewals r
		// WHERE r.visa_id = v.id AND r.passport_id = p.id AND r.status IS NOT NULL AND(
		// p.passport_num= :visa_no OR v.visa_number=:visa_no) ORDER BY date DESC";

		String sql2 = "SELECT DISTINCT 0 as id,app.id as aid,app.passport_id as passid,'' as rid,app.visa_id as visaid,visa.is_renewed,app.status,"
				+ "visa.visa_number,visa.is_cancelled,visa.is_expired,visa.expiry_date as expiry_date,pass.rev_id,pass.gender, pass.passport_num,"
				+ "pass.first_name,pass.sur_name,pass.nationality,UNIX_TIMESTAMP(visa.create_date) as date,app.create_date as reqdate,'' as revddate "
				+ "FROM  applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id = visa.id  AND app.passport_id = pass.id AND "
				+ "app.status IS NOT NULL AND visa.renewal='0' AND( pass.passport_num =:visa_no OR visa.visa_number = :visa_no) union  select distinct "
				+ "r.id as id,r.applicant_id as aid,r.passport_id as passid,r.id as rid ,r.visa_id as visaid,v.is_renewed, CASE WHEN r.status = 'Rejected' THEN 'ren_rejected' ELSE r.status END as status,v.visa_number,"
				+ "v.is_cancelled,v.is_expired,v.expiry_date as expiry_date ,p.rev_id,p.gender,p.passport_num,p.first_name,p.sur_name,p.nationality,"
				+ "UNIX_TIMESTAMP(v.create_date) as date,r.create_date as reqdate,'' as revddate from applicant_info a, passport_info p, "
				+ "visa_info v,visa_renewals r WHERE r.visa_id = v.id  AND r.passport_id = p.id AND r.status IS NOT NULL AND v.renewal='0'  "
				+ "AND( p.passport_num= :visa_no OR v.visa_number=:visa_no) union SELECT distinct revd.applicant_id as aid, revd.id as id,"
				+ "revd.re_passid as passid,passport_id as rid,revd.re_visaid as visaid,visa.is_renewed,concat('rev_',revd.status) as status,visa.visa_number,"
				+ "visa.is_cancelled,visa.is_expired,visa.expiry_date as expiry_date,pass.rev_id,pass.gender, pass.passport_num,pass.first_name,"
				+ "pass.sur_name,pass.nationality, UNIX_TIMESTAMP(visa.create_date) as date,revd.reevidence_requestdate as reqdate,"
				+ "revd.reevidenced_date as revddate FROM reevidence_info revd,passport_info pass,visa_info visa where "
				+ "revd.passport_id=pass.id and revd.re_visaid=visa.id AND visa.renewal='0' AND pass.passport_num =:visa_no  ORDER BY reqdate DESC";
		// including cancel datas -edited on 07-09-2018
		/*
		 * String
		 * sql2="SELECT DISTINCT app.id as aid,app.passport_id as passid,'' as rid,app.visa_id as visaid,visa.is_renewed,app.status,"
		 * +
		 * "visa.visa_number,visa.is_cancelled,visa.is_expired,visa.expiry_date,pass.rev_id,pass.gender, pass.passport_num,"
		 * +
		 * "pass.first_name,pass.sur_name,pass.nationality,UNIX_TIMESTAMP(visa.create_date) as date,'' as reqdate,'' as revddate "
		 * +
		 * "FROM  applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id = visa.id  AND app.passport_id = pass.id AND "
		 * +
		 * "app.status IS NOT NULL AND visa.renewal='0' AND( pass.passport_num =:visa_no OR visa.visa_number = :visa_no) union  select distinct "
		 * +
		 * "r.applicant_id as aid,r.passport_id as passid,r.id as rid ,r.visa_id as visaid,v.is_renewed,r.status,v.visa_number,"
		 * +
		 * "v.is_cancelled,v.is_expired,v.expiry_date,p.rev_id,p.gender,p.passport_num,p.first_name,p.sur_name,p.nationality,"
		 * +
		 * "UNIX_TIMESTAMP(v.create_date) as date,'' as reqdate,'' as revddate from applicant_info a, passport_info p, "
		 * +
		 * "visa_info v,visa_renewals r WHERE r.visa_id = v.id  AND r.passport_id = p.id AND r.status IS NOT NULL AND v.renewal='0'  "
		 * +
		 * "AND( p.passport_num= :visa_no OR v.visa_number=:visa_no) union SELECT distinct revd.applicant_id as aid,"
		 * +
		 * "revd.re_passid as passid,'' as rid,revd.re_visaid as visaid,visa.is_renewed,revd.status,visa.visa_number,"
		 * +
		 * "visa.is_cancelled,visa.is_expired,visa.expiry_date,pass.rev_id,pass.gender, pass.passport_num,pass.first_name,"
		 * +
		 * "pass.sur_name,pass.nationality, UNIX_TIMESTAMP(visa.create_date) as date,revd.reevidence_requestdate as reqdate,"
		 * +
		 * "revd.reevidenced_date as revddate FROM reevidence_info revd,passport_info pass,visa_info visa where "
		 * +
		 * "revd.re_passid=pass.id and revd.re_visaid=visa.id AND visa.renewal='0' AND pass.passport_num =:visa_no  ORDER BY date DESC"
		 * ;
		 */

		SQLQuery query = session.createSQLQuery(sql2);
		query.setParameter("visa_no", visa_no);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		return query.list();

	}

	@Override
	public List<DocumentsInfo> getAllDocuments(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(DocumentsInfo.class);
		cr.add(Restrictions.eq("applicant_id", id));

		@SuppressWarnings("unchecked")
		List<DocumentsInfo> docs = cr.list();
		return docs;
	}

	@Override
	public void saveDocuments(List<DocumentsInfo> documents) {
		// TODO Auto-generated method stub
		for (DocumentsInfo documentsInfo : documents) {
			sessionFactory.getCurrentSession().save(documentsInfo);

		}

	}

	@Override
	public boolean deleteDocuments(Long id) {
		// TODO Auto-generated method stub
		boolean del = false;
		Session session = sessionFactory.getCurrentSession();

		String sql3 = "DELETE from applicant_docs WHERE id= ?";

		SQLQuery query = session.createSQLQuery(sql3);
		query.setParameter(0, id);
		// query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		int deleted = query.executeUpdate();

		if (deleted >= 1) {
			del = true;
		}
		return del;

	}

	@Override
	public void updateStatus(Long id) {
		// TODO Auto-generated method stub

		/*
		 * Criteria cr = session.createCriteria(ApplicantInfo.class);
		 * cr.add(Restrictions.eq("applicant_id", id));
		 */
		Session session = sessionFactory.getCurrentSession();
		ApplicantInfo applicant = (ApplicantInfo) session.get(ApplicantInfo.class, id);
		applicant.setStatus("check");
		session.update(applicant);

	}

	@Override
	public ApplicantInfo getApplicant() {
		// TODO Auto-generated method stub

		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(ApplicantInfo.class);

		ApplicantInfo applicant = (ApplicantInfo) session.get(ApplicantInfo.class, 5);

		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ApplicantInfo> getApplicantInfos_byofficer(String officer) {
		// TODO Auto-generated method stub

		Session session = sessionFactory.getCurrentSession();

		Criteria cr = session.createCriteria(ApplicantInfo.class);
		cr.add(Restrictions.eq("officer_name", officer));

		@SuppressWarnings("unchecked")
		List<ApplicantInfo> applicant = cr.list();
		return applicant;

		// return (List<ApplicantInfo>)
		// sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class,officer).list();

	}

	@Override
	public boolean CheckPassportNoExit(String passport_num) {
		// TODO Auto-generated method stub
		boolean del = false;
		Session session = sessionFactory.getCurrentSession();
		String sql3 = "SELECT pass.id FROM applicant_info app, passport_info pass WHERE pass.passport_num= ?  AND app.status NOT IN ('cancelled','rejected') ";
		SQLQuery query = session.createSQLQuery(sql3);
		query.setParameter(0, passport_num);
		@SuppressWarnings("unchecked")
		List<Long> applicant = query.list();
		if (applicant.isEmpty()) {
			del = true;
			return del;
		}
		/*
		 * if (query.equals(null)){ del = false; }
		 */
		return del;
	}

	@Override
	public List<Long> getPassdetails(String passport_num) {
		// TODO Auto-generated method stub

		Session session = sessionFactory.getCurrentSession();
		String sql3 = "SELECT app.id FROM applicant_info app, passport_info pass WHERE pass.passport_num= ? AND app.passport_id = pass.id AND app.status NOT IN ('cancelled','rejected')  ORDER BY app.id DESC LIMIT 1 ";

		// String sql3="SELECT pass.id FROM passport_info pass WHERE pass.passport_num=
		// ?";

		SQLQuery query = session.createSQLQuery(sql3);
		query.setParameter(0, passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);

		@SuppressWarnings("unchecked")
		List<Long> applicant = query.list();
		return applicant;

	}

	@Override
	public void updateApplicantbyId(Long id) {
		// TODO Auto-generated method stub

		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(id);

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Long> getdetailsofReevidencing(@RequestParam(value = "passport_num") String passport) {

		String passport_num = passport;
		Session session = sessionFactory.openSession();
		String sql1 = "SELECT DISTINCT pass.rev_id FROM  applicant_info app, passport_info pass, visa_info visa WHERE  app.visa_id = visa.id AND  app.passport_id = pass.id AND pass.passport_num= :passport_num ";
		SQLQuery query = session.createSQLQuery(sql1);
		query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		@SuppressWarnings("unchecked")
		List<Long> applicant = query.list();
		return applicant;

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ApplicantInfo> getdetailsofpass(@RequestParam(value = "passport_num") Long id) {
		// TODO Auto-generated method stub
		String value = null;

		Long passport_num = id;

		Session session = sessionFactory.openSession(); /* pass.app_id= :id pass.id = pass.rev_id */
		String sql1 = "SELECT  pass.rev_id,pass.passport_num,pass.create_date,pass.write_date,pass.nationality FROM  applicant_info app, passport_info pass, visa_info visa WHERE  app.visa_id = visa.id AND  app.passport_id = pass.id AND app.id= :id  ";

		/*
		 * String
		 * sql1="SELECT  pass.passport_num,pass.create_date,pass.write_date,pass.nationality FROM  applicant_info app, passport_info pass WHERE   pass.rev_id = pass.id"
		 * ;
		 */
		SQLQuery query = session.createSQLQuery(sql1);
		query.setParameter("id", id);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);

		return query.list();

	}

	@Override
	public List<PassportInfo> getDetailsofPassport(String passno) {
		// TODO Auto-generated method stub

		String passport_num = passno;

		Session session = sessionFactory.getCurrentSession();
		String sql5 = "SELECT pass.rev_id,pass.id,app.email,pass.passport_issueddate,pass.passport_expirydate,pass.middle_name,app.phone,pass.country_name,pass.passport_num,pass.sur_name,pass.first_name,pass.address,pass.dob,pass.gender,pass.nationality,pass.app_id FROM passport_info pass,applicant_info app WHERE   pass.passport_num =:passport_num";
		// String sql5="SELECT
		// pass.rev_id,pass.id,app.email,pass.middle_name,app.phone,pass.country_name,pass.passport_num,pass.sur_name,pass.first_name,pass.address,pass.dob,pass.gender,pass.nationality,pass.app_id,visa.visa_number,visa.id,visa.issued_date,visa.is_expired,visa.expiry_date
		// FROM passport_info pass,applicant_info app,visa_info visa WHERE
		// pass.passport_num =:passport_num AND app.visa_id=visa.id AND
		// app.passport_id=pass.id";
		SQLQuery query = session.createSQLQuery(sql5);
		query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);

		// return query.list();

		@SuppressWarnings("unchecked")
		List<PassportInfo> passDetails = query.list();

		return passDetails;

	}

	@Override
	public PassportInfo getpassDetails(String passno) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		cr.add(Restrictions.eq("passport_num", passno));

		cr.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
		@SuppressWarnings("unchecked")
		PassportInfo passdet = (PassportInfo) cr.list();
		return passdet;
	}

	@Override
	public PassportInfo getRevidofPass(String pass) {
		// TODO Auto-generated method stub

		Session session = sessionFactory.getCurrentSession();
		Criteria criteria = session.createCriteria(PassportInfo.class);
		criteria.add(Restrictions.eq("passport_num", pass));
		criteria.add(Restrictions.isNotNull("rev_id"));

		@SuppressWarnings("unchecked")
		PassportInfo passdet = (PassportInfo) criteria.list();

		return passdet;
	}

	/*
	 * ORIGINAL PASSPORT DETAILS QUERY
	 */@Override
	public List<ApplicantInfo> getViewhist(@RequestParam(value = "passport_num") String passport) {
		// TODO Auto-generated method stub

		String passport_num = passport;
		Session session = sessionFactory.openSession();
		String sql = "SELECT DISTINCT pass.passport_num,pass.sur_name,pass.first_name,pass.nationality FROM  applicant_info app, passport_info pass WHERE   app.passport_id = pass.id AND pass.passport_num= :passport_num ";

		// String sql="SELECT pass.rev_id,app.status,pass.passport_num,visa.visa_number,
		// pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration
		// FROM applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id
		// = visa.id AND app.passport_id = pass.id AND app.status NOT
		// IN('check','pending_approval1','need_dtl_initial','need_dtl_final') AND
		// pass.passport_num= :passport_num ";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		return query.list();

	}

	@Override
	public List<ApplicantInfo> getdetailsofpassById(Long id) {
		// TODO Auto-generated method stub

		Long revid = id;
		Session session = sessionFactory.openSession();

		String sql = "SELECT pass.rev_id,app.status,pass.passport_num,visa.visa_number, pass.first_name, pass.gender,pass.nationality, visa.visa_type,visa.duration FROM applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id = visa.id AND app.passport_id = pass.id AND app.status NOT IN('check','pending_approval1','need_dtl_initial','need_dtl_final') AND pa ";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("rev_id", revid);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		return query.list();

	}

//view history oriiginal daoimpl
	@Override
	public List<ApplicantInfo> getViewHistory(@RequestParam(value = "passport_num") String passport) {
		// TODO Auto-generated method stub
		String passport_num = passport;
		Session session = sessionFactory.openSession();
		// String sql="SELECT DISTINCT
		// pass.rev_id,pass.passport_num,pass.create_date,pass.write_date,pass.nationality
		// FROM applicant_info app, passport_info pass WHERE app.passport_id = pass.id
		// AND pass.passport_num= :passport_num GROUP BY pass.passport_num"; AND
		// app.passport_id = pass.id

		String sql = "SELECT DISTINCT app.status,app.id,pass.passport_num,visa.visa_number,visa.expiry_date,visa.issued_date, pass.first_name, pass.gender,pass.nationality,visa.is_expired, visa.visa_type,visa.is_renewed,visa.duration,visa.duration_type,UNIX_TIMESTAMP(visa.create_date) as date FROM applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id = visa.id AND app.passport_id = pass.id AND  app.status NOT IN('check','pending_approval1','need_dtl_initial','need_dtl_final','pending_approval2','geninvoice','invoiced','issue_visa') AND pass.passport_num= :passport_num ORDER BY date DESC  ";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		// return ((Criteria) query).addOrder(Order.desc("d")).list();
		return query.list();

	}

	@Override
	public List<VisaTypeInfo> DistinctVisaType() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		String QUERY = "SELECT  DISTINCT visa_type FROM visa_type";
		SQLQuery query2 = session.createSQLQuery(QUERY);
		List<VisaTypeInfo> rsList = query2.list();
		return rsList;
	}

	@Override
	public List<VisaTypeInfo> getVisaType(String visa_type, String classification) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaTypeInfo.class);
		cr.add(Restrictions.eq("visa_type", visa_type));
		if (classification != null) {
			cr.add(Restrictions.eq("classification", classification));
		}
		List<VisaTypeInfo> visatypes = cr.list();
		return visatypes;

	}

	@Override
	public String getCategorybyName(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaTypeInfo.class);
		cr.add(Restrictions.eq("id", id));
		VisaTypeInfo typeinfo = (VisaTypeInfo) cr.uniqueResult();
		return typeinfo.getCategory();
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
	public List<ApplicantInfo> list(Integer offset, Integer maxResults) {
		// TODO Auto-generated method stub

		return sessionFactory.openSession().createCriteria(ApplicantInfo.class).addOrder(Order.desc("id"))
				.setFirstResult(offset != null ? offset : 0).setMaxResults(maxResults != null ? maxResults : 100)
				.list();

	}

	@Override
	public Long count() {
		// TODO Auto-generated method stub
		return (Long) sessionFactory.openSession().createCriteria(ApplicantInfo.class)
				.setProjection(Projections.rowCount()).uniqueResult();
	}

	@Override
	public List<ApplicantInfo> getApplicantInfos_bystatus_pagination(String status, Integer offset,
			Integer maxResults) {
		// TODO Auto-generated method stub

		Session session = sessionFactory.getCurrentSession();

		return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class)
				.add(Restrictions.eq("status", status)).addOrder(Order.desc("id"))
				.setFirstResult(offset != null ? offset : 0).setMaxResults(maxResults != null ? maxResults : 100)
				.list();

	}

	@Override
	public Long count_of_status(String status) {
		// TODO Auto-generated method stub
		return (Long) sessionFactory.openSession().createCriteria(ApplicantInfo.class)
				.add(Restrictions.eq("status", status)).setProjection(Projections.rowCount()).uniqueResult();
	}

	@Override
	public List<ApplicantInfo> listbydate(Integer offset, Integer maxResults, Date d1, Date d2) {

		Date da1 = d1;
		Date da2 = d2;
		Session session = sessionFactory.openSession();
		// sum(payment.total_amount)as visa_fee,sum(payment.processing_fee)as
		// process_fee,sum(payment.total_amount + payment.processing_fee) as total,
		String sql2 = "SELECT DISTINCT app.id as app_id,visa.issued_date, app.status,visa.visa_number,pass.nationality,app.create_date,pass.passport_num,pass.first_name,pass.sur_name,pass.middle_name,app.officer_name FROM applicant_info app, passport_info pass, visa_info visa WHERE app.passport_id=pass.id AND app.visa_id = visa.id AND app.status IS NOT NULL AND app.status IN('issued') AND visa.issued_date BETWEEN :d1 AND :d2 ";
		SQLQuery query = session.createSQLQuery(sql2);
		query.setParameter("d1", da1);
		query.setParameter("d2", da2);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		return query.list();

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

	@SuppressWarnings("unused")
	@Override
	public String prepareVisaLetter(String template, Long passport_id, Long visa_id, String visa_no, String issued_date,
			String expiry_date, String sponsor) {
		String visaLetter = getVisaLetter(visa_id);
		if (visaLetter == null) {
			PassportInfo passinfo = getPassportbyId(passport_id);
			VisaInfo visa_info = getVisabyId(visa_id);
			String classification = "";
			VisaTypeInfo vti = getvisatypebyId(visa_info.getCategory());

			Date expiry_date1 = visa_info.getExpiry_date();
			String duration_words = "";
			String duration = "";

			if (visa_info.getDuration() != null) {
				duration = String.valueOf(visa_info.getDuration());
				duration_words = NumberToWords.convert(visa_info.getDuration());
			}
			String visa_num = visa_info.getVisa_number();
			// TODO Auto-generated method stub
			CountryInfo coun_info = getCountrybyCode(passinfo.getNationality());
			Date dateNow = new Date();
			SimpleDateFormat ddMMMyyyyFormat = new SimpleDateFormat("dd-MMM-yyyy");
			String date_to_string = ddMMMyyyyFormat.format(dateNow);
			// System.out.println("formatted"+
			// ddMMMyyyyFormat.format(visa_info.getExpiry_date()));

			/*
			 * if(expiry_date != ""){ System.out.println("inside not null"); expiry_date =
			 * expiry_date; }else if(expiry_date == ""){
			 * System.out.println("inside null else"); expiry_date =
			 * ddMMMyyyyFormat.format(visa_info.getExpiry_date()); } if(issued_date != ""){
			 * issued_date = issued_date; }else{ issued_date =
			 * ddMMMyyyyFormat.format(visa_info.getIssued_date()); }
			 */

			String dob;
			Date issue_date = visa_info.getIssued_date();
			Date exp_date = visa_info.getExpiry_date();
			System.out.println("expiry date value:" + exp_date);

			if (issue_date != null) {
				issued_date = ddMMMyyyyFormat.format(visa_info.getIssued_date());
			} else {
				issued_date = issued_date;
			}
			if (exp_date != null) {
				expiry_date = ddMMMyyyyFormat.format(visa_info.getExpiry_date());
			} else {
				expiry_date = expiry_date;
			}
			if (null != passinfo.getDob()) {
				dob = ddMMMyyyyFormat.format(passinfo.getDob());
				System.out.println("DOB:" + dob);
			} else {
				dob = "";
			}

			if (visa_info.getClassification() != "" || visa_info.getClassification() != null) {
				classification = visa_info.getClassification();
			}

			Long dir_id = visa_info.getDirector_id();

			// Get Director Name and Signature
			String directorName = "";
			String directorSignature = "";
			String designation = "";
			if (null == dir_id || dir_id == 0) {
				directorName = "Rajeev Keerthiyil";
				directorSignature = "signature_1.jpeg";
				designation = "DIRECTOR OF IMMIGRATION";
			} else {
				Users dir_user = getDirectorUser(dir_id);
				// Users dir_user = getDirectorUser();
				// if(dir_user.getName().equals("") || dir_user.getSignature().equals("")){
				/*
				 * if(dir_user.getName().equals("") || dir_user.getSignature().equals("")){
				 * System.out.println("FROM PREPARE VISA LETTER"); directorName
				 * ="Rajeev Keerthiyil"; directorSignature = "signature_1.jpeg"; }else{
				 */
				directorName = dir_user.getName();
				directorSignature = dir_user.getSignature();
				designation = dir_user.getDesignation();
				// }
			}

			// String issued_date = ddMMMyyyyFormat.format(visa_info.getIssued_date());
			Map<String, String> template_array = new HashMap<String, String>();
			template_array.put("{{category}}", vti.getCategory());
			template_array.put("{{name}}",
					passinfo.getSur_name() + " " + passinfo.getFirst_name() + " " + passinfo.getMiddle_name());
			template_array.put("{{passport_num}}", passinfo.getPassport_num());
			template_array.put("{{visa_type}}", visa_info.getVisa_type());
			template_array.put("{{duration}}", duration);
			template_array.put("{{duration_words}}", duration_words);
			template_array.put("{{country_name}}", coun_info.getCountry());
			template_array.put("{{country_code}}", coun_info.getCountry_code());
			template_array.put("{{create_date}}", date_to_string);
			template_array.put("{{sponsor_name}}", sponsor);
			if (visa_no == "") {
				template_array.put("{{visa_number}}", visa_info.getVisa_number());
			} else {
				template_array.put("{{visa_number}}", visa_no);
			}
			template_array.put("{{dob}}", dob);
			template_array.put("{{classification}}", classification);
			template_array.put("{{expiry_date}}", expiry_date);
			template_array.put("{{issued_date}}", issued_date);
			template_array.put("<br>", "<br/>");
			template_array.put("align='bottom'>", "align='bottom'/>");
			template_array.put("alt='signature'>", "alt='signature'/>");
			// For Temp Director
			template_array.put("{{director_name}}", directorName);
			template_array.put("{{director_signature}}", directorSignature);
			template_array.put("{{director_designation}}", designation);
			String new_string = template;
			for (Map.Entry<String, String> entry : template_array.entrySet()) {
				new_string = new_string.replace(entry.getKey(), entry.getValue());
			}
			return new_string;
		} else {
			return visaLetter;
		}
	}

	public PassportInfo getPassportbyId(Long passport_id) {

		PassportInfo passinfo = (PassportInfo) sessionFactory.getCurrentSession().get(PassportInfo.class, passport_id);
		return passinfo;

	}

	public VisaInfo getVisabyId(Long visa_id) {
		VisaInfo visainfo = (VisaInfo) sessionFactory.getCurrentSession().get(VisaInfo.class, visa_id);
		return visainfo;
	}

	@Override
	public List<ApplicantInfo> listbydate_visa_payment(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();

		java.util.Date utilDate = d1;
		java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

		java.util.Date utilDate1 = d2;
		java.sql.Date sqlDate1 = new java.sql.Date(utilDate.getTime());
		String status = "issued";
		return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class)
				.createCriteria("visainfo").addOrder(Order.desc("id")).add(Restrictions.eq("status", status))
				.add(Restrictions.between("issued_date", d1, d2)).list();

	}

	@Override
	public List<PassportInfo> listbydate_blacklist(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub

		Session session = sessionFactory.openSession();
		Date da1 = d1;
		Date da2 = d2;
		String sql = "SELECT DISTINCT pass.passport_num, pass.first_name,pass.sur_name,pass.middle_name,pass.nationality,black.blacklisted_reason,pass.is_blacklisted,black.blacklisted_date FROM blacklisted_info black, passport_info pass WHERE pass.passport_num = black.passport_num AND black.blacklisted_date BETWEEN :d1 AND :d2   ";
		SQLQuery query = session.createSQLQuery(sql);
		// query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		query.setParameter("d1", da1);
		query.setParameter("d2", da2);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP).setFirstResult(offset != null ? offset : 0)
				.setMaxResults(maxResults != null ? maxResults : 10);
		return query.list();

	}

	@SuppressWarnings("unused")
	@Override
	public String prepareInvoiceTemplate(String template, ApplicantInfo app, String in_type) {
		// TODO Auto-generated method stub
		String invoiceTemplate = getInvoiceLetter(app.getPaymentinfo().getId());
		if (invoiceTemplate == null) {

			VisaTypeInfo vti = getvisatypebyId(app.getVisainfo().getCategory());
			String visa_type;
			String getfees;
			String getprocess_fees;
			String invoice_format;
			String total_fees;
			double total_fee;
			String special = "";
			String No = "2";
			String Process_fee_text = "Processing Fee";
			String AUD = "AUD";
			String invoice_no = "";
			NumberFormat formatter = new DecimalFormat("#0.00");
			if (in_type.equals("new")) {
				getfees = formatter.format(vti.getFees());
				getprocess_fees = formatter.format(vti.getProcessing_fees());
				invoice_format = vti.getInvoice_format();
				total_fee = vti.getFees() + vti.getProcessing_fees();
				total_fees = formatter.format(total_fee);

			} else {
				double fee = 0.00;
				getprocess_fees = formatter.format(app.getPaymentinfo().getProcessing_fee());
				invoice_format = vti.getInvoice_format();
				if (app.getPaymentinfo().isIs_special_fee()) {
					getfees = formatter.format(app.getPaymentinfo().getSpecial_fee());
					// getprocess_fees=formatter.format(fee);
					getprocess_fees = "";
					No = "";
					Process_fee_text = "";
					AUD = "";
					// total_fee = app.getPaymentinfo().getSpecial_fee().doubleValue() +
					// app.getPaymentinfo().getProcessing_fee().doubleValue();
					total_fee = app.getPaymentinfo().getSpecial_fee().doubleValue();
					special = "";
				} else {
					getfees = formatter.format(app.getPaymentinfo().getTotal_amount());
					total_fee = app.getPaymentinfo().getTotal_amount().doubleValue()
							+ app.getPaymentinfo().getProcessing_fee().doubleValue();

				}

				total_fees = formatter.format(total_fee);

			}

			String tablehead = "<table class='table table-striped tableinv'>"
					+ "<thead><tr><th class='col-md-1'>ITEM</th><th class='col-md-5'>DESCRIPTION</th><th class='col-md-2'>UNIT PRICE</th>"
					+ "<th class='col-md-2'>LINE TOTAL</th></tr></thead>";

			String tablebody = "<tbody><tr><td>1</td>" + " <td>" + app.getVisainfo().getVisa_type() + " ("
					+ vti.getCategory() + ") " + special + "</td>" + "<td id='amt'><span>AUD " + getfees
					+ "</span></td>" + " <td id='amt1'><span>AUD " + getfees + " </span></td></tr>" + "<tr><td>" + No
					+ "</td><td>" + Process_fee_text + "</td>" + " <td id='amtp1'><span>" + AUD + " " + getprocess_fees
					+ "</span></td>" + "<td id='amtp2'><span>" + AUD + " " + getprocess_fees + "</span></td></tr>"
					+ "<tr><td>  </td><td>  </td><td>  </td><td>  </td></tr>"
					+ "<tr style='border: none; background:none;'><td style='border: none; background:none;text-align: right;' colspan='3' class='subtotalinv'>Sub Total </td>"
					+ "<td colspan='1' id='amt3'><span>AUD " + total_fees + "</span> </td></tr>"
					+ "<tr style='border: none;'><td style='border: none; background:none;text-align: right;' colspan='3' class='totalinv'>Total </td>"
					+ "<td colspan='1' ><span id='amt4'>AUD " + total_fees + "</span></td>" + "</tr></tbody></table>";

			String table = tablehead + tablebody;
			Date dateNow = new Date();
			SimpleDateFormat ddMMMyyyyFormat = new SimpleDateFormat("dd-MMM-yyyy");
			String date_to_string = ddMMMyyyyFormat.format(dateNow);
			DateFormat dateFormat = new SimpleDateFormat("YY");
			Date date = new Date();
			visa_type = app.getVisainfo().getVisa_type();
			Long countofvisa = getCountofInvoicedinIssued2(visa_type, app.getVisainfo().getClassification());
			String counts = String.format("%04d", countofvisa + 1);
			String invoice_number = app.getPaymentinfo().getInvoice_no();
			if (app.getStatus().equals("geninvoice")) {
				invoice_no = invoice_format + "-" + dateFormat.format(date) + "-" + counts;
			} else {
				if (null == invoice_number) {
					invoice_no = "";
				} else {
					invoice_no = invoice_number;
				}
			}

			String sponsor = app.getSponsor_name();
			if (sponsor.equalsIgnoreCase("Other")) {
				sponsor = app.getSponsor_other();
			}
			Map<String, String> invoice_array = new HashMap<String, String>();
			invoice_array.put("{{sponsor}}", sponsor);
			invoice_array.put("{{name}}", app.getPassport_info().getSur_name() + ' '
					+ app.getPassport_info().getFirst_name() + ' ' + app.getPassport_info().getMiddle_name());
			invoice_array.put("{{current_date}}", date_to_string);
			invoice_array.put("{{content}}", table);
			invoice_array.put("{{invoice_no}}", invoice_no); /* app.getId() */
			invoice_array.put("<br>", "<br/>");
			invoice_array.put("<br>", "<br/>");
			invoice_array.put("align=\"bottom\">", "align=\"bottom\"/>");
			invoice_array.put("alt=\"signature\">", "alt=\"signature\"/>");
			String new_string = template;
			for (Map.Entry<String, String> entry : invoice_array.entrySet()) {
				new_string = new_string.replace(entry.getKey(), entry.getValue());
			}
			return new_string;
		} else {
			return invoiceTemplate;
		}
	}

	public Long getLastPaymentNo() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		PaymentInfo result = (PaymentInfo) session.createQuery("from PaymentInfo ORDER BY id DESC").setMaxResults(1)
				.uniqueResult();
		return result.getId();
	}

	public CountryInfo getCountrybyCode(String country_code) {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CountryInfo.class);
		cr.add(Restrictions.eq("country_code", country_code));
		CountryInfo countryinfo = (CountryInfo) cr.uniqueResult();
		return countryinfo;
	}

	@Override
	public String prepareRenewalVisaLetter(String template, Long passport_id, Long visa_id, String issued_date,
			String expiry_date) {
		// TODO Auto-generated method stub

		PassportInfo passinfo = getPassportbyId(passport_id);
		VisaInfo visa_info = getVisabyId(visa_id);
		VisaTypeInfo vti = getvisatypebyId(visa_info.getCategory());

		String duration_words = NumberToWords.convert(visa_info.getDuration());
		// TODO Auto-generated method stub
		CountryInfo coun_info = getCountrybyCode(passinfo.getNationality());
		Long dir_id = visa_info.getDirector_id();
		// Get Director Name and Signature
		String directorName = "";
		String directorSignature = "";
		Users dir_user = getDirectorUser(dir_id);
		if (dir_user.getName().equals("") || dir_user.getSignature().equals("")) {
			directorName = "Rajeev Keerthiyil";
			directorSignature = "signature_1.jpeg";
		} else {
			directorName = dir_user.getName();
			directorSignature = dir_user.getSignature();
		}

		Date dateNow = new Date();
		SimpleDateFormat ddMMMyyyyFormat = new SimpleDateFormat("dd-MMM-yyyy");
		String date_to_string = ddMMMyyyyFormat.format(dateNow);
		Map<String, String> template_array = new HashMap<String, String>();
		template_array.put("{{category}}", vti.getCategory());
		template_array.put("{{name}}",
				passinfo.getSur_name() + " " + passinfo.getFirst_name() + " " + passinfo.getMiddle_name());
		template_array.put("{{passport_num}}", passinfo.getPassport_num());
		template_array.put("{{visa_type}}", visa_info.getVisa_type());
		template_array.put("{{duration}}", String.valueOf(visa_info.getDuration()));
		template_array.put("{{duration_words}}", duration_words);
		template_array.put("{{country_name}}", coun_info.getCountry());
		template_array.put("{{country_code}}", coun_info.getCountry_code());
		template_array.put("{{create_date}}", date_to_string);
		template_array.put("<br>", "<br/>");
		template_array.put("align=\"bottom\">", "align=\"bottom\"/>");
		template_array.put("alt=\"signature\">", "alt=\"signature\"/>");
		String new_string = template;
		for (Map.Entry<String, String> entry : template_array.entrySet()) {
			new_string = new_string.replace(entry.getKey(), entry.getValue());
		}

		return new_string;
	}

	@Override
	public Long updateVisaInfo(VisaInfo visa) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(visa);
		return visa.getId();
	}

	@Override
	public List<PassportInfo> listbydate_blacklist(Integer offset, Integer maxResults, Date d1, Date d2, String fn) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();

		Date da1 = d1;
		Date da2 = d2;
		String flightno = fn;
		String sql = "SELECT DISTINCT pass.passport_num, pass.first_name,pass.sur_name,pass.middle_name,pass.nationality,black.blacklisted_reason,pass.is_blacklisted,black.blacklisted_date FROM blacklisted_info black, passport_info pass WHERE pass.passport_num = black.passport_num AND black.blacklisted_date BETWEEN :d1 AND :d2 ";
		SQLQuery query = session.createSQLQuery(sql);
		// query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		query.setParameter("d1", da1);
		query.setParameter("d2", da2);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP).setFirstResult(offset != null ? offset : 0)
				.setMaxResults(maxResults != null ? maxResults : 10);
		return query.list();

	}

	@Override
	public List<PassportInfo> listbydate_reject(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		Date da1 = d1;
		Date da2 = d2;
		String sql = "SELECT DISTINCT pass.passport_num,inp.flight_num, pass.first_name,pass.sur_name,pass.middle_name,pass.nationality,inp.status,inp.create_date FROM in_passengers inp, passport_info pass WHERE pass.id=inp.passport_id AND inp.status IN('rejected') AND inp.create_date BETWEEN :d1 AND :d2";
		SQLQuery query = session.createSQLQuery(sql);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		query.setParameter("d1", da1);
		query.setParameter("d2", da2);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP).setFirstResult(offset != null ? offset : 0)
				.setMaxResults(maxResults != null ? maxResults : 10);
		return query.list();

	}

	@Override
	public List<PassportInfo> listbydate_reject(Integer offset, Integer maxResults, Date d1, Date d2,
			String flight_no) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();

		Date da1 = d1;
		Date da2 = d2;
		String flight_num = flight_no;
		String sql = "SELECT DISTINCT pass.passport_num,inp.flight_num, pass.first_name,pass.sur_name,pass.middle_name,pass.nationality,inp.status,inp.create_date FROM in_passengers inp, passport_info pass WHERE pass.id=inp.passport_id AND inp.status IN('rejected') AND inp.create_date BETWEEN :d1 AND :d2 AND inp.flight_num= :flight_no";
		SQLQuery query = session.createSQLQuery(sql);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		query.setParameter("d1", da1);
		query.setParameter("d2", da2);
		query.setParameter("flight_no", flight_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP).setFirstResult(offset != null ? offset : 0)
				.setMaxResults(maxResults != null ? maxResults : 10);
		return query.list();
	}

	@Override
	public List<PassportInfo> listbydate_reject_num(Integer offset, Integer maxResults, String flight_no) {
		// TODO Auto-generated method stub
		Date da1 = new Date();
		java.sql.Date date = new java.sql.Date(Calendar.getInstance().getTime().getTime());
		Session session = sessionFactory.openSession();
		// Date da1 =d1;
		// Date da2 =d2;
		String flight_num = flight_no;
		String sql = "SELECT DISTINCT pass.passport_num,inp.flight_num, pass.first_name,pass.sur_name,pass.middle_name,pass.nationality,inp.status,inp.create_date FROM in_passengers inp, passport_info pass WHERE pass.id=inp.passport_id AND inp.status IN('rejected')AND inp.create_date like '"
				+ date + "%' AND inp.flight_num= :flight_no";// AND inp.create_date :d1
		SQLQuery query = session.createSQLQuery(sql);

		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		// query.setParameter("d1",da1);
		// setParameter("d2",da2);
		query.setParameter("flight_no", flight_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP).setFirstResult(offset != null ? offset : 0)
				.setMaxResults(maxResults != null ? maxResults : 10);
		return query.list();
	}

	@Override
	public List<Flight_info> getallFlightsIncoming() {

		Long type = (long) 0;

		// TODO Auto-generated method stub
		return (List<Flight_info>) sessionFactory.getCurrentSession().createCriteria(Flight_info.class)
				.add(Restrictions.eq("type", type)).list();
	}

	@Override
	public List<Flight_info> getallFlightsOutcoming() {
		// TODO Auto-generated method stub
		Long type = (long) 1;
		return (List<Flight_info>) sessionFactory.getCurrentSession().createCriteria(Flight_info.class)
				.add(Restrictions.eq("type", type)).list();
	}

	@Override
	public long getPreviousPassId(String passno) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		/*
		 * String passnum=passno; String
		 * sql="SELECT previous_passid FROM `passport_info` WHERE passport_num =:passport_num and previous_passid IS NOT NULL"
		 * ; SQLQuery query=session.createSQLQuery(sql);
		 * 
		 * query.setParameter("passport_num",passnum);
		 * 
		 * query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		 */

		Long id = (Long) sessionFactory.openSession().createCriteria(PassportInfo.class)
				.add(Restrictions.eq("passport_num", passno)).add(Restrictions.isNotNull("previous_passid"))
				.setProjection(Projections.property("previous_passid")).uniqueResult();
		if (id == null) {
			return 0;
		} else {
			return (Long) sessionFactory.openSession().createCriteria(PassportInfo.class)
					.add(Restrictions.eq("passport_num", passno)).add(Restrictions.isNotNull("previous_passid"))
					.setProjection(Projections.property("previous_passid")).uniqueResult();
		}

	}

	@Override
	public String prepareReevidenceInvoiceTemplate(String template, ReevidenceInfo reev, ApplicantInfo app) {
		// TODO Auto-generated method stub
//	VisaTypeInfo vti = getvisatypebyId(app.getVisainfo().getCategory());
		float fees = 20;
		NumberFormat formatter = new DecimalFormat("#0.00");
		String getfees = formatter.format(fees);
		float total_fee = fees;
		String total_fees = formatter.format(total_fee);
		String invoice_no;

		String tablehead = "<table class='table table-striped tableinv'>"
				+ "<thead><tr><th class='col-md-1'>ITEM</th><th class='col-md-5'>DESCRIPTION</th><th class='col-md-2'>UNIT PRICE</th>"
				+ "<th class='col-md-2'>LINE TOTAL</th></tr></thead>";

		String tablebody = "<tbody><tr><td>1</td>" + " <td>Re-evidencing Fee</td>" + "<td id='amt'><span>AUD " + getfees
				+ "</span></td>" + " <td id='amt1'><span>AUD " + getfees + " </span></td></tr>"
				/*
				 * +"<tr><td>2</td><td>Processing Fee</td>"
				 * +" <td id='amtp1'><span>AUD "+getprocess_fees+"</span></td>"
				 * +"<td id='amtp2'><span>AUD "+getprocess_fees+"</span></td></tr>"
				 */
				+ "<tr><td>  </td><td>  </td><td>  </td><td>  </td></tr>"
				+ "<tr style='border: none; background:none;'><td style='border: none; background:none;text-align: right;' colspan='3' class='subtotalinv'>Sub Total </td>"
				+ "<td colspan='1' id='amt3'><span>AUD " + total_fees + "</span> </td></tr>"
				+ "<tr style='border: none;'><td style='border: none; background:none;text-align: right;' colspan='3' class='totalinv'>Total </td>"
				+ "<td colspan='1' ><span id='amt4'>AUD " + total_fees + "</span></td>" + "</tr></tbody></table>";

		String table = tablehead + tablebody;
		Date dateNow = new Date();
		SimpleDateFormat ddMMMyyyyFormat = new SimpleDateFormat("dd-MMM-yyyy");
		String date_to_string = ddMMMyyyyFormat.format(dateNow);
		DateFormat dateFormat = new SimpleDateFormat("YY");
		Date date = new Date();

		PassportInfo pass = reev.getPassport_info();
		String invoice_format = "INV-REV";
		String visa_type = reev.getVisainfo().getVisa_type();
		Long countofvisa = getCountofInvoicedinReevidence(visa_type, reev.getVisainfo().getClassification());
		String counts = String.format("%04d", countofvisa + 1);
		String invoice_number = reev.getPaymentinfo().getInvoice_no();
		if (null == invoice_number) {
			invoice_no = invoice_format + "-" + dateFormat.format(date) + "-" + counts;
		} else {
			invoice_no = invoice_number;
		}
		String sponsor = app.getSponsor_name();
		if (sponsor.equalsIgnoreCase("Other")) {
			sponsor = app.getSponsor_other();
		}

		Map<String, String> invoice_array = new HashMap<String, String>();
		invoice_array.put("{{sponsor}}", sponsor);
		invoice_array.put("{{name}}", pass.getSur_name() + ' ' + pass.getFirst_name() + ' ' + pass.getMiddle_name());
		invoice_array.put("{{current_date}}", date_to_string);
		invoice_array.put("{{invoice_no}}", invoice_no);
		invoice_array.put("{{content}}", table);
		invoice_array.put("<br>", "<br/>");
		invoice_array.put("align=\"bottom\">", "align=\"bottom\"/>");
		invoice_array.put("alt=\"signature\">", "alt=\"signature\"/>");
		invoice_array.put("align='bottom'>", "align='bottom'/>");
		invoice_array.put("alt='signature'>", "alt='signature'/>");
		String new_string = template;
		for (Map.Entry<String, String> entry : invoice_array.entrySet()) {
			new_string = new_string.replace(entry.getKey(), entry.getValue());
		}
		return new_string;
	}

	@Override
	public Integer getpaymentId(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		String sql = "SELECT app.payment_id FROM applicant_info app WHERE app.id =:id  ";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("id", id);
		if (query.uniqueResult() != null) {
			return (Integer) query.uniqueResult();
		} else {
			return 0;
		}
	}

	@Override
	public TemplatesInfo getTemplatebyId(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(TemplatesInfo.class);
		cr.add(Restrictions.eq("id", id));
		TemplatesInfo ut = (TemplatesInfo) cr.uniqueResult();
		return ut;
	}

	@Override
	public Long SavePassport(PassportInfo passport) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().save(passport);
		return passport.getId();
	}

	@Override
	public List<VisaTypeInfo> getVisaclassification(String visa_type) {

		String visatype = visa_type;
		Session session = sessionFactory.getCurrentSession();
		String QUERY = "SELECT  DISTINCT classification FROM visa_type  where visa_type = :visatype AND classification IS NOT NULL  ";
		System.out.println("Distinct visa types:" + QUERY);
		SQLQuery query2 = session.createSQLQuery(QUERY);

		query2.setParameter("visatype", visatype);
		List<VisaTypeInfo> rsList = query2.list();
		if (rsList.size() > 0) {
		} else {
		}

		return rsList;

	}

	@Override
	public List<VisaTypeInfo> getcategorybyclassification(String visa_type, String classification) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaTypeInfo.class);
		cr.add(Restrictions.eq("visa_type", visa_type));
		if (classification != null) {
			cr.add(Restrictions.eq("classification", classification));
		}
		List<VisaTypeInfo> visatypes = cr.list();
		return visatypes;
	}

	@Override
	public Long getVisaIdByappid(Long appid) {
		// TODO Auto-generated method stub
		Long app_id = appid;
		Session session = sessionFactory.getCurrentSession();
		String QUERY = "SELECT  visa_id FROM visa_renewals  where app_id = :appid  ";
		SQLQuery query2 = session.createSQLQuery(QUERY);
		query2.setParameter("app_id", appid);
		return null;
	}

	@Override
	public List<ReevidenceInfo> listbydate_reevidence_payment(Integer offset, Integer maxResults, Date d1, Date d2) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		java.util.Date utilDate = d1;
		java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
		java.util.Date utilDate1 = d2;
		java.sql.Date sqlDate1 = new java.sql.Date(utilDate.getTime());
		String status2 = "geninvoice";
		Date da1 = d1;
		Date da2 = d2;
		/* WORKING */ String sql = "SELECT rev.id,pass.sur_name,pass.middle_name,pass.country_name,pass.first_name,pass.passport_num,rev.reevidence_requestdate,rev.officer_name,rev.create_date,rev.status,rev.applicant_id,pay.total_amount FROM reevidence_info rev,passport_info pass,payment_info pay WHERE rev.passport_id=pass.id  AND rev.status NOT IN('geninvoice') AND rev.payment_id = pay.id AND rev.create_date BETWEEN :d1 AND :d2";
		SQLQuery query = session.createSQLQuery(sql);
		// query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		query.setParameter("d1", da1);
		query.setParameter("d2", da2);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP).setFirstResult(offset != null ? offset : 0)
				.setMaxResults(maxResults != null ? maxResults : 10);
		return query.list();

	}

	@Override
	public void setApplicantExpired() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		List<VisaInfo> vsinfo = getExpiredVisas();
		for (VisaInfo visaInfo : vsinfo) {
			visaInfo.setIs_expired(1);
			session.update(visaInfo);
		}
	}

	public List<VisaInfo> getExpiredVisas() {
		Date now = new Date();
		String nowString = df.format(now);
		Session session = sessionFactory.getCurrentSession();
		Query q = session.createQuery("from VisaInfo where expiry_date  < :date");
		// q.setDate("date", nowString);
		q.setDate("date", new Date());
		// q.setString("date", new Date());
		List<VisaInfo> visainfo = q.list();
		return visainfo;
	}

	public void checkOverStayed() {
		List<VisaInfo> expiredVisas = getExpiredVisas();
		for (VisaInfo expVisaInfo : expiredVisas) {
			Long passport_id = passportNumbyVisa(expVisaInfo.getId());
			boolean departed = isDeparted(passport_id);
			if (!departed) {
				boolean existsAlready = checkOverstayexists(passport_id, expVisaInfo.getId());
				if (!existsAlready) {
					System.out.println("Overstayed");
					OverStayedInfo overstayed = new OverStayedInfo();
					overstayed.setPassport_id(passport_id);
					overstayed.setVisa_id(expVisaInfo.getId());
					overstayed.setStatus(0);
					overstayed.setCreateDate(new Date());
					saveOverstayed(overstayed);
				}
			}
		}
	}

	public Long saveOverstayed(OverStayedInfo overstayed) {
		Session session = sessionFactory.getCurrentSession();
		session.save(overstayed);
		return overstayed.getId();
	}

	public Long passportNumbyVisa(Long visaId) {
		Session session = sessionFactory.getCurrentSession();
		Query query = session.createSQLQuery("SELECT passport_id as pid from applicant_info WHERE visa_id = " + visaId
				+ " UNION Select passport_id as pid from visa_renewals where visa_id =" + visaId + "");
		Integer passport_id = (Integer) query.uniqueResult();
		return Long.valueOf(passport_id);

	}

	public boolean isDeparted(Long passport_id) {
		boolean Departed = false;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(inOut.class);
		cr.add(Restrictions.eq("passport_id", passport_id));
		cr.add(Restrictions.eq("status", 0));
		inOut inoutInfo = (inOut) cr.setMaxResults(1).uniqueResult();
		if (inoutInfo != null) {
			Departed = true;
		}
		return Departed;
	}

	public boolean checkOverstayexists(Long passport_id, Long visa_id) {
		boolean exists = false;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(OverStayedInfo.class);
		cr.add(Restrictions.eq("passport_id", passport_id));
		cr.add(Restrictions.eq("visa_id", visa_id));
		cr.add(Restrictions.eq("status", 0));
		OverStayedInfo overstyed = (OverStayedInfo) cr.setMaxResults(1).uniqueResult();
		if (overstyed != null) {
			exists = true;
		}
		return exists;

	}

	@Override
	public List<ApplicantInfo> getApplicantInfos_byofficer_pagination(String officer, Integer offset,
			Integer maxResults) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class)
				.add(Restrictions.eq("officer_name", officer)).addOrder(Order.desc("id"))
				.setFirstResult(offset != null ? offset : 0).setMaxResults(maxResults != null ? maxResults : 100)
				.list();
	}

	@Override
	public Long count_of_officer(String officer) {
		// TODO Auto-generated method stub
		return (Long) sessionFactory.openSession().createCriteria(ApplicantInfo.class)
				.add(Restrictions.eq("officer_name", officer)).setProjection(Projections.rowCount()).uniqueResult();
	}

	@Override
	public List<ApplicantInfo> getView_Reevidence_Passport_History(
			@RequestParam(value = "passport_num") String passport) {
		// TODO Auto-generated method stub
		String passport_num = passport;
		Session session = sessionFactory.openSession();
		String sql = "SELECT DISTINCT app.status,pass.passport_num,visa.visa_number, pass.first_name,pass.sur_name, pass.gender,pass.nationality, visa.visa_type,visa.duration FROM applicant_info app, passport_info pass, visa_info visa WHERE app.visa_id = visa.id   AND pass.passport_num= :passport_num GROUP BY pass.passport_num   ";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("passport_num", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		return query.list();
	}

	@Override
	public VisaInfo visadetails(Long visaid) {
		// TODO Auto-generated method stub
		VisaInfo visainfo = (VisaInfo) sessionFactory.getCurrentSession().get(VisaInfo.class, visaid);
		return visainfo;
	}

	@Override
	public List<PassportInfo> getPassportHistory(String passport_num) {
		// TODO Auto-generated method stub
		PassportInfo passport = getPassport(passport_num);
		List<PassportInfo> passportHistory = new ArrayList<PassportInfo>();
		passportHistory.add(passport);
		while (null != passport.getPrevious_passid()) {
			Long id = passport.getPrevious_passid();
			passport = getPassportById(id);
			passportHistory.add(passport);
		}
		return passportHistory;
	}

	public PassportInfo getPassport(String passport_num) {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		cr.add(Restrictions.eq("passport_num", passport_num));
		PassportInfo passport = (PassportInfo) cr.setMaxResults(1).uniqueResult();
		return passport;

	}

	public PassportInfo getPassportById(Long id) {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		cr.add(Restrictions.eq("id", id));
		PassportInfo passport = (PassportInfo) cr.setMaxResults(1).uniqueResult();
		return passport;
	}

	public String renewPrepareVisaLetter(String template, Long passport_id, Long visa_id, Long applicant_id,
			String issued_date1, String expiry_date1, String visa_num) {
		String visaLetter = getVisaLetter(visa_id);
		RenewalInfo renewal = getRenewalbyApplicantId(applicant_id);
		if (visaLetter == null) {
			Date dateNow = new Date();
			SimpleDateFormat ddMMMyyyyFormat = new SimpleDateFormat("dd-MMM-yyyy");
			String date_to_string = ddMMMyyyyFormat.format(dateNow);
			PassportInfo passport = getPassportbyId(passport_id);
			VisaInfo visa_info = getVisabyId(visa_id);
			ApplicantInfo applicant = getApplicant(applicant_id);
			VisaTypeInfo vti = getvisatypebyId(visa_info.getCategory());
			CountryInfo coun_info = getCountrybyCode(passport.getNationality());
			Long dir_id = visa_info.getDirector_id();
			String name = "";
			String passport_num = "";
			String visa_type = "";
			String category = "";
			String duration = "";
			String duration_words = "";
			String country_name = "";
			String country_code = "";
			String create_date = "";
			String sponsor_name = "";
			String dob = "";
			String classification = "";
			String expiry_date = "";
			String issued_date = "";
			String visa_number = "";
			String visa_no = visa_num;
			name = passport.getSur_name() + " " + passport.getFirst_name() + " " + passport.getMiddle_name();
			if (passport.getPassport_num() != "") {
				passport_num = passport.getPassport_num();
			}
			if ("" != renewal.getSponsor_name() && null != renewal.getSponsor_name()) {
				sponsor_name = renewal.getSponsor_name();
				if (sponsor_name.equalsIgnoreCase("Other")) {
					sponsor_name = renewal.getSponsor_other();
				}
			}

			if (null != visa_info.getDuration()) {
				duration = String.valueOf(visa_info.getDuration());
				duration_words = NumberToWords.convert(visa_info.getDuration());
			}
			if (null != passport.getDob()) {
				dob = ddMMMyyyyFormat.format(passport.getDob());
			}

			if (coun_info.getCountry() != "") {
				country_name = coun_info.getCountry();
			}
			if (coun_info.getCountry_code() != "") {
				country_code = coun_info.getCountry_code();
			}
			if (visa_info.getVisa_type() != "") {
				visa_type = visa_info.getVisa_type();
			}
			if (null != visa_info.getVisa_number()) {
				visa_number = visa_info.getVisa_number();
			} else {
				visa_number = visa_no;
			}
			if (visa_info.getClassification() != "") {
				classification = visa_info.getClassification();
			}
			if (null == visa_info.getExpiry_date()) {
				expiry_date = expiry_date1;
			}
			if (null == visa_info.getIssued_date()) {
				issued_date = issued_date1;
			}

			if (null != visa_info.getExpiry_date()) {
				expiry_date = ddMMMyyyyFormat.format(visa_info.getExpiry_date());
			}
			if (null != visa_info.getIssued_date()) {
				issued_date = ddMMMyyyyFormat.format(visa_info.getIssued_date());
			}
			if (vti.getCategory() != "") {
				category = vti.getCategory();
			}

			// Get Director Name and Signature
			String directorName = "";
			String directorSignature = "";
			String designation = "";
			if (null == dir_id || dir_id == 0) {
				directorName = "Rajeev Keerthiyil";
				directorSignature = "signature_1.jpeg";
				designation = "DIRECTOR OF IMMIGRATION";
			} else {
				Users dir_user = getDirectorUser(dir_id);
				directorName = dir_user.getName();
				directorSignature = dir_user.getSignature();
				designation = dir_user.getDesignation();
			}
			// String img_close = "align='bottom'>";
			Map<String, String> template_array = new HashMap<String, String>();
			template_array.put("{{category}}", category);
			template_array.put("{{name}}", name);
			template_array.put("{{passport_num}}", passport_num);
			template_array.put("{{visa_type}}", visa_type);
			template_array.put("{{duration}}", duration);
			template_array.put("{{duration_words}}", duration_words);
			template_array.put("{{country_name}}", country_name);
			template_array.put("{{country_code}}", country_code);
			template_array.put("{{create_date}}", create_date);
			template_array.put("{{sponsor_name}}", sponsor_name);
			template_array.put("{{dob}}", dob);
			template_array.put("{{classification}}", classification);
			template_array.put("{{expiry_date}}", expiry_date);
			template_array.put("{{issued_date}}", issued_date);
			template_array.put("{{visa_number}}", visa_number);
			template_array.put("<br>", "<br/>");
			template_array.put("align='bottom'>", "align='bottom'/>");
			template_array.put("alt='signature'>", "alt='signature'/>");
			template_array.put("{{director_name}}", directorName);
			template_array.put("{{director_signature}}", directorSignature);
			template_array.put("{{director_designation}}", designation);
			String new_string = template;
			for (Map.Entry<String, String> entry : template_array.entrySet()) {
				new_string = new_string.replace(entry.getKey(), entry.getValue());
			}
			return new_string;
		} else {
			return visaLetter;
		}
	}

	@Override
	public Long getCancelIdByVisaid(Long visa_id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		CancelInfo result = (CancelInfo) session
				.createQuery("from CancelInfo where status='cancelled' and visa_id=" + visa_id).setMaxResults(1)
				.uniqueResult();
		if (null != result) {
			return result.getId();
		} else
			return (long) 0;
	}

	@Override
	public Integer getReevidencepaymentId(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		String sql = "SELECT rev.payment_id FROM reevidence_info rev WHERE rev.id =:id  ";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("id", id);
		if (query.uniqueResult() != null) {
			return (Integer) query.uniqueResult();
		} else {
			return 0;
		}
	}

	@Override
	public Long getCountofIssuedVisa(String visatype, String classification) {
		// TODO Auto-generated method stub

		Date date = new Date();
		int year = Calendar.getInstance().get(Calendar.YEAR);

		String type = visatype;
		String classi = classification;
		Session session = sessionFactory.openSession();
		String sql = "SELECT issuance_seq from visa_type WHERE visa_type=:type AND classification=:classi";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("type", type);
		query.setParameter("classi", classi);
		BigInteger totalCount = (BigInteger) query.setMaxResults(1).uniqueResult();
		if (totalCount.equals(BigInteger.ZERO)) {
			return (long) 0;
		} else {
			Long average = totalCount.longValue();
			return average;
		}

	}

	@Override
	public Long getCountofRenewedVisa(String visatype, String classification) {
		// TODO Auto-generated method stub
		Date date = new Date();
		int year = Calendar.getInstance().get(Calendar.YEAR);
		String type = visatype;
		String classi = classification;
		Session session = sessionFactory.openSession();
		String sql = "SELECT renewal_seq from visa_type WHERE visa_type=:type AND classification=:classi";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("type", type);
		query.setParameter("classi", classi);
		BigInteger totalCount = (BigInteger) query.setMaxResults(1).uniqueResult();
		if (totalCount.equals(BigInteger.ZERO)) {
			return (long) 0;
		} else {
			Long average = totalCount.longValue();
			return average;
		}
	}

	@Override
	public Long getCountofInvoicedinIssued() {
		// TODO Auto-generated method stub
		Date date = new Date();
		int year = Calendar.getInstance().get(Calendar.YEAR);
		Session session = sessionFactory.openSession();
		String sql = "SELECT COUNT(*) FROM payment_info pay WHERE pay.is_invoiced='1'  AND YEAR(pay.create_date) =:year ";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("year", year);
		BigInteger totalCount = (BigInteger) query.setMaxResults(1).uniqueResult();
		if (totalCount.equals(BigInteger.ZERO)) {
			return (long) 0;
		} else {
			Long average = totalCount.longValue();
			return average;
		}
	}

	@Override
	public Long getCountofInvoicedinIssued2(String visatype, String classification) {
		Date date = new Date();
		int year = Calendar.getInstance().get(Calendar.YEAR);
		if (visatype.startsWith("R")) {
			visatype = "Resident visa";
		}
		if (visatype.startsWith("S")) {
			visatype = "Special purpose visa";
		}
		String type = visatype;
		String classi = classification;
		Session session = sessionFactory.openSession();
		// String sql="SELECT COUNT(*) FROM visa_renewals renew JOIN visa_info visa ON
		// renew.visa_id=visa.id WHERE renew.status IN('renewed') AND visa.visa_type
		// =:type AND visa.classification =:classi AND YEAR(renew.create_date) =:year ";
		String sql = "SELECT MAX(invoice_seq) from visa_type WHERE visa_type like '%" + visatype
				+ "%' AND classification=:classi";

		// String sql="SELECT COUNT(*) FROM reevidence_info rev JOIN visa_info visa ON
		// rev.re_visaid=visa.id WHERE rev.status NOT IN('check') AND visa.visa_type
		// =:type AND visa.classification =:classi AND YEAR(rev.create_date) =:year ";
		SQLQuery query = session.createSQLQuery(sql);
		// query.setParameter("type", type);
		query.setParameter("classi", classi);
		// query.setParameter("year", year);

		BigInteger totalCount = (BigInteger) query.setMaxResults(1).uniqueResult();
		if (totalCount.equals(BigInteger.ZERO)) {
			return (long) 0;
		} else {
			Long average = totalCount.longValue();
			return average;
		}

	}

	@Override
	public Long getCountofInvoicedinRenewed2(String visatype, String classification) {
		// TODO Auto-generated method stub
		int year = Calendar.getInstance().get(Calendar.YEAR);
		String type = visatype;
		String classi = classification;
		Session session = sessionFactory.openSession();
		String sql = "select count(*) from visa_renewals renew " + "join visa_info visa on renew.visa_id=visa.id "
				+ "join payment_info pi on renew.payment_id=pi.id "
				+ "where renew.status NOT IN('check_eligibility','re_geninvoice','need_dtl_initial') AND "
				+ "visa.visa_type=:type AND visa.classification=:classi AND visa.fee_waiver=0 AND pi.is_invoiced=1 AND YEAR(renew.create_date) =:year";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("type", type);
		query.setParameter("classi", classi);
		query.setParameter("year", year);
		BigInteger totalCount = (BigInteger) query.setMaxResults(1).uniqueResult();
		if (totalCount.equals(BigInteger.ZERO)) {
			return (long) 0;
		} else {
			Long average = totalCount.longValue();
			return average;
		}
	}

	@Override
	public Long getCountofInvoicedinReevidence(String visatype, String classification) {
		// TODO Auto-generated method stub
		int year = Calendar.getInstance().get(Calendar.YEAR);
		Session session = sessionFactory.openSession();
		String sql = "SELECT COUNT(*) FROM reevidence_info rev WHERE rev.status NOT IN('reevidence_check_eligibility','geninvoice')  AND  YEAR(rev.create_date) =:year ";
		SQLQuery query = session.createSQLQuery(sql);
		query.setParameter("year", year);
		BigInteger totalCount = (BigInteger) query.setMaxResults(1).uniqueResult();

		if (totalCount.equals(BigInteger.ZERO)) {
			return (long) 0;
		} else {
			Long average = totalCount.longValue();
			System.out.println("Average is :" + average);
			return average;
		}
	}

	@Override
	public List<ApplicantInfo> CheckActiveVisa(String passno) {
		// TODO Auto-generated method stub
		String passport_num = passno;
		Session session = sessionFactory.getCurrentSession();
		String sql5 = "SELECT pass.rev_id,pass.id,app.email,pass.middle_name,app.phone,pass.country_name,pass.passport_num,pass.sur_name,pass.first_name,pass.address,pass.dob,pass.gender,pass.nationality,pass.app_id,visa.visa_number,visa.is_expired,visa.issued_date,UNIX_TIMESTAMP(visa.expiry_date) as expiry_date,visa.is_cancelled,visa.is_renewed FROM passport_info pass,applicant_info app,visa_info visa WHERE   pass.passport_num =:passport_num AND app.visa_id=visa.id AND app.passport_id=pass.id AND visa.is_expired !=1 AND visa.is_renewed !=1 AND visa.is_cancelled !=1 AND app.status='issued'"
				+ "Union SELECT pass.rev_id,pass.id,app.email,pass.middle_name,app.phone,pass.country_name,pass.passport_num,pass.sur_name,pass.first_name,pass.address,pass.dob,pass.gender,pass.nationality,pass.app_id,visa.visa_number,visa.is_expired,visa.issued_date,UNIX_TIMESTAMP(visa.expiry_date) as expiry_date,visa.is_cancelled,visa.is_renewed FROM passport_info pass,applicant_info app,visa_info visa,visa_renewals re WHERE  re.applicant_id =app.id  and pass.passport_num =:passport_num2  AND re.visa_id=visa.id AND re.passport_id=pass.id  AND visa.is_expired !=1 AND visa.is_renewed !=1 AND visa.is_cancelled !=1 AND re.status='renewed'";
		SQLQuery query = session.createSQLQuery(sql5);
		query.setParameter("passport_num", passport_num);
		query.setParameter("passport_num2", passport_num);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		@SuppressWarnings("unchecked")
		List<ApplicantInfo> appDetails = query.list();
		return appDetails;
	}

	/**
	 * Checks Visa Number exists. Accepts visanumber as String Returns true or false
	 */
	@Override
	public boolean checkVisanoExists(String visaNo) {
		// TODO Auto-generated method stub
		boolean exists = false;

		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaInfo.class);
		cr.add(Restrictions.eq("visa_number", visaNo));
		VisaInfo visa = (VisaInfo) cr.setMaxResults(1).uniqueResult();
		if (visa != null) {
			exists = true;
		}
		return exists;
	}

	@Override
	public int updateSequences(String visaType, String classification, String sequenceType) {
		// TODO Auto-generated method stub
		String colSequence = sequenceType;
		Session session = sessionFactory.getCurrentSession();
		String query = "Update VisaTypeInfo set " + colSequence + "=(" + colSequence
				+ "+1) WHERE classification=:classification and visa_type=:visaType";
		Query hqlQuery = session.createQuery(query);
		// hqlQuery.setParameter("sequenceType", sequenceType);
		hqlQuery.setParameter("classification", classification);
		hqlQuery.setParameter("visaType", visaType);
		int status = hqlQuery.executeUpdate();
		return status;
	}

	@Override
	public boolean checkInvoiceExists(String invoiceNo) {
		// TODO Auto-generated method stub
		boolean exists = false;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PaymentInfo.class);
		cr.add(Restrictions.eq("invoice_no", invoiceNo));
		PaymentInfo payment = (PaymentInfo) cr.setMaxResults(1).uniqueResult();
		if (payment != null) {
			exists = true;
		}
		return exists;
	}

	@Override
	public int isInvoicedIssuance(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		String sql5 = "select pay.is_invoiced  from applicant_info app join payment_info pay on app.payment_id=pay.id where app.id=:appid ";
		SQLQuery query = session.createSQLQuery(sql5);
		query.setParameter("appid", id);
		return (int) query.setMaxResults(1).uniqueResult();

	}

	@Override
	public int isInvoicedRenewal(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		String sql5 = "select pay.is_invoiced  from visa_renewals renew join payment_info pay on renew.payment_id=pay.id where renew.id=:renewid ";
		SQLQuery query = session.createSQLQuery(sql5);
		query.setParameter("renewid", id);
		return (int) query.setMaxResults(1).uniqueResult();
	}

	@Override
	public int isInvoicedReevidence(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		String sql5 = "select pay.is_invoiced  from reevidence_info rev join payment_info pay on rev.payment_id=pay.id where rev.id=:revid ";
		SQLQuery query = session.createSQLQuery(sql5);
		query.setParameter("revid", id);
		return (int) query.setMaxResults(1).uniqueResult();
	}

	@Override
	public List<ApplicantInfo> getApplicantSearchResult(String searchValue, String filterBy) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(ApplicantInfo.class, "applicant");
		if (filterBy.equals("visa_number")) {
			cr.createCriteria("applicant.visainfo", "visa");
			cr.add(Restrictions.like("visa." + filterBy, searchValue.toLowerCase() + "%"));
		} else {
			cr.createCriteria("applicant.passport_info", "passport");
			cr.add(Restrictions.like("passport." + filterBy, searchValue.toLowerCase() + "%"));
		}
		List<ApplicantInfo> searchResults = cr.list();
		return searchResults;
	}

	@Override
	public boolean deleteReceipt(Long id) {
		// return false;

		// TODO Auto-generated method stub
		boolean del = false;
		Session session = sessionFactory.getCurrentSession();
		String sql3 = "update payment_info set receipt= null where id =:id";
		SQLQuery query = session.createSQLQuery(sql3);
		query.setParameter("id", id);
		// query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		int deleted = query.executeUpdate();
		if (deleted >= 1) {
			del = true;
		}
		return del;
	}

	@Override
	public List<CancelInfo> getInProgressCancelVisa(Long passid) {
		// TODO Auto-generated method stub
		String status = "issued";
		String status1 = "Rejected";
		String status2 = "cancelled";

		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CancelInfo.class);
		cr.add(Restrictions.ne("status", status));
		cr.add(Restrictions.ne("status", status1));
		cr.add(Restrictions.ne("status", status2));
		cr.add(Restrictions.eq("passport_id", passid));
		List<CancelInfo> app = cr.list();
		return app;
	}

	@Override
	public List<ReevidenceInfo> getInProgressReevidanceVisa(Long passid) {
		Session session = sessionFactory.getCurrentSession();
		String query = "SELECT rev.id,rev.create_date,rev.officer_name,pass.sur_name,pass.middle_name,pass.country_name,pass.first_name,pass.passport_num,rev.reevidence_requestdate ,rev.status,rev.applicant_id FROM "
				+ "reevidence_info rev,visa_info vi,passport_info pass "
				+ "WHERE rev.re_visaid=vi.id AND rev.passport_id=pass.id AND rev.status not in ('reevidenced','rejected','cancelled') AND vi.is_cancelled!=1 AND vi.renewal!= true AND vi.is_expired!=1 AND pass.id="
				+ passid;

		Query sql = session.createSQLQuery(query);
		sql.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		return sql.list();
	}

	@Override
	public List<RenewalInfo> getInProgressRenewVisa(Long passid) {
		// TODO Auto-generated method stub
		String status = "renewed";
		String status1 = "Rejected";
		String status2 = "cancelled";

		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(RenewalInfo.class);
		cr.add(Restrictions.ne("status", status));
		cr.add(Restrictions.ne("status", status1));
		cr.add(Restrictions.ne("status", status2));
		cr.add(Restrictions.eq("passport_id", passid)).createCriteria("visainfo", "visa");
		cr.add(Restrictions.ne("visa.is_cancelled", 1));
		cr.add(Restrictions.ne("visa.renewal", true));
		cr.add(Restrictions.ne("visa.is_expired", 1));
		List<RenewalInfo> app = cr.list();
		return app;
	}

	@Override
	public List<ApplicantInfo> getInProgressVisa(Long passid) {
		// TODO Auto-generated method stub
		String status = "issued";
		String status1 = "Rejected";
		String status2 = "cancelled";

		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(ApplicantInfo.class);
		cr.add(Restrictions.ne("status", status));
		cr.add(Restrictions.ne("status", status1));
		cr.add(Restrictions.ne("status", status2));
		cr.add(Restrictions.ne("is_inactive", 1)).createCriteria("passport_info", "passport");
		cr.add(Restrictions.eq("passport.id", passid)).createCriteria("visainfo", "visa");
		cr.add(Restrictions.ne("visa.is_cancelled", 1));
		cr.add(Restrictions.ne("visa.renewal", true));
		cr.add(Restrictions.ne("visa.is_expired", 1));
		List<ApplicantInfo> app = cr.list();
		System.out.println("applicant" + app.size());
		return app;
	}

	@Override
	public List<ApplicantInfo> getApplicantInfos_byofficerAndStaus_pagination(String officer, String status,
			Integer offset, Integer maxResults) {
		// TODO Auto-generated method stub
		return (List<ApplicantInfo>) sessionFactory.getCurrentSession().createCriteria(ApplicantInfo.class)
				.add(Restrictions.eq("officer_name", officer)).add(Restrictions.eq("status", status))
				.addOrder(Order.desc("id")).setFirstResult(offset != null ? offset : 0)
				.setMaxResults(maxResults != null ? maxResults : 100).list();
	}

	@Override
	public Long count_of_officer_and_status(String status, String officer) {
		// TODO Auto-generated method stub
		return (Long) sessionFactory.openSession().createCriteria(ApplicantInfo.class)
				.add(Restrictions.eq("officer_name", officer)).add(Restrictions.eq("status", status))
				.setProjection(Projections.rowCount()).uniqueResult();
	}

	public Users getDirectorUser(Long dir_id) {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(Users.class);
		cr.add(Restrictions.eq("id", dir_id));
		Users user = (Users) cr.setMaxResults(1).uniqueResult();
		return user;
	}

	public String getVisaLetter(Long visa_id) {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaInfo.class);
		cr.add(Restrictions.eq("id", visa_id));
		VisaInfo visa = (VisaInfo) cr.setMaxResults(1).uniqueResult();
		// Users user = (Users) cr.setMaxResults(1).uniqueResult();
		return visa.getVisa_letter();
	}

	public void saveGeneratedVisaLetter(String visa_letter, Long visa_id) {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaInfo.class);
		cr.add(Restrictions.eq("id", visa_id));
		VisaInfo visa = (VisaInfo) cr.setMaxResults(1).uniqueResult();
		visa.setVisa_letter(visa_letter);
		session.update(visa);

	}

	public String getInvoiceLetter(Long payment_id) {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PaymentInfo.class);
		cr.add(Restrictions.eq("id", payment_id));
		PaymentInfo payment = (PaymentInfo) cr.setMaxResults(1).uniqueResult();
		return payment.getInvoice_letter();

	}

	public void saveGeneratedInvoiceLetter(String invoiceLetter, Long payment_id) {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PaymentInfo.class);
		cr.add(Restrictions.eq("id", payment_id));
		PaymentInfo payment = (PaymentInfo) cr.setMaxResults(1).uniqueResult();
		payment.setInvoice_letter(invoiceLetter);
		session.update(payment);

	}

	@Override
	public RenewalInfo getRenewalbyApplicantId(Long id) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(RenewalInfo.class);
		cr.add(Restrictions.eq("applicant_id", id));
		RenewalInfo ut = (RenewalInfo) cr.setMaxResults(1).uniqueResult();
		return ut;
	}

	public void saveExistingVisaLetterIssuance() {

		String in_type = "new";
		// List<ApplicantInfo> allapplicant = getissuedApplicants();
		List<ApplicantInfo> allapplicant = getApplicantInfos();
		// int i=1000;
		for (Iterator iterator = allapplicant.iterator(); iterator.hasNext();) {
			ApplicantInfo applicantInfo = (ApplicantInfo) iterator.next();
			if (applicantInfo.getId() < 2000) {
				if (applicantInfo.getId() == 0) {
					break;
				}
				if (null != applicantInfo.getPaymentinfo() && null != applicantInfo.getStatus()) {

					if (null == applicantInfo.getPaymentinfo().getInvoice_letter()) {
						// String invoice_template = prepareInvoiceTemplate(String template,
						// ApplicantInfo app, String in_type);
						TemplatesInfo template = getTemplatebyName("invoice_template");
						String invoice_letter = prepareInvoiceTemplate(template.getTemplate(), applicantInfo, in_type);
						if (applicantInfo.getPaymentinfo().getIs_invoiced() == 1) {
							saveGeneratedInvoiceLetter(invoice_letter, applicantInfo.getPaymentinfo().getId());
						}
					}
				}
			}
		}
	}

	public void saveExistingVisaLetterRenewal() {
		// List<RenewalInfo> allRenewals = getRenewedRenewals();
		List<RenewalInfo> allRenewals = renewalservice.listRenewals();
		for (Iterator iterator = allRenewals.iterator(); iterator.hasNext();) {
			RenewalInfo renewalInfo = (RenewalInfo) iterator.next();
			if (null != renewalInfo.getPaymentinfo() && null != renewalInfo.getStatus()) {

				if (null == renewalInfo.getPaymentinfo().getInvoice_letter()) {
					TemplatesInfo template = getTemplatebyName("invoice_template");
					ApplicantInfo app = getApplicant(renewalInfo.getApplicant_id());
					String invoice_letter = renewalservice.prepareInvoiceTemplateRenewal(template.getTemplate(), app,
							renewalInfo);
					if (renewalInfo.getPaymentinfo().getIs_invoiced() == 1) {
						saveGeneratedInvoiceLetter(invoice_letter, renewalInfo.getPaymentinfo().getId());
					}
				}
			}
		}
	}

	public void saveExistingReevidenceLetter() {
		List<ReevidenceInfo> allreevidence = getReevidence();
		// List<ReevidenceInfo> allreevidence=renewalservice.listofReevidence();
		for (Iterator iterator = allreevidence.iterator(); iterator.hasNext();) {
			ReevidenceInfo reevidenceInfo = (ReevidenceInfo) iterator.next();
			VisaInfo vti = visadetails(reevidenceInfo.getRe_visaid());
			if (null != reevidenceInfo.getPaymentinfo() && null != reevidenceInfo.getStatus()) {

				if (null == reevidenceInfo.getPaymentinfo().getInvoice_letter()) {
					TemplatesInfo template = getTemplatebyName("invoice_template");
					ApplicantInfo app = getApplicant(reevidenceInfo.getApplicant_id());
					String invoice_letter = prepareReevidenceInvoiceTemplate(template.getTemplate(), reevidenceInfo,
							app);
					if (reevidenceInfo.getPaymentinfo().getIs_invoiced() == 1) {
						System.out.println("inside is invoiced ");
						saveGeneratedInvoiceLetter(invoice_letter, reevidenceInfo.getPaymentinfo().getId());
					}
				}
			}
		}
	}

	public List<ApplicantInfo> getissuedApplicants() {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(ApplicantInfo.class);
		cr.add(Restrictions.eq("status", "issued"));
		List<ApplicantInfo> applicantinfos = (List<ApplicantInfo>) cr.list();
		return applicantinfos;
	}

	public List<RenewalInfo> getRenewedRenewals() {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(RenewalInfo.class);
		cr.add(Restrictions.eq("status", "renewed"));
		List<RenewalInfo> renewalInfo = cr.list();
		return renewalInfo;
	}

	public List<ReevidenceInfo> getReevidence() {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(ReevidenceInfo.class);
		// cr.add(Restrictions.eq("status","reevidenced"));
		List<ReevidenceInfo> reevidenceInfo = cr.list();
		return reevidenceInfo;
	}

	@Override
	public RenewalInfo setSponsorToRenewal() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria criteria = session.createCriteria(RenewalInfo.class);
		@SuppressWarnings("unchecked")
		RenewalInfo passdet = (RenewalInfo) criteria.list();
		return passdet;
	}

	@Override
	public List<PaymentInfo> setinvoice() {
		// TODO Auto-generated method stub
		BigDecimal fee = new BigDecimal(20);
		Session session = sessionFactory.getCurrentSession();
		Criteria criteria = session.createCriteria(PaymentInfo.class);
		criteria.add(Restrictions.eq("total_amount", fee));
		criteria.add(Restrictions.ne("is_special_fee", true));
		@SuppressWarnings("unchecked")
		List<PaymentInfo> pay = criteria.list();
		return pay;

	}

	@Override
	public void updatePaymentinfo(PaymentInfo pay) {
		// TODO Auto-generated method stub
		sessionFactory.getCurrentSession().update(pay);

	}

	@Override
	public List<RenewalInfo> CheckstatusOfRenewal(int id) {
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(RenewalInfo.class);

		cr.add(Restrictions.eq("id", id)).createCriteria("visainfo", "visa");
		cr.add(Restrictions.ne("visa.is_cancelled", 1));
		cr.add(Restrictions.ne("visa.renewal", true));
		List<RenewalInfo> app = cr.list();
		// System.out.println("Applicant"+app.size());
		return app;

		// return sql.list();
	}

	@Override
	public List<CancelInfo> CheckstatusOfCancel(int id) {
		Session session = sessionFactory.getCurrentSession();
		String query = "from CancelInfo where applicant_id=" + id;
		Query sql = session.createQuery(query);
		// sql.setParameter(0, id);
		// sql.setParameter(1, status);

		return sql.list();
	}

	@Override
	public List<ReevidenceInfo> CheckstatusOfReevidence(int id) {
		// TODO Auto-generated method stub
		// String status="issued";
		Session session = sessionFactory.getCurrentSession();
		String query = "from ReevidenceInfo where applicant_id=" + id;
		Query sql = session.createQuery(query);
		// sql.setParameter(0, id);
		// sql.setParameter(1, status);

		return sql.list();
	}

	public void SetExpiredVisa() {

		Session session = sessionFactory.getCurrentSession();
		Date now = new Date();
		DateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
		String formateddate = dft.format(now);
		String query = "update visa_info set is_expired=1 where is_expired=0 and expiry_date < '" + formateddate + "'";
		int visa = session.createSQLQuery(query).executeUpdate();

	}

}
