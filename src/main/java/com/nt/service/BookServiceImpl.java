package com.nt.service;


import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.nt.model.Book;
import com.nt.repo.IBookRepository;

@Component
@Transactional
public class BookServiceImpl implements IBookService{

	@Autowired
	private IBookRepository repo;
	
	@Override
	public String addBook(Book book) {
		
		return "Book Saved "+ repo.save(book);
	}
	
	@Override
	public Book getByBookId(int id) {
		
		Book bb=repo.findById(id).get();
		return bb;
	}
	
	@Override
	public List<Book> findAll() {
	List<Book> book=repo.findAll();
		return  book;
	}
}
