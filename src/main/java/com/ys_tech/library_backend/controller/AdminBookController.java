package com.ys_tech.library_backend.controller;

import com.ys_tech.library_backend.DTO.Request.AddBookRequest;
import com.ys_tech.library_backend.model.Book;
import com.ys_tech.library_backend.service.AdminBookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/books")
public class AdminBookController {

    private final AdminBookService adminBookService;

    public AdminBookController(AdminBookService adminBookService){
        this.adminBookService=adminBookService;
    }

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody AddBookRequest request){
        Book book=adminBookService.addBook(request);
        return new ResponseEntity<>(book, HttpStatus.CREATED);
    }

    @PostMapping("/addAllBooks")
    public ResponseEntity<List<Book>> addAllBooks(@RequestBody List<AddBookRequest> requestList){
        List<Book> bookList=adminBookService.addAllBooks(requestList);
        return new ResponseEntity<>(bookList,HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id){
        adminBookService.deleteBook(id);
        return new ResponseEntity<>("Book deleted with id: "+id,HttpStatus.OK);
    }

    @DeleteMapping("/deleteAllBooks")
    public ResponseEntity<String> deleteAllBooks(){
        adminBookService.deleteAllBooks();
        return new ResponseEntity<>("All Books deleted",HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable long id,@RequestBody AddBookRequest request){
        Book book=adminBookService.updateBook(id,request);
        return new ResponseEntity<>(book,HttpStatus.CREATED);
    }

}
