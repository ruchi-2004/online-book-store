package com.bookstore.service;

import com.bookstore.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    public BookService() {
        books.add(new Book(1, "Java Basics", "James", 500));
        books.add(new Book(2, "Spring Boot", "John", 700));
        books.add(new Book(3, "Web Development", "David", 650));
    }

    public List<Book> getAllBooks() {
        return books;
    }
}
