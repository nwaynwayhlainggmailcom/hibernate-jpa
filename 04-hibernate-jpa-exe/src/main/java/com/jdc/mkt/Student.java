package com.jdc.mkt;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import com.jdc.mkt.subject.Major;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "classes_tbl")
@DiscriminatorValue("3")
public class Student extends Account{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false , length = 45)
	private String name;
	private LocalDate dob;
	@Enumerated(EnumType.STRING)
	@Column(columnDefinition = "enum('Male','Female','Other') ")
	private Gender gender;
	
	@ManyToOne
	private Classroom classroom;
	
	
	private enum Gender {Male ,Female,Other}
	
	

}
