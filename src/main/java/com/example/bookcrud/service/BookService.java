package com.example.bookcrud.service;

import com.example.bookcrud.model.Book;

import java.util.List;

public interface BookService {

    List<Book> getAllBooks();

    Book getBookById(Long id);

    Book createBook(Book book);

    Book updateBook(Long id, Book book);

    void deleteBook(Long id);

    List<Book> searchByAuthor(String author);

    List<Book> searchByTitle(String title);
}
