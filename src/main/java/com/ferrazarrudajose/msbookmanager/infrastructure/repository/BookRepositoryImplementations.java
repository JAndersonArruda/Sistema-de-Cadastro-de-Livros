package com.ferrazarrudajose.msbookmanager.infrastructure.repository;

import com.ferrazarrudajose.msbookmanager.domain.model.Book;
import com.ferrazarrudajose.msbookmanager.domain.repository.BookRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookRepositoryImplementations implements BookRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Book> findAll() {
        return em.createQuery("SELECT b FROM Book b", Book.class)
                .getResultList();
    }

    @Override
    public Optional<Book> findById(String id) {
        return Optional.ofNullable(em.find(Book.class, id));
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        List<Book> result = em.createQuery("""
                SELECT b FROM Book b WHERE b.isbn = :isbn
                """, Book.class)
                .setParameter("isbn", isbn)
                .getResultList();

        return result.stream().findFirst();
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        Long count = em.createQuery("""
                SELECT COUNT(b) FROM Book b WHERE b.isbn = :isbn
                """, Long.class)
                .setParameter("isbn", isbn)
                .getSingleResult();

        return count > 0;
    }

    @Override
    public Book save(Book book) {
        em.persist(book);
        return book;
    }

    @Override
    public Book update(Book book) {
        return em.merge(book);
    }

    @Override
    public void delete(Book book) {
        em.remove(book);
    }
}
