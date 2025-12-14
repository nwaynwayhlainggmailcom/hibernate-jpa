package com.jdc.mkt.test.jpql.exercise;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.jdc.mkt.test.util.JpaFactory;
import com.jdc.query.Customer;


public class CriteriaQuery extends JpaFactory{
	
	@Test
	void selectCustomerByName() {
		
		var cb =  em.getCriteriaBuilder();
		var cq = cb.createQuery(Customer.class);
		
		var root = cq.from(Customer.class);
		cq.select(root);
		
		var query = em.createQuery(cq);
		List<Customer> list = query.getResultList();
		list.forEach(c -> System.out.println(c.getName()));
		
		
		
		
	}
	
	

}
