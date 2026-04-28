package org.example.sprinbootpractic;

import org.example.sprinbootpractic.entity.Book;
import org.example.sprinbootpractic.service.AuthorService;
import org.example.sprinbootpractic.service.BookService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SprinBootPracticApplication {

    public static void main(String[] args) {
        ApplicationContext context= SpringApplication.run(SprinBootPracticApplication.class, args);
        AuthorService authorService = context.getBean(AuthorService.class);
        BookService bookService = context.getBean(BookService.class);
        bookService.saveBook(new Book("history"));
        authorService.saveAuthor("");
    }

}
