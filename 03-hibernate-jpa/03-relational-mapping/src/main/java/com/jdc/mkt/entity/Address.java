package com.jdc.mkt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Address {
	
	@Id
	private int id;
	private String state;
	private String township;
	private String street;
	
	@OneToOne
	private Customer customer;

}
