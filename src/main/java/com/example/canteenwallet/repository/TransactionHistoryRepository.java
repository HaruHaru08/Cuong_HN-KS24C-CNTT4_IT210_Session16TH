package com.example.canteenwallet.repository;

import com.example.canteenwallet.model.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    Page<TransactionHistory> findByWalletId(Long id, Pageable pageable);

    @Query("SELECT t from TransactionHistory t where t.amount>:amount")
    List<TransactionHistory> findTransactionHistorySort(@Param("amount") BigDecimal amount);
}
