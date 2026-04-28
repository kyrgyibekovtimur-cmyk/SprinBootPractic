package org.example.sprinbootpractic.repository;

import org.example.sprinbootpractic.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface BookRepository extends JpaRepository<Book,Long> {

    @Query("select b from Book b where b.author is null")
    List<Book> getAllBooksWithoutAuthor();
    @Query("select b from Book b where b.author.firstName = :firstName")
    List<Book> getAllBooksWithAuthorName(@Param("firstName") String firstName);
}
