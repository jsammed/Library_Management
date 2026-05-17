package com.example.library.Repository;

import com.example.library.Model.Transaction.Txn;
import com.example.library.Model.Transaction.TxnStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TxnRepository extends JpaRepository<Txn,Integer> {
    Txn findByUserPhoneAndBookBookNumberAndTxnStatus(String phoneNo, String bookNo, TxnStatus txnStatus);
}
