package com.akshat.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.akshat.main.entity.Book;
import com.akshat.main.service.BookService;

@RestController
public class BookController {

	@Autowired
	private BookService bookServices;
	
	@GetMapping("/")
	public List<Book> getAllBooks(){
		return bookServices.getAllBooks();
	}
	
	@GetMapping("/book/{id}")
	public ResponseEntity<Book> getBookDetails(@PathVariable Long id){
		Book book=bookServices.getBookById(id).orElse(null);
		if(book!=null) {
			return ResponseEntity.ok().body(book);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/book")
	public ResponseEntity<Book> addAllBook(@RequestBody Book book) {
		Book savedBook=bookServices.addBooks(book);
		return ResponseEntity.status(201).body(savedBook);
	}
	
	@PutMapping("book/{id}")
	public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book){
		Book updatedBook=bookServices.updateBook(id, book);
		if(updatedBook!=null) {
			return ResponseEntity.ok(updatedBook);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteBook(@PathVariable Long id){
		bookServices.deleteBook(id);
		return ResponseEntity.ok("Book deleted successfully");
	}
}
