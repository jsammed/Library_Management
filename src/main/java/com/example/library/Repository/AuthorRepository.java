package com.example.library.Repository;

import com.example.library.Model.Author.Author;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AuthorRepository extends JpaRepository<Author,Integer> {

    // by default everything is public in interface
    @Query(value = "Select * from author where email = :email", nativeQuery = true)
    Author getAuthorByEmail(String email);
}
