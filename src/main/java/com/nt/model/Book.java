package com.nt.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer bookId;
	private String bookName;
	private Double price;
}

/*
 {  when we saved data from postman the accurate name must be add in key if not accurate then null value is inserted
  "bookName":"SQL",
  "price":44.34 
 }
 */