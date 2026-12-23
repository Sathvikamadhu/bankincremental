package com.edutech.progressive.service;


import java.util.List;

import com.edutech.progressive.entity.CreditCard;
import com.edutech.progressive.repository.CreditCardRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CreditCardService {

    private final CreditCardRepository creditCardRepository;

    @Autowired
    public CreditCardService(
            CreditCardRepository creditCardRepository) {

        this.creditCardRepository = creditCardRepository;
    }

    public List<CreditCard> getAllCreditCards() {
        return creditCardRepository.findAll();
    }

    public CreditCard getCreditCardById(Long id) {
        return creditCardRepository.findById(id).orElse(null);
    }

    public CreditCard createCreditCard(CreditCard creditCard) {

        creditCard.setId(null);

        return creditCardRepository.save(creditCard);
    }

  public void updateCreditCard(CreditCard creditCard) {

    CreditCard existing = creditCardRepository
            .findById(creditCard.getId())
            .orElseThrow(() ->
                    new RuntimeException("Credit card not found"));

    if (creditCard.getCardNumber() != null) {
        existing.setCardNumber(creditCard.getCardNumber());
    }

    if (creditCard.getCardHolderName() != null) {
        existing.setCardHolderName(creditCard.getCardHolderName());
    }

    creditCardRepository.save(existing);
}
    public void deleteCreditCard(Long id) {

        CreditCard existing = creditCardRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Credit card not found"));

        creditCardRepository.delete(existing);
    }
}