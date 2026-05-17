package com.example.library.Service;

import com.example.library.DTO.TxnRequest;
import com.example.library.Exception.TxnException;
import com.example.library.Model.Book.Book;
import com.example.library.Model.Transaction.Txn;
import com.example.library.Model.Transaction.TxnStatus;
import com.example.library.Model.User.User;
import com.example.library.Repository.TxnRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class TxnService {
    @Autowired
    private TxnRepository txnRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private BookService bookService;

    @Value("${book.valid.upto}")
    private int validDays;

    @Value("${book.fine.amount.per.day}")
    private int fineAmountPerDay;

    // student exist
    // book exists and available
    // create txn
    // mark book as taken in table

    public User getUserFromDB(TxnRequest txnRequest) throws TxnException {
        List<User> userFromDB = userService.findByPhone(txnRequest.getUserPhone());
        if(userFromDB.isEmpty()){
            throw new TxnException("Student Not there");
        }
        return userFromDB.get(0);
    }

    public Book getBookFromDB(TxnRequest txnRequest) throws TxnException{
        List<Book> bookFromDB = bookService.findByBookNumber(txnRequest.getBookNumber());
        if(bookFromDB.isEmpty()){
            throw new TxnException("Book not Found");
        }
        return bookFromDB.get(0);
    }

    @Transactional(rollbackOn = {TxnException.class})
    public String createTransaction(TxnRequest txnRequest, User user, Book book) throws TxnException{
        String txnId = UUID.randomUUID().toString();
        Txn txn = Txn.builder().txnId(txnId).book(book).user(user).build();
        txn.setTxnStatus(TxnStatus.ISSUED);
        txnRepository.save(txn);
        book.setUser(user);
        bookService.updateBookData(book);
        return txnId;
    }

    public String createTxn(TxnRequest txnRequest) throws TxnException {
        User user = getUserFromDB(txnRequest);
        Book book = getBookFromDB(txnRequest);
        if(book.getUser()!=null){
            throw new TxnException("Book is already occupied");
        }
        return createTransaction(txnRequest, user, book);
    }

    @Transactional(rollbackOn = {TxnException.class})
    public int returnBook(TxnRequest txnRequest) throws TxnException {
        User user = getUserFromDB(txnRequest);
        Book book = getBookFromDB(txnRequest);
        if(book.getUser() != user){
            throw new TxnException("Book is not assigned to this user");
        }
        Txn txn = txnRepository.findByUserPhoneAndBookBookNumberAndTxnStatus(user.getPhone(), book.getBookNumber(), TxnStatus.ISSUED);
        int settlementAmount = calculateSettlementAmt(txn, book.getSecurityAmt());
        book.setUser(null);
        bookService.updateBookData(book);
        if(settlementAmount == book.getSecurityAmt()){
            txn.setTxnStatus(TxnStatus.RETURNED);
        }else{
            txn.setTxnStatus(TxnStatus.FINED);
        }
        txn.setSettlementAmount(settlementAmount);
        txnRepository.save(txn);
        return settlementAmount;
    }

    public int calculateSettlementAmt(Txn txn, Integer securityAmt){
        long issueDate = txn.getCreatedOn().getTime();
        long returnDate = System.currentTimeMillis();
        long timeDifference = returnDate - issueDate;
        int daysPassed = (int) TimeUnit.DAYS.convert(timeDifference,TimeUnit.MILLISECONDS);
        if(daysPassed > validDays){
            return securityAmt -  (daysPassed - validDays)*fineAmountPerDay;
        }
        return securityAmt;
    }
}
