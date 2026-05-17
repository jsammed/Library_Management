package com.example.library.Repository;

import com.example.library.Model.User.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Integer> {

    @Query(value = "select * from user where :q", nativeQuery = true)
    List<User> filterNativeQuery(StringBuilder q);

    List<User> findByPhone(String phone);
}
