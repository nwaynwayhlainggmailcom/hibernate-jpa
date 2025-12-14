package com.jdc.mkt.test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.jdc.mkt.entity.Product;

import jakarta.persistence.PersistenceException;

public class C_State_Change extends JpaFactory{
	
	@Test
	@Order(1)
	void persistTest() {
		var em = emf.createEntityManager();
		em.getTransaction().begin();
		
		//To be Transient
		var category = getCategory("Handset" ,1);
		var product = getProduct("Samsung Glaxy zflip" , 4400000.00 ,category);
		
		//To be Managed
		//em.persist(category);    // category ka managed state pyit syr mlol cuz use cascade in product class
		em.persist(product);
		assertTrue(em.contains(product));
		
		//To be removed state
		em.remove(product);
		assertFalse(em.contains(product));
//		
//		// To be Managed
//		em.persist(product);
//		assertTrue(em.contains(product));
//		
//		// To be Detached
//		em.detach(product);
//		assertFalse(em.contains(product));
//		
//		assertThrows(PersistenceException.class, () -> em.persist(product));
//		
		em.getTransaction().commit();
		em.close();
	}
	
	@Test
	@Disabled
	@Order(2)
	void mergeTest() {
		var em = emf.createEntityManager();
		em.getTransaction().begin();
		
		//To be transient
		var category = getCategory("Handset" , 1);
		var product = getProduct("Samsung zflip",400000.00 ,category );
		
		// To be managed state
		var c1 = em.merge(category);
		product.setCategory(c1);
				
		var p1 = em.merge(product);
		assertTrue(em.contains(p1));
		
		// atO BE DETACHED 
		em.detach(p1);
		assertFalse(em.contains(p1));
		
		// To be managed
		var p2 = em.merge(p1);
		assertTrue(em.contains(p2));
		
		//To be removed
		em.remove(p2);
		assertFalse(em.contains(p2));
		
		assertThrows(PersistenceException.class, () -> em.persist(p2));
		
		em.getTransaction().commit();
		em.close();
	}
	
	@Test
	@Disabled
	@Order(3)
	void removeTest() {
		var em = emf.createEntityManager();
		em.getTransaction().begin();
		
		// To be managed
		var p1 = em.find(Product.class, 1);
		assertTrue(em.contains(p1));
		
		// To be Removed
		em.remove(p1);
		assertTrue(em.contains(p1));
		
		// To be Managed
		em.persist(p1);
		assertTrue(em.contains(p1));
		
		// To be datached
		em.detach(p1);
		assertFalse(em.contains(p1));
		
		assertThrows(IllegalArgumentException.class, () -> em.persist(p1));
		
		em.getTransaction().commit();
		em.close();
	}
	

}
