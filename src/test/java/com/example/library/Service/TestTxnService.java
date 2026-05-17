package com.example.library.Service;

import com.example.library.DTO.TxnRequest;
import com.example.library.Exception.TxnException;
import com.example.library.Model.Book.Book;
import com.example.library.Model.Transaction.Txn;
import com.example.library.Model.User.User;
import com.example.library.Repository.TxnRepository;
import jakarta.validation.constraints.AssertTrue;
import org.aspectj.lang.annotation.Before;
import org.assertj.core.api.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.util.ReflectionTestUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
public class TestTxnService {

    @InjectMocks
    private TxnService txnService;

    @Mock
    private TxnRepository txnRepository;

    @Mock
    private UserService userService;

    @Mock
    private BookService bookService;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.initMocks(this);
        ReflectionTestUtils.setField(txnService,"validDays", 12);
        ReflectionTestUtils.setField(txnService,"fineAmountPerDay", 2);
    }


    @Test
    public void testCalculateSettlementAmt() throws ParseException {
        Date date = new SimpleDateFormat("yyyy-MM-dd").parse("2026-05-1");
        Txn txn = Txn.builder().createdOn(date).build();
        int calculatedAmt = txnService.calculateSettlementAmt(txn,100);
        assertEquals(92, calculatedAmt);
    }

    @Test
    public void testGetUserFromDB() throws TxnException {
        TxnRequest txnRequest = TxnRequest.builder().build();
        when(userService.findByPhone(any())).thenReturn(Collections.emptyList());
        // Act & Assert
        assertThrows(TxnException.class, () -> {
            txnService.getUserFromDB(txnRequest);
        });
    }

    @Test
    public void testGetUserFromDBWhenNoException() throws TxnException {
        TxnRequest txnRequest = TxnRequest.builder().build();
        User user = User.builder().id(1).build();
        List<User> userList = new ArrayList<>();
        userList.add(user);
        when(userService.findByPhone(any())).thenReturn(userList);
        User output = txnService.getUserFromDB(txnRequest);
        assertEquals(user.getId(),output.getId());
    }

    @Test
    public void testReturnBook() throws ParseException, TxnException {
        TxnRequest txnRequest = TxnRequest.builder().build();

        User user = User.builder().id(1).build();
        List<User> userList = new ArrayList<>();
        userList.add(user);
        when(userService.findByPhone(any())).thenReturn(userList);

        Book book = Book.builder().id(1).user(user).bookNumber("1").securityAmt(100).build();
        List<Book> bookList = new ArrayList<>();
        bookList.add(book);
        when(bookService.findByBookNumber(any())).thenReturn(bookList);

        Date date = new SimpleDateFormat("yyyy-MM-dd").parse("2026-05-01");
        Txn txn = Txn.builder().id(1).user(user).book(bookList.get(0)).createdOn(date).build();
        when(txnRepository.findByUserPhoneAndBookBookNumberAndTxnStatus(any(),any(), any())).thenReturn(txn);
        int fine  = txnService.returnBook(txnRequest);
        assertEquals(92,fine);
    }
}
