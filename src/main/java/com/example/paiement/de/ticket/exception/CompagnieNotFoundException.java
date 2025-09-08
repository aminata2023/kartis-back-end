package com.example.paiement.de.ticket.exception;

import jakarta.persistence.EntityNotFoundException;

public class CompagnieNotFoundException extends EntityNotFoundException {

    public CompagnieNotFoundException(String message) {
        super(message);
    }
}
