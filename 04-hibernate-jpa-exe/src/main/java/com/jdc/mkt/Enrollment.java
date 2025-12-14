package com.jdc.mkt;


import java.time.Year;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "enrollment_tbl")
public class Enrollment {
	
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private int id;
//	@Column(name = "open year" , columnDefinition = "year not null")
//	private Year year;
//	
//	@ManyToOne
//	private Student student;
	
	@EmbeddedId
	private Embeddedclass id;
	
	@ManyToOne
	@JoinColumn(insertable = false, updatable = false)
	private Student student;
	
	@ManyToOne
	private Classroom classroom;
	
	
	
	
	

}
