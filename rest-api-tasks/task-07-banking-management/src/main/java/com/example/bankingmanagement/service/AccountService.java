package com.example.bankingmanagement.service;

import com.example.bankingmanagement.exception.*;
import com.example.bankingmanagement.model.Account;
import com.example.bankingmanagement.repository.AccountRepository;
import com.example.bankingmanagement.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account create(Account entity) {
        entity.setAccountId(null);
        if (repository.existsByAccountNumber(entity.getAccountNumber())) {
            throw new DuplicateResourceException("Account already exists with accountNumber: " + entity.getAccountNumber());
        }
        return repository.save(entity);
    }

    public List<Account> getAll() {
        return repository.findAll();
    }

    public Account getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
    }

    public Account update(Long id, Account entity) {
        Account existing = getById(id);
        if (repository.existsByAccountNumberAndAccountIdNot(entity.getAccountNumber(), id)) {
            throw new DuplicateResourceException("Account already exists with accountNumber: " + entity.getAccountNumber());
        }
        existing.setAccountHolderName(entity.getAccountHolderName());
        existing.setAccountNumber(entity.getAccountNumber());
        existing.setAccountType(entity.getAccountType());
        existing.setBranch(entity.getBranch());
        existing.setBalance(entity.getBalance());
        existing.setEmail(entity.getEmail());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Account existing = getById(id);
        repository.delete(existing);
    }

    public List<Account> getByAccountTypeIgnoreCase(String accountType) {
        return repository.findByAccountTypeIgnoreCase(accountType);
    }

    public List<Account> getByBalanceGreaterThan(Double above) {
        return repository.findByBalanceGreaterThan(above);
    }

    public Account updateHolderDetails(Long id, String holderName, String email, String branch) {
        if (holderName == null && email == null && branch == null) {
            throw new BadRequestException("Provide at least one of: accountHolderName, email, branch");
        }
        Account account = getById(id);
        if (holderName != null) {
            account.setAccountHolderName(holderName);
        }
        if (email != null) {
            account.setEmail(email);
        }
        if (branch != null) {
            account.setBranch(branch);
        }
        return repository.save(account);
    }
}
