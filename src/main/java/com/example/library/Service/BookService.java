package com.example.library.Service;

import com.example.library.DTO.BookRequest;
import com.example.library.Model.Author.Author;
import com.example.library.Model.Book.Book;
import com.example.library.Model.Filter.FilterType;
import com.example.library.Model.Filter.OperatorType;
import com.example.library.Repository.AuthorRepository;
import com.example.library.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    public Book addBook(BookRequest bookRequest) {
        Author authorFromDB = authorRepository.getAuthorByEmail(bookRequest.getAuthorEmail());
        if(authorFromDB==null){
            // make object of AuthorTable
            Author newAuthor = bookRequest.toAuthor();
            authorFromDB = authorRepository.save(newAuthor);
        }
        Book newBook =  bookRequest.toBook();
        newBook.setAuthor(authorFromDB);
        return bookRepository.save(newBook);
    }

    public List<Book> findBy(FilterType filterType, OperatorType operatorType, String value) {
        switch (filterType){
            case BOOK_TITLE :
                switch (operatorType){
                    case EQUALS :
                        return bookRepository.findByTitle(value);
                    case LIKE :
                        return bookRepository.findByTitleContaining(value);
                    default:
                        return new ArrayList<>();
                }
            default:
                return new ArrayList<>();
        }
    }

    public List<Book> findByBookNumber(String bookNumber){
        return bookRepository.findByBookNumber(bookNumber);
    }

    public void updateBookData(Book book) {
        bookRepository.save(book);
    }
}
