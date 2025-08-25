package com.elasticsearch.implementation.ElasticSearch.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elasticsearch.implementation.ElasticSearch.Repository.BookRepository;
import com.elasticsearch.implementation.ElasticSearch.model.Book;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
	
	@Autowired
	private BookRepository bookRepository;
	
	@PostMapping
    public Book createBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    @GetMapping("/{id}")
    public Optional<Book> getBook(@PathVariable String id) {
        return bookRepository.findById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable String id, @RequestBody Book book) {
        book.setId(id);
        return bookRepository.save(book);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable String id) {
        bookRepository.deleteById(id);
    }
    
    @GetMapping("author/{author}")
    public List<Book> getBooksByAuthor(@PathVariable String author) {
    	System.out.println("author name : "+ author);
    	return bookRepository.findByAuthor(author);
    }
    
    @GetMapping("title/{title}")
    public List<Book> getBooksByTitle(@PathVariable String title) {
    	System.out.println("title name : "+ title);
    	return bookRepository.findByAuthor(title);
    }

}
