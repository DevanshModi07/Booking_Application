package com.jlr.book.demo.Entity;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "Books")
public class Book {

    @Id
    private String id;
    private String book_Name;
    private String book_Author_Name;
    private double book_Price;

}

