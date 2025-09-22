package com.jlr.book.demo.Controller;


import com.jlr.book.demo.Entity.Book;
import com.jlr.book.demo.Entity.apiResponseDto;
import com.jlr.book.demo.Service.Book_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bookapp")
@CrossOrigin
public class Book_Controller {

    @Autowired
    public Book_Service bookService;

    @GetMapping("/Allbook")
    public ResponseEntity<apiResponseDto<List<Book>>> getAllBook(Book book) {
        List<Book> books = bookService.GetAllUser(book);
        apiResponseDto<List<Book>> responseDto = new apiResponseDto<>("Success","Data Fetched Successfuuly",books);
        return ResponseEntity.ok(responseDto);

    }

    @PostMapping("/Addbook")
    public ResponseEntity<apiResponseDto<Book>> addBook(@RequestBody Book book){
        Book books =  bookService.AddUser(book);
        apiResponseDto<Book> responseDto = new apiResponseDto<>("Created","Book Added Successfully",books);
        return ResponseEntity.ok(responseDto);
    }

    @PutMapping("/updateBook/{id}")
    public ResponseEntity<apiResponseDto<Book>> updateBook(@PathVariable String id,  @RequestBody Book book){
        Book books =  bookService.updateBook(book);
        apiResponseDto<Book> responseDto = new apiResponseDto<>("Updated","Data Update Sucessfully",books);
        return ResponseEntity.ok(responseDto);

    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<apiResponseDto> deleteBook(@PathVariable String id){
        bookService.delete_book(id);
        apiResponseDto<String> responseDto = new apiResponseDto<>("Deleted","Book Deleted Successfully",id);
        return ResponseEntity.ok(responseDto);
    }



}
