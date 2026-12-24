package org.example;

import java.util.Objects;

/**
 * Клас Shirts є похідним від Clothes та описує конкретний одяг - сорочку.
 * Містить додаткові приватні поля: тип рукава та наявність коміра.
 * Містить сетери та гетери по всім полям.
 * Містить порожній, конструктор з параметрами та конструктор копіювання.
 * Містить перевизначені методи: toString() та equals(Object o).
 */
public class Shirts extends Clothes {

    private String sleeveType;
    private boolean hasCollar;

    /**
     * Порожній конструктор.
     */
    public Shirts(){}

    /**
     * Конструктор з параметрами.
     * @param brand бренд
     * @param material матеріал одягу
     * @param size розмір одягу
     * @param price ціна за одиницю
     * @param quantity к-сть на складі
     * @param sleeveType тип рукава
     * @param hasCollar наявність коміра
     */
    public Shirts(String brand, String material, Size size, double price, int quantity, String sleeveType, boolean hasCollar) {
        super(brand, material, size, price, quantity);
        setSleeveType(sleeveType);
        setHasCollar(hasCollar);
    }

    /**
     * Конструктор копіювання.
     * @param other інший об'єкт класу Shirts
     */
    public Shirts(Shirts other){
        super(other);
        setSleeveType(other.getSleeveType());
        setHasCollar(other.isHasCollar());
    }

    /**
     * Перевизначений метод, що потрібен для створення копії об'єкта.
     * @return копія об'єкта типу Clothes
     */
    @Override
    public Clothes copy() {
        return new Shirts(this);
    }
    /**
     * Гетер для отримання типу рукава.
     * @return this.sleeveType
     */
    public String getSleeveType() {
        return sleeveType;
    }

    /**
     * Сетер для встановлення типу рукава.
     * @param sleeveType тип рукава
     * @throws InvalidFieldValueException Якщо внесено null-значення або порожній рядок
     */
    public void setSleeveType(String sleeveType) {
        if(sleeveType == null || sleeveType.trim().isEmpty()){
            throw new InvalidFieldValueException("Поле sleeveType має бути заповненим!");
        }
        this.sleeveType = sleeveType;
    }

    /**
     * Гетер для отримання ознаки наявності чи відсутності коміра в сорочці.
     * @return this.hasCollar
     */
    public boolean isHasCollar() {
        return hasCollar;
    }

    /**
     * Сетер для встановлення ознаки наявності чи відсутності коміра в сорочці.
     * @param hasCollar чи має сорочка комір
     */
    public void setHasCollar(boolean hasCollar) {
        this.hasCollar = hasCollar;
    }

    /**
     * Перевизначений метод toString().
     * Повертає опис об'єкта типу Shirts.
     * @return String
     */
    @Override
    public String toString() {
        return super.toString() + "\nТип рукава: " + this.sleeveType + "\nНаявність коміра: " + (this.hasCollar ? "Так" : "Ні");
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
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Shirts shirts = (Shirts) o;
        return Objects.equals(this.sleeveType, shirts.sleeveType) && this.hasCollar == shirts.hasCollar;
    }
}
