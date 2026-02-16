package com.babyprojects.bookcatalog.service;

import com.babyprojects.bookcatalog.dto.BookDto;
import com.babyprojects.bookcatalog.entity.BookEntity;
import com.babyprojects.bookcatalog.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service converts between Entity (DB) and DTO (API). Repository works with entities.
 */
@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookDto> findAll() {
        return bookRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Optional<BookDto> findById(String id) {
        return bookRepository.findById(id).map(this::toDto);
    }

    public BookDto create(BookDto dto) {
        BookEntity entity = new BookEntity(dto.getTitle(), dto.getAuthor());
        entity = bookRepository.save(entity);
        return toDto(entity);
    }

    public Optional<BookDto> update(String id, BookDto dto) {
        return bookRepository.findById(id)
                .map(entity -> {
                    entity.setTitle(dto.getTitle());
                    entity.setAuthor(dto.getAuthor());
                    return bookRepository.save(entity);
                })
                .map(this::toDto);
    }

    public boolean delete(String id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private BookDto toDto(BookEntity e) {
        return new BookDto(e.getId(), e.getTitle(), e.getAuthor());
    }
}
