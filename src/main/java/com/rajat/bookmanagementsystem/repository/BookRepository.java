package com.rajat.bookmanagementsystem.repository;

import com.rajat.bookmanagementsystem.model.Book;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookRepository extends MongoRepository<Book,String > {
}
