package com.jdc.mkt.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaFactory {
	static EntityManagerFactory emf;
	
	@BeforeAll
	static void init() {
		emf = Persistence.createEntityManagerFactory("jpa-class-and-field-mapping");
	}
	@AfterAll
	static void closeEmf() {
		if(null != emf && emf.isOpen()) {
			
		}
	}
	
	@Test
	void test() {}

}
