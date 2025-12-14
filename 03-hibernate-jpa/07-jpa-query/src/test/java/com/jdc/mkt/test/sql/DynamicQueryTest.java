package com.jdc.mkt.test.sql;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.jdc.mkt.test.util.JpaFactory;
import com.jdc.nnh.entity.dto.SelectCNamePNameWithCount;
import com.jdc.query.Product;

public class DynamicQueryTest extends JpaFactory{
	
	@Test
	/*
	 * use createNativeQuery method with result class type
	 * 1. parameter index  (?),(?1)
	 * 2. Name param (:name)
	 * 
	 */
	void  selectProductByNameLike() {
		var query = "select * from product_tbl p where p.name like lower(:name)";
		var sql = em.createNativeQuery(query,Product.class);
		sql.setParameter("name", "t".concat("%"));
		var product =  (Product) sql.getSingleResult();
		assertEquals("Tennis Racket",product.getName() );
	}
	
	@Test
	@SuppressWarnings("unchecked")
	void selectProductNameAndCountBy() {
		var query = """
	               select c.name category,p.name product,count(*) qty from product_tbl p
	               join category_tbl c on p.category_id = c.id
	               group by c.name,p.name
	               """;
		var sql = em.createNativeQuery(query,"SelectCNamePNameWithCount" );
		List<SelectCNamePNameWithCount>  list= sql.getResultList();
		list.forEach(s -> System.out.println(s.category()+ "\t" + s.product()+"\t" + s.count()));
	}

}
