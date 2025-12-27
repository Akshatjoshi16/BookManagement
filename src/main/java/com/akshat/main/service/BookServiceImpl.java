package com.akshat.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akshat.main.entity.Book;

import com.akshat.main.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookRepository bookRepository;
	@Override
	public List<Book> getAllBooks() {
		return bookRepository.findAll();
		
	}
	@Override
	public Book addBooks(Book book) {
		return bookRepository.save(book);
		
	}
	@Override
	public Optional<Book> getBookById(Long id) {
		return bookRepository.findById(id);
		
	}
	@Override
	public Book updateBook(Long id, Book book) {
		Book existingBook = bookRepository.findById(id)
		        .orElse(null);
		if(existingBook!=null) {
			 existingBook.setTitle(book.getTitle());
			 existingBook.setAuthor(book.getAuthor());
			 existingBook.setDescription(book.getDescription());
	         existingBook.setPrice(book.getPrice());
			return bookRepository.save(existingBook);
		}else {
			throw new RuntimeException("User not found with id: "+ id);
		}

	}
	@Override
	public void deleteBook(Long id) {
		bookRepository.deleteById(id);		
	}
	
	

	
}
