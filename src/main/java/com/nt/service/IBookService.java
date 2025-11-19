package com.nt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nt.model.Book;

@Service
public interface IBookService {

	public String addBook(Book book);
	public Book getByBookId(int id);
	
	public List<Book> findAll();
}
