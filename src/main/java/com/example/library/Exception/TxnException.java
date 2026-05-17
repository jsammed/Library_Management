package com.example.library.Exception;

import com.example.library.Model.Transaction.Txn;

public class TxnException extends Exception{
    public TxnException(String msg){
        super(msg);
    }
}
