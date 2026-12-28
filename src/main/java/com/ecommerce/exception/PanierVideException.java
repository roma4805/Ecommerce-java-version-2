package com.ecommerce.exception;

/** Exception unchecked : elle peut être levée sans déclaration throws. */
public class PanierVideException extends RuntimeException {

    public PanierVideException(String message) {
        super(message);
    }
}
