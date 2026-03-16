package com.controller;


import com.entity.Book;
import com.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
    private final BookRepository bookRepository;


     @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // @PostMapping
    // @ResponseStatus(HttpStatus.CREATED)
    // public Book createBook(@RequestBody Book book) {
    //     return bookRepository.save(book);
    // }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Book not found with id" ));
    }

   
}