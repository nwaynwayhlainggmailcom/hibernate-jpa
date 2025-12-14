package com.jdc.mkt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SecondaryTable;
import jakarta.persistence.SecondaryTables;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import lombok.Data;

@Entity
@Data
@Table(name = "customer_tbl")
@SecondaryTables({
	@SecondaryTable(name = "contact_tbl"),
	@SecondaryTable(name = "address_tbl")
})
public class Customer {
	
	@Id
	// Default generator
	//@GeneratedValue(strategy = GenerationType.SEQUENCE)  //built sequence obj with one column ,no pk ,fill strat from 1,initial value start from 1 
	//@GeneratedValue(strategy = GenerationType.IDENTITY)  // auto increment 
	//@GeneratedValue(strategy = GenerationType.TABLE)     // built table with column , primary key, initial value start from 0 // cannot modified 
	//@GeneratedValue(strategy = GenerationType.AUTO)     // IT MAY AUTOMATICALLY choose what should build table or sequence 
	//@GeneratedValue(strategy = GenerationType.UUID)  // more secure than IDENTITY
	
	// custom generator
	/*@GeneratedValue(generator = "table_gen_customer_tbl")
	@TableGenerator(name ="table_gen_customer_tbl")        // can modify name and can initialize any value */
	@GeneratedValue(generator = "seq_gen_customer_tbl")
	@TableGenerator(name ="seq_gen_customer_tbl",initialValue = 1, allocationSize =1) 
	private int id;
	private String name;
	
	@Embedded
	private Account account;
	
	@Column(table = "contact_tbl")
	private String phone;
	
	@Column(table ="address_tbl")
	private String city;
	@Column(table ="address_tbl")
	private String township;
	@Column(table ="address_tbl")
	private String street;

}


