package com.babyprojects.bookcatalog.repository;

import com.babyprojects.bookcatalog.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JpaRepository gives us findAll(), findById(), save(), deleteById() for free.
 */
@Repository
public interface BookRepository extends JpaRepository<BookEntity, String> {
}
