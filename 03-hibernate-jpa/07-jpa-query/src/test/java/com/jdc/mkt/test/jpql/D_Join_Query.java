package com.jdc.mkt.test.jpql;

import static org.junit.jupiter.api.Assertions.assertEquals;


import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.jdc.mkt.test.util.JpaFactory;
import com.jdc.query.Category;
import com.jdc.query.Product;

/*
 * 1.single field object,join query not need (use.dot)
 * 2join from collection type need related entity.
 */
public class D_Join_Query extends JpaFactory{
	
	@ParameterizedTest
	@CsvSource("Handset,2")
	void selectProductByCatNameWithSingleField(String name,int res) {
		//var query = em.createQuery("select p from Product p where p.category.name = :name ",Product.class);
		var query = em.createQuery("select p from Product p join  p.category c where c.name = :name ",Product.class);
		query.setParameter("name", name);
		var list = query.getResultList();
		assertEquals(res, list.size());
	}
	
	@ParameterizedTest
	@CsvSource("s,2")
	void selectProductByCatNameWithJpql(String name,int res) {
		var query = "select c from Category c join c.products p where lower(p.name) like lower(:name)";
		var jpql = em.createQuery(query,Category.class);
		jpql.setParameter("name", name.concat("%"));
		var list = jpql.getResultList();
		assertEquals(res, list.size());
	}



}
