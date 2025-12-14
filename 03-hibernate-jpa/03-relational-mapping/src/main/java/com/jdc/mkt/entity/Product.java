package com.jdc.mkt.entity;

import java.util.List;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name =" Product_tbl")
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false , length = 45 , unique = true)
	private String name;
	private double price;
	@ColumnDefault("1")
	private boolean active;
	
//	@ManyToOne
//	@JoinTable(name = "prod_cat_tbl",
//	joinColumns = {
//			@JoinColumn(name = "prod_id")
//	},
//	inverseJoinColumns = {
//			@JoinColumn(name = "cat_id")
//	})
	@ManyToOne
	private Category category;
	
//	@ManyToMany
//	private List<Sale> sales;

}
