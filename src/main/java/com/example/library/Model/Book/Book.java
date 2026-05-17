package com.example.library.Model.Book;

import com.example.library.Model.Author.Author;
import com.example.library.Model.Transaction.Txn;
import com.example.library.Model.User.User;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 25, nullable = false)
    private String title;

    @Column(nullable = false, unique = true)
    private String bookNumber;

    @Enumerated(value = EnumType.STRING)
    private BookType bookType;

    private Integer securityAmt;

    @ManyToOne
    @JoinColumn
    private User user;

    @ManyToOne
    @JoinColumn
    @JsonIgnoreProperties(value = {"bookList"})
    private Author author;

    @OneToMany(mappedBy = "book")
    private List<Txn> txnList;

    @CreationTimestamp(source = SourceType.DB)
    private Date createdOn;

    @CreationTimestamp(source = SourceType.DB)
    private Date updatedOn;
}
