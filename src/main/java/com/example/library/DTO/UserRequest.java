package com.example.library.DTO;

import com.example.library.Model.User.User;
import com.example.library.Model.User.UserStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    @NotBlank(message = "User Name should not be blank")
    private String name;
    @NotBlank(message = "User Phone should not be blank")
    private String phone;
    @NotBlank(message = "User Email should not be blank")
    private String email;
    @NotNull (message = "User Status should not be blank")
    private UserStatus userStatus;

    public User toUser() {
        return User.builder().name(this.name).phone(this.phone).email(this.email).userStatus(UserStatus.ACTIVE).build();
    }
}
