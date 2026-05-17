package com.example.library.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TxnRequest {
    @NotBlank(message = "User Phone should not be blank")
    private String userPhone;
    @NotBlank(message = "Book Number should not be blank")
    private String bookNumber;
}
