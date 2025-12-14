package com.jdc.mkt.entity;

import java.util.List;

import org.hibernate.annotations.Check;
import org.hibernate.annotations.ColumnDefault;

import com.jdc.mkt.listener.Times;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "category_tbl")

public class Category {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(nullable = false , length = 45 ,unique = true)
	private String name;
	
	@Column(columnDefinition = "tinyint(1) default 1")
	private boolean active;
	
	@Embedded
	private Times times;
	
	@ManyToOne(fetch = FetchType.EAGER)
	private Category category;
	
	// Use Orphan removal
	// 1.No parent, no child
	@OneToMany(mappedBy = "category" , fetch = FetchType.EAGER )//, orphanRemoval = true)
	private List<Product> product;
	
//	@PrePersist
//	void beforeSaving() {
//		System.out.println("Before saving ");
//		System.out.println("===============================");
//		
//	}
//	
//	@PostUpdate
//	void afterUpdating() {
//		System.out.println("===============================");
//		System.out.println("After updating category");
//	}
//	
//	@PreRemove
//	void beforeRemove() {
//		System.out.println("===============================");
//		System.out.println("Before remove category");
//	}
}
