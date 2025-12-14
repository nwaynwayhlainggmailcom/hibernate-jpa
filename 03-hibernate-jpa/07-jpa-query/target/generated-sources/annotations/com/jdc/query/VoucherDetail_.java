package com.jdc.query;

import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(VoucherDetail.class)
public abstract class VoucherDetail_ {

	public static final String PRODUCT = "product";
	public static final String VOUCHER = "voucher";
	public static final String QTY = "qty";
	public static final String ID = "id";
	public static final String SUB_TOTAL = "subTotal";

	
	/**
	 * @see com.jdc.query.VoucherDetail#product
	 **/
	public static volatile SingularAttribute<VoucherDetail, Product> product;
	
	/**
	 * @see com.jdc.query.VoucherDetail#voucher
	 **/
	public static volatile SingularAttribute<VoucherDetail, Voucher> voucher;
	
	/**
	 * @see com.jdc.query.VoucherDetail#qty
	 **/
	public static volatile SingularAttribute<VoucherDetail, Integer> qty;
	
	/**
	 * @see com.jdc.query.VoucherDetail#id
	 **/
	public static volatile SingularAttribute<VoucherDetail, VoucherDetailPK> id;
	
	/**
	 * @see com.jdc.query.VoucherDetail#subTotal
	 **/
	public static volatile SingularAttribute<VoucherDetail, Double> subTotal;
	
	/**
	 * @see com.jdc.query.VoucherDetail
	 **/
	public static volatile EntityType<VoucherDetail> class_;

}

