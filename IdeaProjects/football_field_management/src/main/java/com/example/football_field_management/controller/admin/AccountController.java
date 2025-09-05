package com.example.football_field_management.controller.admin;

import com.example.football_field_management.model.Account;
<<<<<<< HEAD
import com.example.football_field_management.service.Admin.users.AccountService;
=======
import com.example.football_field_management.service.user.AccountService;
>>>>>>> 529b99f772a808895156397afae021dce41aec9c
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }
}