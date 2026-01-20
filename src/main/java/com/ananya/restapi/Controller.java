package com.ananya.restapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Controller {
    @Autowired
    private Service bookservice;
    @GetMapping("/books")
    public List<Book> getBooks(){
        return this.bookservice.getAllBooks();
    }
    @GetMapping("/books/{id}")
    public Book getbook(@PathVariable("id" )int id){
        return bookservice.getbookbyid(id);
    }
    @PostMapping("/books")
        public Book addBook(@RequestBody Book book){
        Book b=this.bookservice.addBook(book);
        return book;
    }
    @DeleteMapping("/books/{bookId}")
    public void deletebook(@PathVariable("bookId") int bookId){
        this.bookservice.deleteBook(bookId);
    }
    @PutMapping("/books/{bookId}")
    public Book updatebook(@RequestBody Book book,@PathVariable("bookId")int bookId){
        this.bookservice.updatebook(book,bookId);
        return book;
    }
}
