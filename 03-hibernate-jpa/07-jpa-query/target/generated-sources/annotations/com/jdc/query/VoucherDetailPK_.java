package com.jdc.query;

import jakarta.persistence.metamodel.EmbeddableType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(VoucherDetailPK.class)
public abstract class VoucherDetailPK_ {

	public static final String PRODUCT_ID = "productId";
	public static final String VOUCHER_ID = "voucherId";
	public static final String ID = "id";

	
	/**
	 * @see com.jdc.query.VoucherDetailPK#productId
	 **/
	public static volatile SingularAttribute<VoucherDetailPK, Integer> productId;
	
	/**
	 * @see com.jdc.query.VoucherDetailPK#voucherId
	 **/
	public static volatile SingularAttribute<VoucherDetailPK, Integer> voucherId;
	
	/**
	 * @see com.jdc.query.VoucherDetailPK#id
	 **/
	public static volatile SingularAttribute<VoucherDetailPK, Integer> id;
	
	/**
	 * @see com.jdc.query.VoucherDetailPK
	 **/
	public static volatile EmbeddableType<VoucherDetailPK> class_;

}

