package com.jdc.mkt.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.jdc.mkt.Classroom;
import com.jdc.mkt.Student;

public class A_State extends JpaFactory{
	
	@Test
	@Order(1)
	void PersistTest() {
		var em = emf.createEntityManager();
		em.getTransaction().begin();
		
		var classroom = new Classroom();
        classroom.setName("Java SE Class");
        em.persist(classroom);

        // Create student
        var student = new Student();
        student.setName("Alice");
        student.setClassroom(classroom);
        em.persist(student);
		
		em.getTransaction().commit();
		em.close();
	}
	
	@Test
	@Order(2)
	void removeTest() {
		var em = emf.createEntityManager();
        em.getTransaction().begin();

        // Find entities first (they must be managed before remove)
        var p1 = em.find(Student.class, 1); // assuming ID = 1 from persistTest
        assertTrue(em.contains(p1));
        
        em.remove(p1);
		assertTrue(em.contains(p1));
        
        em.getTransaction().commit();
        em.close();
	}

}
