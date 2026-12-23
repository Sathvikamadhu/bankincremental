package com.edutech.progressive.controller;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
 
import com.edutech.progressive.entity.Accounts;

import com.edutech.progressive.exception.AccountNotFoundException;

import com.edutech.progressive.service.impl.AccountServiceImplJpa;
 
import java.util.List;
 
@RestController

@RequestMapping("/accounts")

public class AccountController {
 
    @Autowired

    private AccountServiceImplJpa accountServiceImplJpa;
 
    @GetMapping

    public ResponseEntity<List<Accounts>> getAllAccounts() {

        try {

            return ResponseEntity.ok(accountServiceImplJpa.getAllAccounts());

        } catch (Exception e) {

            return ResponseEntity.internalServerError().build();

        }

    }
 
    @GetMapping("/{accountId}")

    public ResponseEntity<?> getAccountById(@PathVariable int accountId) {

        try {

            Accounts account = accountServiceImplJpa.getAccountById(accountId);

            return ResponseEntity.ok(account);

        } catch (AccountNotFoundException e) {

            return ResponseEntity.status(404).body(e.getMessage());

        } catch (Exception e) {

            return ResponseEntity.internalServerError().build();

        }

    }
 
    @GetMapping("/user/{userId}")

    public ResponseEntity<List<Accounts>> getAccountsByUser(

            @PathVariable("userId") String param) {

        try {

            int userId = Integer.parseInt(param);

            return ResponseEntity.ok(accountServiceImplJpa.getAccountsByUser(userId));

        } catch (NumberFormatException e) {

            return ResponseEntity.badRequest().build();

        } catch (Exception e) {

            return ResponseEntity.internalServerError().build();

        }

    }
 
    @PostMapping

    public ResponseEntity<Integer> addAccount(@RequestBody Accounts accounts) {

        try {

            int id = accountServiceImplJpa.addAccount(accounts);

            return ResponseEntity.status(201).body(id);

        } catch (Exception e) {

            return ResponseEntity.internalServerError().build();

        }

    }
 
    @PutMapping("/{accountId}")

    public ResponseEntity<Void> updateAccount(

            @PathVariable int accountId,

            @RequestBody Accounts accounts) {

        try {

            accountServiceImplJpa.getAccountById(accountId);

            accounts.setAccountId(accountId);

            accountServiceImplJpa.updateAccount(accounts);

            return ResponseEntity.ok().build();

        } catch (AccountNotFoundException e) {

            return ResponseEntity.notFound().build();

        } catch (Exception e) {

            return ResponseEntity.internalServerError().build();

        }

    }
 
    @DeleteMapping("/{accountId}")

    public ResponseEntity<Void> deleteAccount(@PathVariable int accountId) {

        try {

            accountServiceImplJpa.getAccountById(accountId);

            accountServiceImplJpa.deleteAccount(accountId);

            return ResponseEntity.ok().build();

        } catch (AccountNotFoundException e) {

            return ResponseEntity.notFound().build();

        } catch (Exception e) {

            return ResponseEntity.internalServerError().build();

        }

    }

}
 