package com.jdc.mkt.entity;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class EmbeddedData {
	
	private static final long serialVersionUID = 1L;
	private String data;
	private String data2;
	
//	@ElementCollection     // type use tk embeddable class mr collection shi loh maya
//	List<String> list3;

}
