package org.example.sprinbootpractic.service.serviceimpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.sprinbootpractic.entity.Author;
import org.example.sprinbootpractic.repository.AuthorRepository;
import org.example.sprinbootpractic.service.AuthorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;
    @Override
    public void saveAuthor(Author author) {
authorRepository.save(author);
    }

    @Override
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    @Override
    public Author getAuthorById(Long id) {
        return authorRepository.getAuthorBookById(id).orElseThrow(
                ()->new NoSuchElementException("Author with id"+id+"not found")
        );
    }

    @Override
    public void updateAuthor(Long id, Author author) {
        Author newAuthor = authorRepository.findById(id).orElseThrow(
                ()->new NoSuchElementException("Author with id :"+id+"is no found")
        );
        newAuthor.setFirstName(author.getFirstName());
        newAuthor.setLastName(author.getLastName());
        newAuthor.setNationality(author.getNationality());
        authorRepository.save(newAuthor);


    }

    @Override
    public void deleteAuthor(Long id) {

            if(!authorRepository.existsById(id)){
                throw  new NoSuchElementException("Author with id "+id+"is no found");

            }
            authorRepository.deleteById(id);

    }
}
