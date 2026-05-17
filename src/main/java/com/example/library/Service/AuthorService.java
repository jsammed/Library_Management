package com.example.library.Service;

import com.example.library.Model.Author.Author;
import com.example.library.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    public Author getAuthorByEmail(String authorEmail) {
        return authorRepository.getAuthorByEmail(authorEmail);
    }
}
