package com.ecommerce.exception;

/** Exception checked : elle doit être déclarée avec throws ou capturée. */
public class StockInsuffisantException extends Exception {

    public StockInsuffisantException(String message) {
        super(message);
    }
}
