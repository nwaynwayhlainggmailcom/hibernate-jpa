package com.jdc.mkt.converter;

import java.time.LocalDate;

import com.jdc.mkt.entity.Card;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter                                          //  java , database
public class CardConverter implements AttributeConverter<Card, String>{

	@Override
	public String convertToDatabaseColumn(Card card) {
		// TODO Auto-generated method stub
		return card.toString();
	}

	@Override
	public Card convertToEntityAttribute(String dbData) {
		// TODO Auto-generated method stub
		var array = dbData.split(":");
		return new Card(array[0], LocalDate.parse(array[1]),LocalDate.parse(array[2]));
	}

}
