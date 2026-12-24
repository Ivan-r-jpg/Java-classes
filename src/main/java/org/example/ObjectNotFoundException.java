package org.example;

/**
 * Клас-виняток, що наслідує RuntimeException.
 * Використовується для оброблення події, коли об'єкт не знайдено при оновленні чи видаленні самого об'єкта.
 */
public class ObjectNotFoundException extends RuntimeException {
    public ObjectNotFoundException(String message) {
        super(message);
    }
}
