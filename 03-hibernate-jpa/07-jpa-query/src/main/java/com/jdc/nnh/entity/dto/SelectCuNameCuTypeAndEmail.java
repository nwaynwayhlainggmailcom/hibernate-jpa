package com.jdc.nnh.entity.dto;

import com.jdc.query.Customer.MemberType;

public record SelectCuNameCuTypeAndEmail(
		String customer,
		MemberType memberType,
		String email
		) {

}
