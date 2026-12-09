package com.example.bankingmanagement.controller;

import com.example.bankingmanagement.model.Account;
import com.example.bankingmanagement.service.AccountService;
import com.example.bankingmanagement.util.RequestUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Account create(@Valid @RequestBody Account entity) {
        return service.create(entity);
    }

    @GetMapping
    public List<Account> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Account getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Account update(@PathVariable Long id, @Valid @RequestBody Account entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "Account deleted successfully with id: " + id);
    }

    @GetMapping("/type/{accountType}")
    public List<Account> getByAccountTypeIgnoreCase(@PathVariable String accountType) {
        return service.getByAccountTypeIgnoreCase(accountType);
    }

    @GetMapping("/high-balance")
    public List<Account> getByBalanceGreaterThan(@RequestParam(defaultValue = "100000") Double above) {
        return service.getByBalanceGreaterThan(above);
    }

    @PutMapping("/{id}/holder")
    public Account updateHolderDetails(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return service.updateHolderDetails(id,
                RequestUtil.optionalString(body, "accountHolderName"),
                RequestUtil.optionalString(body, "email"),
                RequestUtil.optionalString(body, "branch"));
    }
}
