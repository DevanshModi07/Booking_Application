package com.jlr.book.demo.Repository;



import com.jlr.book.demo.Entity.Book;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepositories extends MongoRepository<Book, String>{
    void deleteById();
}
