package org.example.sprinbootpractic.service;

import org.example.sprinbootpractic.entity.Book;

import java.util.List;

public interface BookService {
    void saveBook(Book book);
    List<Book> getAllBooks();
    void assignBookToAuthor(Long authorId, Long bookId);
    List<Book> getAllBooksWithoutAuthor();
    List<Book> getAllBooksWithAuthorName(String name);
    void deleteBookById(Long id);
}
