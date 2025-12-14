package com.jdc.mkt;

import java.util.Map;

import javax.annotation.processing.Generated;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "Subject_tbl")
public class subject {
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	
	private int id;
	@Column(nullable = false, length =45)
	private String name;
	
	
	
	
	@Enumerated(EnumType.STRING)
	@Column(columnDefinition = "enum('JAVA' , 'SPRING', 'DATABASE') default 'JAVA' ")
	private Major major;
	
	
	@ElementCollection
	@CollectionTable(name = "map_tbl",
	                 joinColumns = {
	                		 @JoinColumn ( name = "col_id",referencedColumnName = "id")
	                 })
	
	Map<Integer , String > map;
	
	public enum Major{
		JAVA , SPRING, DATABASE
	}

}


