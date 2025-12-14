package com.jdc.mkt.entity;

import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.MapKeyEnumerated;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "collection_tbl")
public class Collection {
	
	@Id
	private int id;
	@ElementCollection
	@CollectionTable(name = "Set_tbl",
	                 joinColumns = {
	                		 @JoinColumn(name = "col_id",referencedColumnName = "id")
	                 })
	@Column(name = "SetValue")
	private  Set<EmbeddedData> sets;
	
	
	@CollectionTable(name = "List_tbl",
            joinColumns = {
           		 @JoinColumn(name = "col_id",referencedColumnName = "id")
            })
	@ElementCollection
	@Column(name = "ListValue")
	private List<String> lists;
	
	@CollectionTable(name = "Map_tbl" ,
			joinColumns = {
	           		 @JoinColumn(name = "col_id",referencedColumnName = "id")
	            })
	@ElementCollection
	@MapKeyColumn(name = "MapValue")
	@MapKeyEnumerated(EnumType.STRING)
	private Map<Integer , String> maps;
	
	enum MapType{
		T1,T2
	}

}
