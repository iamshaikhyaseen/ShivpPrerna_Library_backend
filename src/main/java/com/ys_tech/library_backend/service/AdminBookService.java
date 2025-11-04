package com.ys_tech.library_backend.service;

import com.ys_tech.library_backend.DTO.Request.AddBookRequest;
import com.ys_tech.library_backend.ExceptionHandler.GlobalException;
import com.ys_tech.library_backend.model.Admin;
import com.ys_tech.library_backend.model.Book;
import com.ys_tech.library_backend.repository.AdminRepository;
import com.ys_tech.library_backend.repository.BookRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminBookService extends BookService {

    private final PasswordEncoder encoder;
    private final AdminRepository adminRepository;
    private final BookRepository bookRepository;

    public AdminBookService(AdminRepository adminRepository,BookRepository bookRepository,PasswordEncoder encoder){
        super(bookRepository);
        this.bookRepository=bookRepository;
        this.adminRepository=adminRepository;
        this.encoder=encoder;

    }
    public Book addBook(AddBookRequest request){
        if (bookRepository.existsById(request.getId())) throw new GlobalException("Book already exists with id: "+request.getId());
        if (request.getTitle()==null || request.getRackNo()==null || request.getCategory()==null || request.getAuthor()==null) throw new GlobalException("Please enter all the fields");
        Book book=new Book(request.getId(), request.getTitle(), request.getAuthor(),request.getCategory(), request.getRackNo());
        return bookRepository.save(book);
    }

    public List<Book> addAllBooks(List<AddBookRequest> requestList){
        List<Book> bookList=new ArrayList<>(requestList.size());
        for(AddBookRequest request:requestList){
            if (bookRepository.existsById(request.getId())) throw new GlobalException("Book already exist with id: "+request.getId());
            if (bookRepository.existsByTitle(request.getTitle())) throw new GlobalException("Book already exist with title: "+request.getTitle());
            Book book=new Book(request.getId(),request.getTitle(),request.getAuthor(),request.getCategory(), request.getRackNo());
            bookList.add(book);
        }
        return bookRepository.saveAll(bookList);
    }

    public Book updateBook(Long id,AddBookRequest request){
        Book book=getBookById(id);
        book.setAuthor(request.getAuthor());
        book.setCategory(request.getCategory());
        book.setTitle(request.getTitle());
        return bookRepository.save(book);
    }

    public void deleteBook(Long id){
        if(!bookRepository.existsById(id)) throw new GlobalException("Book not present with id: "+id);
        bookRepository.deleteById(id);
    }

    public void deleteAllBooks(){
        bookRepository.deleteAll();
    }

    public Admin createAdmin(String email,String password){
        Admin admin=new Admin();
        admin.setEmail(email);
        admin.setPassword(encoder.encode(password));
          return adminRepository.save(admin);
    }

}
