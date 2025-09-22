package com.jlr.book.demo.Service;


import com.jlr.book.demo.Entity.Book;
import com.jlr.book.demo.Repository.BookRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Book_Service {

    @Autowired
    public BookRepositories bookRepositories;

    public Book AddUser(Book book) {
        return bookRepositories.save(book);
    }

    public List<Book> GetAllUser(Book book) {
        return bookRepositories.findAll();
    }

    public Book updateBook(Book book) {
        Book Existing_book = bookRepositories.findById(book.getId()).orElseThrow(() -> new RuntimeException("Id Not found"));
        Existing_book.setBook_Name(book.getBook_Name());
        Existing_book.setBook_Author_Name(book.getBook_Author_Name());
        Existing_book.setBook_Price(book.getBook_Price());
        return bookRepositories.save(Existing_book);
    }


    public void delete_book(String id){
        bookRepositories.deleteById(id);
    }
}