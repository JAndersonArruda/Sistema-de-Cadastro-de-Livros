package com.ferrazarrudajose.msbookmanager.domain.repository;

import com.ferrazarrudajose.msbookmanager.domain.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, String> {
}
