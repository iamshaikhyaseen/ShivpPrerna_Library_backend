package com.ys_tech.library_backend.service;

import com.ys_tech.library_backend.ExceptionHandler.GlobalException;
import com.ys_tech.library_backend.model.Book;
import com.ys_tech.library_backend.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository=bookRepository;
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

//    public List<Book> getAllAvailableBooks(){
//        List<Book> bookList=getAllBooks();
//        bookList.removeIf(book -> !book.getIsAvailable());
//        return bookList;
//    }

    public Book getBookById(Long id){
        Optional<Book> optionalBook= bookRepository.findById(id);
        if (optionalBook.isPresent()) return optionalBook.get();
        else throw new GlobalException("Book not found with id: "+id);
    }
}
