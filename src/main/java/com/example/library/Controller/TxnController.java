package com.example.library.Controller;

import com.example.library.DTO.TxnRequest;
import com.example.library.Exception.TxnException;
import com.example.library.Service.TxnService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/txn")
public class TxnController {

    @Autowired
    private TxnService txnService;

    @PostMapping("/createTxn")
    public ResponseEntity<String> createTxn(@RequestBody TxnRequest txnRequest) throws TxnException {
        String TxnId =  txnService.createTxn(txnRequest);
        return new ResponseEntity<>(TxnId,HttpStatus.OK);
    }

    @PutMapping("/returnBook")
    public ResponseEntity<Integer> returnBook(@RequestBody TxnRequest txnRequest) throws TxnException {
        int TxnId = txnService.returnBook(txnRequest);
        return new ResponseEntity<>(TxnId,HttpStatus.OK);
    }
}
