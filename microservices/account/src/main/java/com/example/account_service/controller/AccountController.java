package com.example.account_service.controller;

import com.example.account_service.dtoo.AccountResponse;
import com.example.account_service.entity.Account;
import com.example.account_service.dtoo.DepartmentDto;
import com.example.account_service.feign.DepartmentClient;
import com.example.account_service.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private DepartmentClient departmentClient;

    @PostMapping
    public Account create(@RequestBody Account account) {
        return accountRepository.save(account);
    }

    @GetMapping("/{id}")
    public AccountResponse get(@PathVariable Long id) {
        Account account = accountRepository.findById(id).orElse(null);
        if (account == null) return null;
        DepartmentDto department = departmentClient.getDepartment(account.getDepartmentId());
        return new AccountResponse(account, department);
    }

    @GetMapping
    public List<Account> getAll() {
        return accountRepository.findAll();
    }
}
