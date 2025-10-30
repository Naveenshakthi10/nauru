package com.nauru.visa.daoImpl;

import java.math.BigInteger;
import java.util.List;

import javax.annotation.Resource;

import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.transform.Transformers;
import org.hibernate.type.IntegerType;
import org.hibernate.type.LongType;

import com.nauru.visa.dao.DashboardDao;
import com.nauru.visa.models.Dashboardmapper;

public class DashboardDaoImpl implements DashboardDao {

	@Resource(name = "sessionFactory")
	protected SessionFactory sessionFactory;

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	protected Session getSession() {
		return sessionFactory.openSession();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Dashboardmapper> IssuedVisaCount(String year) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();

		// String hqlUpdate = "SELECT YEAR(a.create_date) AS year, MONTH(a.create_date)
		// AS month, COUNT(DISTINCT a.id) as count FROM applicant_info a Join visa_info
		// v On a.visa_id=v.id WHERE status IN('issued') GROUP BY year, month";
		String hqlUpdate = "SELECT YEAR(v.issued_date) AS year, MONTH(v.issued_date) AS month, COUNT(DISTINCT v.id) as count FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE a.status IN('issued') AND YEAR(v.issued_date)='"
				+ year + "' GROUP BY year, month";
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		Query.setResultTransformer(Transformers.aliasToBean(Dashboardmapper.class));
		// List<String> list = Query.list();
		Query.addScalar("year", LongType.INSTANCE);
		Query.addScalar("month", IntegerType.INSTANCE);
		Query.addScalar("count", LongType.INSTANCE);
		List<Dashboardmapper> dbmapper = (List<Dashboardmapper>) Query.list();
		return dbmapper;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Dashboardmapper> IssuedRenewalVisaCount(String year) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();

		// String hqlUpdate = "SELECT YEAR(a.create_date) AS year, MONTH(a.create_date)
		// AS month, COUNT(DISTINCT a.id) as count FROM applicant_info a Join visa_info
		// v On a.visa_id=v.id WHERE status IN('issued') GROUP BY year, month";
		String hqlUpdate = "SELECT YEAR(v.issued_date) AS year, MONTH(v.issued_date) AS month, COUNT(DISTINCT v.id) as count FROM visa_info v JOIN visa_renewals a ON a.visa_id = v.id WHERE a.status IN('renewed') AND YEAR(v.issued_date)='"
				+ year + "' GROUP BY year, month";
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		Query.setResultTransformer(Transformers.aliasToBean(Dashboardmapper.class));
		// List<String> list = Query.list();
		Query.addScalar("year", LongType.INSTANCE);
		Query.addScalar("month", IntegerType.INSTANCE);
		Query.addScalar("count", LongType.INSTANCE);
		List<Dashboardmapper> dbmapper = (List<Dashboardmapper>) Query.list();
		return dbmapper;
	}

	@Override
	public List<String> countByType() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Dashboardmapper> getVisaCountByType(String visa_type, String year) {
		Session session = sessionFactory.openSession();

		String hqlUpdate = "SELECT YEAR(v.issued_date) AS year, MONTH(v.issued_date) AS month, COUNT(DISTINCT v.id) as count"
				+ " FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE a.status IS NOT NULL AND v.visa_type like '%"
				+ visa_type + "%'" + " AND YEAR(v.issued_date)='" + year + "' GROUP BY year, month";
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		Query.setResultTransformer(Transformers.aliasToBean(Dashboardmapper.class));
		Query.addScalar("year", LongType.INSTANCE);
		Query.addScalar("month", IntegerType.INSTANCE);
		Query.addScalar("count", LongType.INSTANCE);

		List<Dashboardmapper> dbmapper = (List<Dashboardmapper>) Query.list();

		return dbmapper;
	}

	@Override
	public List<Dashboardmapper> getVisaCountByTypeRenewal(String visa_type, String year) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();

		String hqlUpdate = "SELECT YEAR(v.issued_date) AS year, MONTH(v.issued_date) AS month, COUNT(DISTINCT v.id) as count"
				+ " FROM visa_info v JOIN visa_renewals a ON a.visa_id = v.id WHERE a.status IS NOT NULL AND v.visa_type like '%"
				+ visa_type + "%'" + " AND YEAR(v.issued_date)='" + year + "' GROUP BY year, month";
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		// Query.setParameter("visa_type", visa_type);
		Query.setResultTransformer(Transformers.aliasToBean(Dashboardmapper.class));
		// List<String> list = Query.list();
		Query.addScalar("year", LongType.INSTANCE);
		Query.addScalar("month", IntegerType.INSTANCE);
		Query.addScalar("count", LongType.INSTANCE);

		List<Dashboardmapper> dbmapper = (List<Dashboardmapper>) Query.list();

		return dbmapper;
	}

	@Override
	public List<Dashboardmapper> getVisaCountbyclass(String visa_type, String classification, String year) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		String type = visa_type;
		Session session = sessionFactory.openSession();
		String hqlUpdate = "";
		/*
		 * if(classification.equals("other")){ hqlUpdate =
		 * "SELECT YEAR(v.issued_date) AS year, MONTH(v.issued_date) AS month, COUNT(DISTINCT a.id) as count"
		 * +" FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%"
		 * +visa_type+"%'  AND v.classification like '%"+classification+"%'"
		 * +" or v.classification like '%business%' or v.classification like '%other%' or v.classification IS NULL AND YEAR(v.issued_date)='"
		 * +year+"'"; //SQLQuery Query = session.createSQLQuery(hqlUpdate); }else{
		 */
		hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
				+ " FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%"
				+ visa_type + "%'  AND v.classification like '%" + classification + "%'" + " AND YEAR(v.issued_date)='"
				+ year + "' GROUP BY year, month";

		// }
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		// Query.setParameter("visa_type",type);
		// Query.setParameter("classification", classification);
		Query.setResultTransformer(Transformers.aliasToBean(Dashboardmapper.class));
		// List<String> list = Query.list();
		Query.addScalar("year", LongType.INSTANCE);
		Query.addScalar("month", IntegerType.INSTANCE);
		Query.addScalar("count", LongType.INSTANCE);
		if (Query.list().size() > 0) {

		}
		List<Dashboardmapper> dbmapper = (List<Dashboardmapper>) Query.list();
		return dbmapper;
	}

	@Override
	public List<Dashboardmapper> getVisaCountbyclassRenewal(String visa_type, String classification, String year) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		String type = visa_type;
		Session session = sessionFactory.openSession();
		String hqlUpdate = "";
		/*
		 * if(classification.equals("other")){ hqlUpdate =
		 * "SELECT YEAR(v.issued_date) AS year, MONTH(v.issued_date) AS month, COUNT(DISTINCT a.id) as count"
		 * +" FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%"
		 * +visa_type+"%'  AND v.classification like '%"+classification+"%'"
		 * +" or v.classification like '%business%' or v.classification like '%other%' or v.classification IS NULL AND YEAR(v.issued_date)='"
		 * +year+"'"; //SQLQuery Query = session.createSQLQuery(hqlUpdate); }else{
		 */
		hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
				+ " FROM visa_info v JOIN visa_renewals a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%"
				+ visa_type + "%'  AND v.classification like '%" + classification + "%'" + " AND YEAR(v.issued_date)='"
				+ year + "' GROUP BY year, month";

		// }
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		// Query.setParameter("visa_type",type);
		// Query.setParameter("classification", classification);
		Query.setResultTransformer(Transformers.aliasToBean(Dashboardmapper.class));
		// List<String> list = Query.list();
		Query.addScalar("year", LongType.INSTANCE);
		Query.addScalar("month", IntegerType.INSTANCE);
		Query.addScalar("count", LongType.INSTANCE);
		if (Query.list().size() > 0) {

		}
		List<Dashboardmapper> dbmapper = (List<Dashboardmapper>) Query.list();
		return dbmapper;
	}

	@Override
	@SuppressWarnings("unchecked")
	public Long getaverageCounttype(String visa_type, String year) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		String queryTotalCount = "SELECT COUNT(DISTINCT v.id) as count FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE a.status IN('issued') AND YEAR(v.issued_date)='"
				+ year + "'";
		String queryTotalByType = "SELECT  COUNT(DISTINCT v.id) as count FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE a.status IS NOT NULL AND v.visa_type like '%"
				+ visa_type + "%' AND YEAR(v.issued_date)='" + year + "'";
		SQLQuery total_Query = session.createSQLQuery(queryTotalCount);
		SQLQuery totalType_Query = session.createSQLQuery(queryTotalByType);
		BigInteger totalCount = (BigInteger) total_Query.setMaxResults(1).uniqueResult();
		BigInteger totalByTypeCount = (BigInteger) totalType_Query.setMaxResults(1).uniqueResult();

		if (totalCount.equals(BigInteger.ZERO) || totalByTypeCount.equals(BigInteger.ZERO)) {
			return (long) 0;
		} else {
			Long average = totalByTypeCount.longValue() * 100 / totalCount.longValue();
			return average;
		}

	}

	@Override
	@SuppressWarnings("unchecked")
	public Long getaverageCounttypeRenewal(String visa_type, String year) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		String queryTotalCount = "SELECT COUNT(DISTINCT v.id) as count FROM visa_info v JOIN visa_renewals a ON a.visa_id = v.id WHERE a.status IN('issued') AND YEAR(v.issued_date)='"
				+ year + "'";
		String queryTotalByType = "SELECT  COUNT(DISTINCT v.id) as count FROM visa_info v JOIN visa_renewals a ON a.visa_id = v.id WHERE a.status IS NOT NULL AND v.visa_type like '%"
				+ visa_type + "%' AND YEAR(v.issued_date)='" + year + "'";
		SQLQuery total_Query = session.createSQLQuery(queryTotalCount);
		SQLQuery totalType_Query = session.createSQLQuery(queryTotalByType);
		BigInteger totalCount = (BigInteger) total_Query.setMaxResults(1).uniqueResult();
		BigInteger totalByTypeCount = (BigInteger) totalType_Query.setMaxResults(1).uniqueResult();

		if (totalCount.equals(BigInteger.ZERO) || totalByTypeCount.equals(BigInteger.ZERO)) {
			return (long) 0;
		} else {
			Long average = totalByTypeCount.longValue() * 100 / totalCount.longValue();
			return average;
		}

	}

	@Override
	public List<Dashboardmapper> getPassengerList(Long type, String year) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		String query = "SELECT IFNULL(YEAR(create_date),1) AS year, IFNULL(MONTH(create_date),1) AS month, COUNT(DISTINCT id) as count"
				+ " FROM in_passengers where type=" + type + " and status='approved' AND YEAR(create_date)='" + year
				+ "' GROUP BY year, month";
		SQLQuery Query = session.createSQLQuery(query);
		Query.setResultTransformer(Transformers.aliasToBean(Dashboardmapper.class));
		// List<String> list = Query.list();
		Query.addScalar("year", LongType.INSTANCE);
		Query.addScalar("month", IntegerType.INSTANCE);
		Query.addScalar("count", LongType.INSTANCE);
		if (Query.list().size() > 0) {

		}
		@SuppressWarnings("unchecked")
		List<Dashboardmapper> dbmapper = (List<Dashboardmapper>) Query.list();
		return dbmapper;
	}

	@Override
	public List<Dashboardmapper> getTotal(String graph_type, String year) {
		Session session = sessionFactory.openSession();
		String hqlUpdate = null;
		if (graph_type.equals("all_visas")) {
			/*
			 * hqlUpdate =
			 * "SELECT YEAR(v.issued_date) AS year, MONTH(v.issued_date) AS month, COUNT(DISTINCT v.id) as count"
			 * +" FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE a.status IS NOT NULL AND v.visa_type like '%speci%'"
			 * +
			 * " OR v.visa_type like '%speci%' OR v.visa_type like '%Resi%' OR v.visa_type like '%Visit%' OR v.visa_type like '%Depend%' OR v.visa_type like '%Business%'"
			 * +" AND YEAR(v.issued_date)='"+year+"' GROUP BY year, month";
			 */

			hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
					+ " FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE status IS NOT NULL "
					/*
					 * +
					 * " OR v.visa_type like '%speci%' OR v.visa_type like '%Resi%' OR v.visa_type like '%Visit%' OR v.visa_type like '%Depend%' OR v.visa_type like '%Business%'"
					 */
					+ " AND YEAR(v.issued_date)='" + year + "' GROUP BY year, month";

		}
		if (graph_type.equals("busi_visas")) {
			hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
					+ " FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%Business%'  AND (v.classification like '%Educat%'"
					+ " OR v.classification like '%gov%' OR v.classification like '%rpc%' OR v.classification like '%diplo%' OR v.classification like '%General%' OR v.classification like '%Media%' OR v.classification like '%Others(Domestic Duties)%'  OR v.classification like '%Religious Vocation%' OR v.classification like '%Researc%')"
					+ " AND YEAR(v.issued_date)='" + year + "' GROUP BY year, month";

		}
		if (graph_type.equals("depend_visas")) {
			hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
					+ " FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%Depen%'  AND (v.classification like '%Dependent(Gov)%'"
					+ " OR v.classification like '%other%')" + " AND YEAR(v.issued_date)='" + year
					+ "' GROUP BY year, month";

		}
		if (graph_type.equals("visit_visas")) {

			hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
					+ " FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%Visit%'  AND (v.classification like '%visit%'"
					+ " OR v.classification like '%tour%' OR v.classification like '%arrival%' OR v.classification like '%Visa Waiver%')"
					+ " AND YEAR(v.issued_date)='" + year + "' GROUP BY year, month";
		}
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		// Query.setParameter("visa_type", visa_type);
		Query.setResultTransformer(Transformers.aliasToBean(Dashboardmapper.class));
		// List<String> list = Query.list();
		Query.addScalar("year", LongType.INSTANCE);
		Query.addScalar("month", IntegerType.INSTANCE);
		Query.addScalar("count", LongType.INSTANCE);
		List<Dashboardmapper> dbmapper = (List<Dashboardmapper>) Query.list();
		return dbmapper;
	}

	@Override
	public List<Dashboardmapper> getTotalRenewal(String graph_type, String year) {
		Session session = sessionFactory.openSession();
		String hqlUpdate = null;
		if (graph_type.equals("all_visas")) {
			/*
			 * hqlUpdate =
			 * "SELECT YEAR(v.issued_date) AS year, MONTH(v.issued_date) AS month, COUNT(DISTINCT v.id) as count"
			 * +" FROM visa_info v JOIN applicant_info a ON a.visa_id = v.id WHERE a.status IS NOT NULL AND v.visa_type like '%speci%'"
			 * +
			 * " OR v.visa_type like '%speci%' OR v.visa_type like '%Resi%' OR v.visa_type like '%Visit%' OR v.visa_type like '%Depend%' OR v.visa_type like '%Business%'"
			 * +" AND YEAR(v.issued_date)='"+year+"' GROUP BY year, month";
			 */

			hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
					+ " FROM visa_info v JOIN visa_renewals a ON a.visa_id = v.id WHERE status IS NOT NULL "
					/*
					 * +
					 * " OR v.visa_type like '%speci%' OR v.visa_type like '%Resi%' OR v.visa_type like '%Visit%' OR v.visa_type like '%Depend%' OR v.visa_type like '%Business%'"
					 */
					+ " AND YEAR(v.issued_date)='" + year + "' GROUP BY year, month";

		}
		if (graph_type.equals("busi_visas")) {
			hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
					+ " FROM visa_info v JOIN visa_renewals a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%Business%'  AND (v.classification like '%Educat%'"
					+ " OR v.classification like '%gov%' OR v.classification like '%rpc%' OR v.classification like '%diplo%' OR v.classification like '%General%' OR v.classification like '%Media%' OR v.classification like '%Others(Domestic Duties)%'  OR v.classification like '%Religious Vocation%' OR v.classification like '%Researc%')"
					+ " AND YEAR(v.issued_date)='" + year + "' GROUP BY year, month";

		}
		if (graph_type.equals("depend_visas")) {
			hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
					+ " FROM visa_info v JOIN visa_renewals a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%Depen%'  AND (v.classification like '%Dependent(Gov)%'"
					+ " OR v.classification like '%other%')" + " AND YEAR(v.issued_date)='" + year
					+ "' GROUP BY year, month";

		}
		if (graph_type.equals("visit_visas")) {

			hqlUpdate = "SELECT IFNULL(YEAR(v.issued_date),1) AS year, IFNULL(MONTH(v.issued_date),1) AS month, COUNT(DISTINCT a.id) as count"
					+ " FROM visa_info v JOIN visa_renewals a ON a.visa_id = v.id WHERE status IS NOT NULL AND  v.visa_type like '%Visit%'  AND (v.classification like '%visit%'"
					+ " OR v.classification like '%tour%' OR v.classification like '%arrival%' OR v.classification like '%Visa Waiver%')"
					+ " AND YEAR(v.issued_date)='" + year + "' GROUP BY year, month";
		}
		SQLQuery Query = session.createSQLQuery(hqlUpdate);
		// Query.setParameter("visa_type", visa_type);
		Query.setResultTransformer(Transformers.aliasToBean(Dashboardmapper.class));
		// List<String> list = Query.list();
		Query.addScalar("year", LongType.INSTANCE);
		Query.addScalar("month", IntegerType.INSTANCE);
		Query.addScalar("count", LongType.INSTANCE);
		List<Dashboardmapper> dbmapper = (List<Dashboardmapper>) Query.list();
		return dbmapper;
	}

}
