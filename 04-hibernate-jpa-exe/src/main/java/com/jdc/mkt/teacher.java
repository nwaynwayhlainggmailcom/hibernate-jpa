package com.jdc.mkt;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = " Teacher_tbl")
@DiscriminatorValue("2")
public class teacher extends Account{
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false, length =45)
	private String name;
	@Column(name = "hire_date" , columnDefinition = "date default (Current Date)")
	private LocalDate date;
	
	@OneToMany
	private List<subject> subject;
	
	
	
	
}
