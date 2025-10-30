package com.nauru.visa.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder.In;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nauru.visa.dao.AdminDao;
import com.nauru.visa.dao.DashboardDao;
import com.nauru.visa.models.Dashboardmapper;
import com.nauru.visa.service.DashboardService;

@Service("DashboardService")
public class DashboardServiceImpl implements DashboardService {
	
	@Autowired
	public DashboardDao dashboarddao;

	@Override
	public ArrayList<Integer> getVisaCount(String year) {
		// TODO Auto-generated method stub
		ArrayList<Integer> mylist = new ArrayList<Integer>();
		List<Dashboardmapper> dbmapper = dashboarddao.IssuedVisaCount(year);
		List<Dashboardmapper> renewals = dashboarddao.IssuedRenewalVisaCount(year);
		for(int i=1;i<=12;i++){
			mylist.add(0);
		}
		for (Dashboardmapper dashboardmapper : dbmapper) {
			mylist.set(dashboardmapper.getMonth()-1, dashboardmapper.getCount().intValue());			
		}
		for (Dashboardmapper mapper : renewals) {
			mylist.set(mapper.getMonth()-1,mylist.get(mapper.getMonth()-1)+ mapper.getCount().intValue());				
		}
		return mylist;
	}

	@Override
	public ArrayList<Integer> getVisaCountByType(String visa_type, String year) {
		// TODO Auto-generated method stub
		ArrayList<Integer> mylist = new ArrayList<Integer>();
		List<Dashboardmapper> dbmapper = dashboarddao.getVisaCountByType( visa_type, year);
		List<Dashboardmapper> renewal = dashboarddao.getVisaCountByTypeRenewal(visa_type, year);
		//System.out.println(dbmapper.toString());
		for(int i=1;i<=12;i++){
			mylist.add(0);
		}
		for (Dashboardmapper dashboardmapper : dbmapper) {
			mylist.set(dashboardmapper.getMonth()-1, dashboardmapper.getCount().intValue());
		}
		for (Dashboardmapper mapper : renewal) {
			mylist.set(mapper.getMonth()-1,mylist.get(mapper.getMonth()-1)+ mapper.getCount().intValue());				
		}
		
		return mylist;
	}

	@Override
	public ArrayList<Integer>  getVisaCountbyclass(String visa_type,
			String classification, String year) {
		// TODO Auto-generated method stub
		ArrayList<Integer> mylist = new ArrayList<Integer>();
		
		List<Dashboardmapper> dbmapper = dashboarddao.getVisaCountbyclass(visa_type, classification,year);
		List<Dashboardmapper> renewals = dashboarddao.getVisaCountbyclassRenewal(visa_type, classification,year);

		for(int i=1;i<=12;i++){
			mylist.add(0);
		}
		for (Dashboardmapper dashboardmapper : dbmapper) {
			mylist.set(dashboardmapper.getMonth()-1, dashboardmapper.getCount().intValue());;
		}
		for (Dashboardmapper mapper : renewals) {
			mylist.set(mapper.getMonth()-1,mylist.get(mapper.getMonth()-1)+ mapper.getCount().intValue());				
		}
		return mylist;
	}

	@Override
	public Long getaverageCounttype(String visa_type, String year) {
		// TODO Auto-generated method stub
		Long new_visa=dashboarddao.getaverageCounttype(visa_type, year);
		Long renewals=dashboarddao.getaverageCounttypeRenewal(visa_type, year);
		return new_visa+renewals;
	}

	@Override
	public ArrayList<Integer>  getPassengerList(Long type, String year) {
		// TODO Auto-generated method stub
		ArrayList<Integer> mylist = new ArrayList<Integer>();
		List<Dashboardmapper> dbmapper = dashboarddao.getPassengerList(type, year);
		//System.out.println(dbmapper.toString());
		for(int i=1;i<=12;i++){
			mylist.add(0);
		}
		for (Dashboardmapper dashboardmapper : dbmapper) {
			mylist.set(dashboardmapper.getMonth()-1, dashboardmapper.getCount().intValue());
		}
		return mylist;
	}

	@Override
	public ArrayList<Integer> getTotal(String graph_type, String year) {
		// TODO Auto-generated method stub
		ArrayList<Integer> mylist = new ArrayList<Integer>();
		List<Dashboardmapper> dbmapper = dashboarddao.getTotal(graph_type, year);
		List<Dashboardmapper> renewals = dashboarddao.getTotalRenewal(graph_type, year);

		
		//System.out.println(dbmapper.toString());
		for(int i=1;i<=12;i++){
			mylist.add(0);
		}
		for (Dashboardmapper dashboardmapper : dbmapper) {
			mylist.set(dashboardmapper.getMonth()-1, dashboardmapper.getCount().intValue());
		}
		for (Dashboardmapper mapper : renewals) {
			mylist.set(mapper.getMonth()-1,mylist.get(mapper.getMonth()-1)+ mapper.getCount().intValue());				
		}
		return mylist;
	}

	

}
