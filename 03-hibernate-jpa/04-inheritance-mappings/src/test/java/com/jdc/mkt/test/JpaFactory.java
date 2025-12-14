package com.jdc.mkt.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.jdc.nnh.entity.Student;
import com.jdc.nnh.entity.Teacher;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaFactory {

	static EntityManagerFactory emf;
	
	@BeforeAll
	static void init() {
		emf = Persistence.createEntityManagerFactory("04-inheritance-mappings");
	}
	
	@AfterAll
	static void closeEmf() {
		if(null != emf && emf.isOpen()) {
			emf.close();
		}
	}
	
	@Test
	void test() {
		var em = emf.createEntityManager();
		var a1 = new Student();
		
		a1.setLoginId("andrew");
		a1.setName("Andrew");
		a1.setPassword("123");
		em.getTransaction().begin();
		em.persist(a1);
		em.getTransaction().commit();
		em.close();
	}
}