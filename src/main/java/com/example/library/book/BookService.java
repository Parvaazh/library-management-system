package com.example.library.book;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findBooks(String query, String status) {
        List<Book> books = StringUtils.hasText(query)
                ? bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrIsbnContainingIgnoreCase(query, query, query)
                : bookRepository.findAll();

        if (!StringUtils.hasText(status) || "ALL".equalsIgnoreCase(status)) {
            return books;
        }

        BookStatus bookStatus = BookStatus.valueOf(status.toUpperCase());
        return books.stream()
                .filter(book -> book.getStatus() == bookStatus)
                .toList();
    }

    public Book save(Book book) {
        book.setTitle(book.getTitle().trim());
        book.setAuthor(book.getAuthor().trim());
        book.setCategory(book.getCategory().trim());
        book.setIsbn(book.getIsbn().trim());
        return bookRepository.save(book);
    }

    public Book findById(long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
    }

    public long countAll() {
        return bookRepository.count();
    }

    public long countAvailable() {
        return bookRepository.findByStatus(BookStatus.AVAILABLE).size();
    }

    public long countIssued() {
        return bookRepository.findByStatus(BookStatus.ISSUED).size();
    }
}
