package com.jdc.query;

import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Product.class)
public abstract class Product_ {

	public static final String WS_PRICE = "wsPrice";
	public static final String DT_PRICE = "dtPrice";
	public static final String MAPPING_SELECT_CNAME_PNAME_WITH_COUNT = "SelectCNamePNameWithCount";
	public static final String MAPPING_SELECT_CNAME_PNAME_WITH_MAX = "SelectCNamePNameWithMax";
	public static final String NAME = "name";
	public static final String ACTIVE = "active";
	public static final String ID = "id";
	public static final String CATEGORY = "category";

	
	/**
	 * @see com.jdc.query.Product#wsPrice
	 **/
	public static volatile SingularAttribute<Product, Double> wsPrice;
	
	/**
	 * @see com.jdc.query.Product#dtPrice
	 **/
	public static volatile SingularAttribute<Product, Double> dtPrice;
	
	/**
	 * @see com.jdc.query.Product#name
	 **/
	public static volatile SingularAttribute<Product, String> name;
	
	/**
	 * @see com.jdc.query.Product#active
	 **/
	public static volatile SingularAttribute<Product, Boolean> active;
	
	/**
	 * @see com.jdc.query.Product#id
	 **/
	public static volatile SingularAttribute<Product, Integer> id;
	
	/**
	 * @see com.jdc.query.Product#category
	 **/
	public static volatile SingularAttribute<Product, Category> category;
	
	/**
	 * @see com.jdc.query.Product
	 **/
	public static volatile EntityType<Product> class_;

}

