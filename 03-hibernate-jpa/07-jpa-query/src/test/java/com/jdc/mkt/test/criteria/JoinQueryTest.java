package com.jdc.mkt.test.criteria;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.jdc.mkt.test.util.JpaFactory;
import com.jdc.nnh.entity.dto.SelectCuNameCuTypeAndEmail;
import com.jdc.query.Contact_;
import com.jdc.query.Customer;
import com.jdc.query.Customer_;

public class JoinQueryTest extends JpaFactory{
	
	
	/*
	 * select new com.jdc.nnh.entity.dto.SelectCuNameCuTypeAndEmail(
	 * cu.name,cu.memberType,c.email) from Customer cu 
	 * join cu.contact c where c.email =: email
	 */
	@Test
	void selectCustomerByEmail() {
		
		var cb = em.getCriteriaBuilder();
		var cq = cb.createQuery(SelectCuNameCuTypeAndEmail.class);
		var root = cq.from(Customer.class);
		
		// withjoin
		var join = root.join(Customer_.contact);
		var path = join.get(Contact_.email);
		
		// withthout join
		//var path = root.get(Customer_.contact).get(Contact_.email);
		
		cq.multiselect(List.of(
				root.get(Customer_.name),
				root.get(Customer_.memberType),
				path
				));
		
		//cq.where(cb.equal(path, "diana.prince@example.com"));
		cq.where(cb.and(
				cb.equal(path, "diana.prince@example.com"),
				cb.equal(join.get(Contact_.primaryPhone), "0933333333")
				));
		
		var query = em.createQuery(cq);
		var res = query.getSingleResult();
		System.out.println(res.customer() +"\t" + res.memberType() +"\t" + res.email());
		
	}
	
	

}
