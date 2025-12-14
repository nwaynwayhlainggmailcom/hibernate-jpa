package com.jdc.mkt.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.jdc.mkt.entity.Category;

public class A_Manipulation_Entity extends JpaFactory{

	@Test
	@Order(1)
	void persistTest() {
		var em = emf.createEntityManager();
		em.getTransaction().begin();
		
		// to be transient stae
		var category = getCategory("Electronics", 0);
		var product = getProduct("EmergicyLight", 15000.00 , category);
		
		//To be Managed State
		//em.persist(category );
		em.persist(product);
		assertTrue(em.contains(category ));
		
		em.getTransaction().commit();
		em.close();
		
		
	}
	
	@Test
	@Disabled
	@Order(2)
	void findTest() {
		var em = emf.createEntityManager();
		
		//To be Managed state
		var c = em.find(Category.class, 1);
		assertNotNull(c);
		assertTrue(em.contains(c));
		assertEquals("Electronics", c.getName());
		em.close();
	}
	
	@Test
	@Disabled
	@Order(3)
	void mergeTest() {
		var em = emf.createEntityManager();
		em.getTransaction().begin();
		
		//To be Managed state
		var c = em.find(Category.class, 1);
		assertNotNull(c);
		assertTrue(em.contains(c));
		
		//To be Detached State
		em.detach(c);
		assertFalse(em.contains(c));
		
		//To be Managed State
		var c1 = em.merge(c);
		assertTrue(em.contains(c1));
		
		
		// To be removed State
		em.remove(c);
		em.getTransaction().commit();
		em.close();
	}
	
	@Test
	@Disabled
	@Order(4)
	void removeTest() {
		var em = emf.createEntityManager();
		em.getTransaction().begin();
		
		//To be Managed State
		var c = em.find(Category.class, 1);
		assertNotNull(c);
		
		// To be removed state
		// Use Orphan removal
		// 1.No parent, no child(မိဘမှာ မရှိတာ ကလေး မှာလဲ ရှိစရာမလို)
		
		var products = c.getProduct();
		System.out.println("Product size ::" + products.size());
		products.remove(0);
		products.remove(1);
		//2.Don't need child row,if parent doesn't want.(မိဘမလို တာ ကလေးမှာပါ ရှိစရာမလို)
		//em.remove(c);
		
		
		//em.remove(c);
		em.getTransaction().commit();
		em.close();
	}
}