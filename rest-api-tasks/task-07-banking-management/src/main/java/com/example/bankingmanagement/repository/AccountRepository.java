package com.example.bankingmanagement.repository;

import com.example.bankingmanagement.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {

    boolean existsByAccountNumber(String accountNumber);
    boolean existsByAccountNumberAndAccountIdNot(String accountNumber, Long id);

    List<Account> findByAccountTypeIgnoreCase(String accountType);

    List<Account> findByBalanceGreaterThan(Double above);
}
