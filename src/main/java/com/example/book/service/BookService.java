package com.example.book.service;

import com.example.book.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public BookService() {
        // Dữ liệu mẫu giống slide
        books.add(new Book(idCounter.incrementAndGet(), "Spring boot", "Huy Cuong"));
        books.add(new Book(idCounter.incrementAndGet(), "Spring Boot V2 Anh", "Sam Xoa"));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();
    }

    public void addBook(Book book) {
        book.setId(idCounter.incrementAndGet());
        books.add(book);
    }

    public void updateBook(Book updatedBook) {
        getBookById(updatedBook.getId()).ifPresent(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
        });
    }

    public void deleteBook(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }
}
