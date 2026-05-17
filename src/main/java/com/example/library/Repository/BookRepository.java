package com.example.library.Repository;

import com.example.library.Model.Book.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Integer> {

    List<Book> findByTitle(String title);
    List<Book> findByTitleContaining(String title);
    List<Book> findByAuthor(String author);
    List<Book> findByAuthorContaining(String author);
    List<Book> findByBookNumber(String bookNumber);
}
