package com.jdc.query;

import com.jdc.query.Customer.MemberType;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Customer.class)
public abstract class Customer_ {

	public static final String CONTACT = "contact";
	public static final String NAME = "name";
	public static final String ACTIVE = "active";
	public static final String QUERY_SELECT_MEMBER_AND_COUNT = "SelectMemberAndCount";
	public static final String ID = "id";
	public static final String MEMBER_TYPE = "memberType";
	public static final String MAPPING_SELECT_MEMBER_AND_COUNT = "SelectMemberAndCount";

	
	/**
	 * @see com.jdc.query.Customer#contact
	 **/
	public static volatile SingularAttribute<Customer, Contact> contact;
	
	/**
	 * @see com.jdc.query.Customer#name
	 **/
	public static volatile SingularAttribute<Customer, String> name;
	
	/**
	 * @see com.jdc.query.Customer#active
	 **/
	public static volatile SingularAttribute<Customer, Boolean> active;
	
	/**
	 * @see com.jdc.query.Customer#id
	 **/
	public static volatile SingularAttribute<Customer, Integer> id;
	
	/**
	 * @see com.jdc.query.Customer#memberType
	 **/
	public static volatile SingularAttribute<Customer, MemberType> memberType;
	
	/**
	 * @see com.jdc.query.Customer
	 **/
	public static volatile EntityType<Customer> class_;

}

