package com.example.library.Controller;

import com.example.library.Model.Author.Author;
import com.example.library.Service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/author")
public class AuthorController {
    @Autowired
    private AuthorService authorService;

    @GetMapping("/getAuthorByEmail")
    public Author getAuthorByEmail(@Param("authorEmail") String authorEmail){
        return authorService.getAuthorByEmail(authorEmail);
    }
}
