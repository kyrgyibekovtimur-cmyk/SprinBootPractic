package org.example.sprinbootpractic.service.serviceimpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.sprinbootpractic.entity.Author;
import org.example.sprinbootpractic.entity.Book;
import org.example.sprinbootpractic.repository.AuthorRepository;
import org.example.sprinbootpractic.repository.BookRepository;
import org.example.sprinbootpractic.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {
private final BookRepository bookRepository;
private final AuthorRepository authorRepository;
            ;

    @Override
    public void saveBook(Book book) {
 bookRepository.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public void assignBookToAuthor(Long authorId, Long bookId) {
            Book book = bookRepository.findById(bookId)
                    .orElseThrow(() -> new NoSuchElementException("Book not found"));

            Author author = authorRepository.findById(authorId)
                    .orElseThrow(() -> new NoSuchElementException("Author not found"));

            book.setAuthor(author);
        author.getBooks().add(book);


    }

    @Override
    public List<Book> getAllBooksWithoutAuthor() {
        return bookRepository.getAllBooksWithoutAuthor();
    }

    @Override
    public List<Book> getAllBooksWithAuthorName(String name) {
        return List.of();
    }

    @Override
    public void deleteBookById(Long id) {

            if(!bookRepository.existsById(id)){
                throw  new NoSuchElementException("Book with id "+id+"is no found");

            }
            bookRepository.deleteById(id);

    }
}
