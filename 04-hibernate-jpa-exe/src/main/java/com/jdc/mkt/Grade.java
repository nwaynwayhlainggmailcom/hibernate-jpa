package com.jdc.mkt;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Grade {
	
	@Id
	private int id;
	private int score;
	private LocalDate date;
	
	@OneToMany
	private List<Student> student;
	
	@OneToMany
	private List<subject> subject;

}
