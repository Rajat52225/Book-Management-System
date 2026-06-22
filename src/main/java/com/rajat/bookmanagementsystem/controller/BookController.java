package com.rajat.bookmanagementsystem.controller;

import com.rajat.bookmanagementsystem.model.Book;
import com.rajat.bookmanagementsystem.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController{
    private final BookService bookService;
    public BookController(BookService bookService){
        this.bookService=bookService;
    }
    @GetMapping("/books")
    public List<Book> getBooks(){
        return bookService.getBooks();
    }
    @PostMapping("/books")
    public void addBook(@RequestBody Book book){
        bookService.addBook(book);
    }
    @DeleteMapping("/books/{isbn}")
    public void deleteBook(@PathVariable String isbn){
        bookService.deleteBook(isbn);
    }
    @PutMapping("books/{isbn}")
    public void updateBook(@PathVariable String isbn,@RequestBody Book updateBook){
        bookService.updateBook(isbn,updateBook);
    }

}
