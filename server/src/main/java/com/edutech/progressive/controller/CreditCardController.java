package com.edutech.progressive.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.CreditCard;
import com.edutech.progressive.service.CreditCardService;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.dao.DataAccessException;

import java.util.List;

@RestController
@RequestMapping("/credit-cards")
public class CreditCardController {

    @Autowired
    private CreditCardService creditCardService;

    @GetMapping
    public ResponseEntity<?> getAllCreditCards() {

        try {
            List<CreditCard> cards =
                    creditCardService.getAllCreditCards();

            return ResponseEntity.ok(cards);

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCreditCardById(
            @PathVariable Long id) {

        try {
            CreditCard card =
                    creditCardService.getCreditCardById(id);

            if (card == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(card);

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @PostMapping
    public ResponseEntity<?> createCreditCard(
            @RequestBody CreditCard creditCard) {

        try {
            if (isInvalid(creditCard)) {
                return ResponseEntity.badRequest().build();
            }

            CreditCard saved =
                    creditCardService.createCreditCard(creditCard);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(saved);

        } catch (DataAccessException e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @PutMapping("/{id}")
public ResponseEntity<?> updateCreditCard(
        @PathVariable Long id,
        @RequestBody CreditCard creditCard) {

    try {
        CreditCard existing =
                creditCardService.getCreditCardById(id);

        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        creditCard.setId(id);

        creditCardService.updateCreditCard(creditCard);

        return ResponseEntity.ok().build();

    } catch (Exception e) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .build();
    }
}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCreditCard(
            @PathVariable Long id) {

        try {
            CreditCard existing =
                    creditCardService.getCreditCardById(id);

            if (existing == null) {
                return ResponseEntity.notFound().build();
            }

            creditCardService.deleteCreditCard(id);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    private boolean isInvalid(CreditCard creditCard) {

        return creditCard == null
                || creditCard.getCardNumber() == null
                || creditCard.getCardNumber().trim().isEmpty()
                || creditCard.getCardHolderName() == null
                || creditCard.getCardHolderName().trim().isEmpty();
    }
}