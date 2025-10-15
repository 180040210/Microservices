package com.transaction_history_service.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.transaction_history_service.entity.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByCardApplicationId(Long cardApplicationId);
//    @Query("SELECT t FROM Transaction t WHERE t.dateTime BETWEEN :start AND :end")
//    List<Transaction> findTransactionsBetween(@Param("start") LocalDateTime start, 
//                                              @Param("end") LocalDateTime end);

  


}
