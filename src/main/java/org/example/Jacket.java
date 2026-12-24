package org.example;

import java.util.Objects;

/**
 * Клас Jacket є похідним від Clothes та описує конкретний одяг - куртку.
 * Містить додаткові приватні поля: тип куртки, чи має куртка манжет.
 * Містить сетери та гетери по всім полям.
 * Містить порожній, конструктор з параметрами та конструктор копіювання.
 * Містить перевизначені методи: toString() та equals(Object o).
 */
public class Jacket extends Clothes {
    private String jacketType;
    private boolean hasCuff;

    /**
     * Порожній конструктор.
     */
    public Jacket(){}

    /**
     * Конструктор з параметрами.
     * @param brand бренд одягу
     * @param material матеріал одягу
     * @param size розмір одягу
     * @param price ціна за одиницю
     * @param quantity к-сть на складі
     * @param jacketType тип куртки
     * @param hasCuff наявність манжети у куртці
     */
    public Jacket(String brand, String material, Size size, double price, int quantity, String jacketType, boolean hasCuff) {
        super(brand, material, size, price, quantity);
        setJacketType(jacketType);
        setHasCuff(hasCuff);
    }

    /**
     * Конструктор копіювання.
     * @param other інший об'єкт класу Jacket
     */
    public Jacket(Jacket other) {
        super(other);
        setJacketType(other.getJacketType());
        setHasCuff(other.isHasCuff());
    }

    /**
     * Перевизначений метод, що потрібен для створення копії об'єкта.
     * @return копія об'єкта типу Jacket
     */
    @Override
    public Clothes copy() {
        return new Jacket(this);
    }

    /**
     * Гетер для отримання значення параметра типу куртки.
     * @return this.jacketType
     */
    public String getJacketType() {
        return jacketType;
    }

    /**
     * Сетер для встановлення значення параметра типу куртки.
     * @param jacketType тип куртки
     * @throws InvalidFieldValueException Якщо передано null-значення або порожній рядок
     */
    public void setJacketType(String jacketType) {
        if(jacketType == null || jacketType.trim().isEmpty()) {
            throw new InvalidFieldValueException("Поле jacketType має бути заповненим!");
        }
        this.jacketType = jacketType;
    }

    /**
     * Гетер для отримання ознаки наявності манжета у куртці.
     * @return this.hasCuff
     */
    public boolean isHasCuff() {
        return hasCuff;
    }

    /**
     * Сетер для встановлення ознаки наявності манжета у куртці.
     * @param hasCuff наявність манжета у куртці
     */
    public void setHasCuff(boolean hasCuff) {
        this.hasCuff = hasCuff;
    }

    /**
     * Перевизначений метод toString().
     * Повертає опис об'єкта типу Jacket.
     * @return String
     */
    @Override
    public String toString() {
        return super.toString() + "\nТип куртки: " + this.jacketType + "\nНаявність манжети: " + ((this.hasCuff) ? "Так" : "Ні");
    }

    /**
     * Перевизначений метод equals(Object o).
     * Містить параметр - об'єкт, з яким порівнюється об'єкт класу.
     * Метод повертає true або false: true - якщо два об'єкти однакові, або false - якщо вони різні.
     * @param o   the reference object with which to compare.
     * @return true або false
     */
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        if(!super.equals(o)) return false;
        Jacket jacket = (Jacket) o;
        return Objects.equals(this.jacketType, jacket.jacketType) &&  this.hasCuff == jacket.hasCuff;
    }
}
