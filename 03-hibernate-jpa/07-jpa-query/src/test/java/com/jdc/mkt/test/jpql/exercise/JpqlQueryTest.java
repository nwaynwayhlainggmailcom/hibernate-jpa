package com.jdc.mkt.test.jpql.exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.jdc.mkt.test.util.JpaFactory;
import com.jdc.nnh.entity.dto.SelectCNamePNameWithCount;
import com.jdc.query.Product;

public class JpqlQueryTest extends JpaFactory{
	
	@ParameterizedTest
	@Disabled
	@CsvSource("Handset,2")
	void selectProductByCatName(String name,int res) {
		var query = em.createQuery("select p from Product p where p.category.name = :name ",Product.class);
		query.setParameter("name", name);
		var list = query.getResultList();
		assertEquals(res, list.size());
	}
	
	@Test
	void selectProductByNameLike() {
		var query = "select p  from Product p where lower(p.name) like lower(:name)";
		var jpql = em.createQuery(query,Product.class);
		jpql.setParameter("name","f".concat("%") );
		Product product = jpql.getSingleResult();
		assertEquals("Football", product.getName() );
	}
	
	
}
