package com.example.library.Controller;


import com.example.library.DTO.UserRequest;
import com.example.library.Model.User.User;
import com.example.library.Model.User.UserType;
import com.example.library.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/addStudent")
    public User addStudent(@RequestBody UserRequest userRequest){
        User newStudent = userRequest.toUser();
        newStudent.setUserType(UserType.Student);
        return userService.addStudent(newStudent);
    }

    @PostMapping("/addAdmin")
    public User addAdmin(@RequestBody UserRequest userRequest){
        return User.builder().build();
    }

    @GetMapping("/filter")
    public List<User> filter(@RequestParam("filterBy") String filters,
                             @RequestParam("operator") String operators,
                             @RequestParam("values") String values){
        return userService.filter(filters,operators,values);
    }
}
