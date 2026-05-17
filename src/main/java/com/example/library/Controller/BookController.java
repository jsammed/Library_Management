package com.example.library.Controller;

import com.example.library.DTO.BookRequest;
import com.example.library.Model.Book.Book;
import com.example.library.Model.Filter.FilterType;
import com.example.library.Model.Filter.OperatorType;
import com.example.library.Service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/addBook")
    public Book addBook(@RequestBody @Valid BookRequest bookRequest){
        // validation before the business logic?
        // validation dependency should be should rather than manually checking all
        // to call the business logic
        Book book = bookService.addBook(bookRequest);

        // return the accurate/ required  data
        return book;
    }

    @GetMapping("/filterBy")
    public List<Book> filterBy(@RequestParam("filterBy")FilterType filterType,
                               @RequestParam("operator") OperatorType operatorType,
                               @RequestParam("value") String value){
        return bookService.findBy(filterType, operatorType, value);
    }

}
// creating a row in book table
// insert the info related to author ( if author not present in author table)
