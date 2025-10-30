package com.nauru.visa.daoImpl;

import java.sql.SQLException;
import java.util.List;

import javax.annotation.Resource;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.CriteriaSpecification;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.nauru.visa.dao.AuthenticationDao;
import com.nauru.visa.models.*;

@Repository("authenticationdao")
public class AuthenticationDaoImpl implements AuthenticationDao {

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	protected Session getSession() {
		return sessionFactory.openSession();
	}

	@Override
	public Long checkLogin(String username, String password) throws SQLException {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		boolean userFound = false;
		String SQL_QUERY = " from Users o where o.email=? and o.password=?";

		Query query = session.createQuery(SQL_QUERY);
		query.setParameter(0, username);
		query.setParameter(1, password);
		@SuppressWarnings("unchecked")
		List<Users> list = query.list();

		Long id = null;

		if ((list != null) && (list.size() > 0)) {
			userFound = true;
			id = list.get(0).getId();
		}

		session.close();

		return id;
	}

	@Override
	public Users getUser(Long id) {
		// TODO Auto-generated method stub
		Users user = (Users) sessionFactory.getCurrentSession().get(Users.class, id);
		return user;
	}

	@Override
	public Long add_user(Users user) {
		sessionFactory.getCurrentSession().saveOrUpdate(user);
		return user.getId();
	}

	@Override
	public Roles get_role(Long id) {
		Roles role = (Roles) sessionFactory.getCurrentSession().get(Roles.class, id);
		return role;
	}

	@Override
	public boolean checkEmailExists(String email) {
		Session session = sessionFactory.getCurrentSession();
		boolean is_email = false;
		String QUERY = "from Users o where o.email=?";
		Query query = session.createQuery(QUERY);
		query.setParameter(0, email);
		List user = query.list();
		if (user != null && user.size() > 0) {
			is_email = true;
		}
		return is_email;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Roles> allRoles() {
		// TODO Auto-generated method stub
		return (List<Roles>) sessionFactory.getCurrentSession().createCriteria(Roles.class).list();
	}

	@Override
	public List<CountryInfo> getAllCountries(String value) {
		// TODO Auto-generated method stub
		System.out.println("Value from Dao is" + value);
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CountryInfo.class);
		cr.add(Restrictions.like("country", value.toLowerCase() + "%"));
		List<CountryInfo> countries = cr.list();
		return countries;
	}

	@Override
	public List<CountryInfo> getCountryListempty(String value) {
		// TODO Auto-generated method stub

		String country = value;
		Session session = sessionFactory.getCurrentSession();
		// Criteria cr = session.createCriteria(CountryInfo.class);
		String sql1 = "SELECT country FROM countries where country=:country";
		SQLQuery query = session.createSQLQuery(sql1);
		query.setParameter("country", country);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		// cr.add(value.toLowerCase()+"%");
		@SuppressWarnings("unchecked")
		List<CountryInfo> countries = query.list();
		return countries;

	}

	@Override
	public boolean isCountryValid(String country) {
		// TODO Auto-generated method stub
		boolean found = false;
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CountryInfo.class);
		// cr.add(Restrictions.eq("passport_num", passport_num)).uniqueResult();
		cr.add(Restrictions.eq("country_code", country));
		CountryInfo coun = (CountryInfo) cr.uniqueResult();
		// PassportInfo passportInfo = (PassportInfo) cr.list();
		if (coun != null) {
			found = true;
		}
		return found;
	}

	@Override
	public List<PassportInfo> getPassNo(String value) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(PassportInfo.class);
		// PassportInfo passu=(PassportInfo) cr.uniqueResult();
		Long id = (long) 1;
		// cr.add(Restrictions.isNull("rev_id"));
		cr.add(Restrictions.like("passport_num", value.toLowerCase() + "%"));
		@SuppressWarnings("unchecked")
		List<PassportInfo> pass_no = cr.list();
		return pass_no;
	}

	@Override
	public List<ApplicantInfo> SearchAuto(String value) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(ApplicantInfo.class);
		Disjunction or = Restrictions.disjunction();
		or.add(Restrictions.like("passport_num", value));
		or.add(Restrictions.like("visa_number", value));
		cr.add(or);
		return null;
	}

	@Override
	public List<String> getNames() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		/*
		 * Criteria cr=session.createCriteria(Users.class)
		 * .setProjection(Projections.projectionList()
		 * .add(Projections.property("name"), "name"))
		 * .setResultTransformer(Transformers.aliasToBean(Users.class));
		 */

		String sql1 = "SELECT name FROM users";
		SQLQuery query = session.createSQLQuery(sql1);
		query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		// cr.add(value.toLowerCase()+"%");
		@SuppressWarnings("unchecked")
		List<String> name = query.list();

		return name;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Users> getNamesof(String users, Integer id) {
		// TODO Auto-generated method stub

		int idd = id.intValue();
		System.out.println("current user in getNamesof" + users + "id" + id);

		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(Users.class);
		cr.add(Restrictions.ne("name", users));
		// cr.add(Restrictions.ne("role_id",new Long(5)));
		cr.add(Restrictions.ne("role_id", new Long(id)));
		cr.add(Restrictions.ne("role_id", new Long(6)));
		@SuppressWarnings("unchecked")
		List<Users> username = cr.list();
		return username;

		// return (List<Users>)
		// sessionFactory.getCurrentSession().createCriteria(Users.class,users).list();

	}

	@Override
	public List<Users> getNamesof() {
		// TODO Auto-generated method stub

		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(Users.class);

		@SuppressWarnings("unchecked")
		List<Users> username = cr.list();
		return username;

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<String> getSearch(String value) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		// String sqlsearch="SELECT UNIQUE visa.visa_number,pass.passport_num FROM
		// visa_info visa,passport_info pass WHERE visa.visa_number OR pass.passport_num
		// like +value+'%' ";
		String sqlsaerch = "SELECT visa.visa_number, pass.passport_num FROM visa_info visa, passport_info pass WHERE visa.visa_number LIKE 'q%' OR pass.passport_num LIKE 'q%' ";
		SQLQuery query = session.createSQLQuery(sqlsaerch);
		// query.setResultTransformer(Criteria.ALIAS_TO_ENTITY_MAP);
		// List<String> searchbyquery=query.list();
		return query.list();

	}

	@Override
	public List<VisaInfo> getVisaNo(String value) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(VisaInfo.class);
		// PassportInfo passu=(PassportInfo) cr.uniqueResult();
		cr.add(Restrictions.like("visa_number", value.toLowerCase() + "%"));
		// cr.uniqueResult();
		cr.add(Restrictions.eq("is_cancelled", 0));
		@SuppressWarnings("unchecked")
		List<VisaInfo> pass_no = cr.list();
		return pass_no;
	}

	@Override
	public CountryInfo getCountry(String Country) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		Criteria cr = session.createCriteria(CountryInfo.class);
		// cr.add(Restrictions.eq("passport_num", passport_num)).uniqueResult();
		cr.add(Restrictions.eq("country", Country));
		CountryInfo coun = (CountryInfo) cr.uniqueResult();
		return coun;
	}

}
