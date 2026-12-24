package org.example;

/**
 * Клас-виняток, що наслідує RuntimeException.
 * Використовується для оброблення неправильного введення значень.
 */
public class InvalidFieldValueException extends RuntimeException {
    public InvalidFieldValueException(String message) {
        super(message);
    }
}
