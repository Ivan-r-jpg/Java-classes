package org.example;

/**
 * Клас-виняток, що наслідує RuntimeException.
 * Використовується для оброблення неправильного переданого об'єкта з JSON-файлу.
 */
public class NotJSONObjectException extends RuntimeException {
    public NotJSONObjectException(String message) {
        super(message);
    }
}
