package com.example.library.DTO;

import com.example.library.Model.Author.Author;
import com.example.library.Model.Book.Book;
import com.example.library.Model.Book.BookType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {
    @NotBlank(message = "Book Title should not be blank")
    private String bookTitle;
    @NotBlank(message = "Book Title should not be blank")
    private String bookNumber;
    @NotNull(message = "Book Type should not be blank")
    private BookType bookType;
    @NotNull(message = "Book Amt should not be blank")
    private Integer securityAmount;
    @NotBlank(message = "Author Name should not be blank")
    private String authorName;
    @NotBlank(message = "Author Email should not be blank")
    private String authorEmail;

    public Author toAuthor(){
        return Author.builder().email(this.authorEmail).name(this.authorName).build();
    }

    public Book toBook(){
        return Book.builder()
                .bookNumber(this.bookNumber)
                .bookType(this.bookType)
                .title(this.bookTitle)
                .securityAmt(this.securityAmount)
                .build();
    }
}
