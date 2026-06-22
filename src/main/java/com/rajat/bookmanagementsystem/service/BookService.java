package com.rajat.bookmanagementsystem.service;

import com.rajat.bookmanagementsystem.model.Book;
import com.rajat.bookmanagementsystem.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
   private final BookRepository bookRepository;

   public BookService(BookRepository bookRepository){
       this.bookRepository=bookRepository;
   }

   public List<Book> getBooks(){
       return bookRepository.findAll();
   }
   public void addBook(Book book){
       bookRepository.save(book);
   }
   public void deleteBook(String isbn){
       bookRepository.deleteById(isbn);
   }
   public void updateBook(String isbn,Book updateBook){
       var bookOptional=bookRepository.findById(isbn);
       if(bookOptional.isPresent()){
           Book book= bookOptional.get();
           book.setTitle(updateBook.getTitle());
           book.setAuthor(updateBook.getAuthor());
           book.setPrice(updateBook.getPrice());
           bookRepository.save(book);
       }
   }
}
