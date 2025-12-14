package com.jdc.mkt.entity;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable //1 imple.. serializable ,2hashcode and equal ko override ya  //java table 1 or more= in database 1 table 
public class Account implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private String username;
	private String password;

}
