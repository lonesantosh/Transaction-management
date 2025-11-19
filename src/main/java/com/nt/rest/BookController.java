package com.nt.rest;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Book;
import com.nt.service.IBookService;

@RestController
@RequestMapping("/book")
public class BookController {

	@Autowired
	private IBookService service;
	
	@Value("${server.port}")
	private int port;
	
	@Value("${eureka.instance.instance-id}")
	private String instancId;
	
	@PostMapping("/add")
	public String addBook(@RequestBody Book book) {
		
		String res=service.addBook(book);
		return res;
	}
	
	@GetMapping("/get/{id}")
	public Book getBookById(@PathVariable int id) {
		Book book=service.getByBookId(id);
		return book;
	}
	
	@GetMapping("/all")
	public List<Book> findAllBooks(){
		List<Book> book=service.findAll();
		return book;
	}
}
