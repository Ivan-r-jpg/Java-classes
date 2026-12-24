package org.example;

import java.util.Objects;

/**
 * Клас Pants є похідним від Clothes та описує конкретний одяг - штани.
 * Містить додаткові приватні поля: довжина штанів та тип їх крою.
 * Містить сетери та гетери по всім полям.
 * Містить порожній, конструктор з параметрами та конструктор копіювання.
 * Містить перевизначені методи: toString() та equals(Object o).
 */
public class Pants extends Clothes {
    private double length;
    private String fit;

    /**
     * Конструктор з параметрами.
     * @param brand бренд
     * @param material матеріал одягу
     * @param size розмір одягу
     * @param price ціна за одиницю
     * @param quantity к-сть на складі
     * @param length довжина штанів
     * @param fit крій штанів
     */
    public Pants(String brand, String material, Size size, double price, int quantity, double length, String fit) {
        super(brand, material, size, price, quantity);
        setLength(length);
        setFit(fit);
    }

    /**
     * Порожній конструктор.
     */
    public Pants(){}

    /**
     * Гетер для отримання довжини штанів.
     * @return this.length
     */
    public double getLength() {
        return length;
    }

    /**
     * Конструктор копіювання.
     * @param other інший об'єкт класу Pants
     */
    public Pants(Pants other){
        super(other);
        setLength(other.getLength());
        setFit(other.getFit());
    }

    /**
     * Перевизначений метод, що потрібен для створення копії об'єкта.
     * @return копія об'єкта типу Pants
     */
    @Override
    public Clothes copy() {
        return new Pants(this);
    }

    /**
     * Сетер для встановлення довжини штанів.
     * @param length довжина штанів
     * @throws InvalidFieldValueException Якщо внесено значення довжини рівне або менше нуля
     */
    public void setLength(double length) {
        if(length <= 0){
            throw new InvalidFieldValueException("Довжина штанів не може дорівнювати або бути менше нуля!");
        }
        this.length = length;
    }

    /**
     * Гетер для отримання типу крою штанів
     * @return this.fit
     */
    public String getFit() {
        return fit;
    }

    /**
     * Сетер для встановлення типу крою штанів
     * @param fit крій штанів
     * @throws InvalidFieldValueException Якщо внесено null-значення або порожній рядок
     */
    public void setFit(String fit) {
        if(fit == null || fit.trim().isEmpty()){
            throw new InvalidFieldValueException("Поле fit має бути заповненим!");
        }
        this.fit = fit;
    }

    /**
     * Перевизначений метод toString().
     * Повертає опис об'єкта типу Pants.
     * @return String
     */
    @Override
    public String toString() {
        return super.toString() + "\nДовжина штанів: " + this.length + "\nКрій: " + this.fit;
    }

    /**
     * Перевизначений метод equals(Object o).
     * Містить параметр - об'єкт, з яким порівнюється об'єкт класу.
     * Метод повертає true або false: true - якщо два об'єкти однакові, або false - якщо вони різні.
     * @param o   the reference object with which to compare
     * @return true або false
     */
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Pants pants = (Pants) o;
        return (this.length == pants.length) &&
                Objects.equals(this.fit, pants.fit);
    }
}
