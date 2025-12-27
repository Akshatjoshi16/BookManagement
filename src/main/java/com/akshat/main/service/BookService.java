package com.akshat.main.service;

import java.util.List;
import java.util.Optional;

import com.akshat.main.entity.Book;


public interface BookService {
	
	List<Book> getAllBooks();
	
	Optional<Book> getBookById(Long id);
//	
	Book addBooks(Book book);
//	
	Book updateBook(Long id,Book book);
//	
	void deleteBook(Long id);

}
