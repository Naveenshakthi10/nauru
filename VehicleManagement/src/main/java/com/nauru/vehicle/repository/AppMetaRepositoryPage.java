package com.nauru.vehicle.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nauru.vehicle.model.AppMeta;

public interface AppMetaRepositoryPage extends JpaRepository<AppMeta,Integer>{
/*
	 //@Query("SELECT e FROM AppMeta ORDER BY e.id DESC ")
	
	  Page<AppMeta> findAllByOrderByIdDesc(Pageable pageable);	*/	
	//@Query("select * from AppMeta order by Id DESC")
//	@Override
	Page<AppMeta> findAllByOrderByIdDesc(Pageable pageable);
	
	@Query("select a from AppMeta a where status=?1 and isInActive=0")
	Page<AppMeta> filterby(int filterby,Pageable pageable);
	
	@Query("select a from AppMeta a where isExpired=?1 and isInActive=0")
	Page<AppMeta> filterbyExpired(int filterby,Pageable pageable);
	

	@Query("select a from AppMeta a where type=?1 and status=?2 and isInActive=0")
	Page<AppMeta> typebyAndFilter(String typeby, int filterby,Pageable pageable);
	
	@Query("select a from AppMeta a where type=?1 and isExpired=?2 and isInActive=0")
	Page<AppMeta> typebyAndFilterExpired(String typeby, int filterby,Pageable pageable);
	
	@Query("select a from AppMeta a where type=?1")
	Page<AppMeta> typeby(String typeby,Pageable pageable);
	
	@Query("select a from AppMeta a where isInActive=1 and type=?1")
	Page<AppMeta> cancelledTypeby(String typeby,Pageable pageable);
	
	@Query("select a from AppMeta a where isInActive=1")
	Page<AppMeta> cancelled(Pageable pageable);
	/*@Override
	default Page<AppMeta> findAll(Pageable p) {
	    if (p.getSort()) {
	        findAllBy(PageRequest.of(p.getPageNumber(), p.getPageSize(), Sort.by(Sort.Direction.DESC, "id")));
	    }
	    return findAllBy(p);
	}
	    Page<AppMeta> findAllBy(Pageable pageable);*/
	
}
