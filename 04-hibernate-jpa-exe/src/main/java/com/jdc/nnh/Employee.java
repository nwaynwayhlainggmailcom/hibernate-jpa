package com.jdc.nnh;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.SecondaryTable;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "employee_tbl")
@SecondaryTable(name = "employee_details_tbl",
                pkJoinColumns = @PrimaryKeyJoinColumn(name = "em_id")
            
                )
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "first_name")
	private String firstName;
	@Column(name = "last_name")
	private String lastName;
	private String email;
	
	
	@Column(table ="employee_detail_tbl" ,name = "job_position")
	private  String position;
	@Column(table ="employee_detail_tbl" ,name = "job_salary")
	private double salay;
	
	
}
