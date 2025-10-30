/*package com.nauru.vehicle.search;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.hibernate.search.jpa.FullTextEntityManager;
import org.hibernate.search.query.dsl.QueryBuilder;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.User;

@Repository
@Transactional
public class UserSearch {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	
	@SuppressWarnings("rawtypes")
	public List search(String text) {
		
		FullTextEntityManager fullTextEntityManager = org.hibernate.search.jpa.Search.getFullTextEntityManager(entityManager);
		QueryBuilder queryBuilder = fullTextEntityManager.getSearchFactory().buildQueryBuilder().forEntity(User.class).get();
		org.apache.lucene.search.Query query  = queryBuilder.keyword().onFields("name", "city", "email").matching(text).createQuery();
		org.hibernate.search.jpa.FullTextQuery jpaquery = fullTextEntityManager.createFullTextQuery(query, User.class);
		
		List results = jpaquery.getResultList();
		return results;
	}

}
*/