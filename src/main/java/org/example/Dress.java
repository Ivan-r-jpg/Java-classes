package org.example;

import java.util.Objects;

/**
 * Клас Dress є похідним від Clothes та описує конкретний одяг - сукню.
 * Містить додаткові приватні поля: колір сукні, обхват талії, стегон та грудей.
 * Містить сетери та гетери по всім полям.
 * Містить порожній, конструктор з параметрами та конструктор копіювання.
 * Містить перевизначені методи: toString() та equals(Object o).
 */
public class Dress extends Clothes{
    private double waistCircumference;
    private String dressColor;
    private double hipCircumference;
    private double chestCircumference;

    /**
     * Порожній конструктор.
     */
    public Dress(){}

    /**
     * Конструктор з параметрами.
     * @param brand бренд одягу
     * @param material матеріал одягу
     * @param size розмір одягу
     * @param price ціна за одиницю
     * @param quantity к-сть на складі
     * @param waistCircumference обхват талії сукні
     * @param dressColor колір сукні
     * @param hipCircumference обхват стегон сукні
     * @param chestCircumference обхват грудей сукні
     */
    public Dress(String brand, String material, Size size, double price, int quantity,
                 double waistCircumference, String dressColor, double hipCircumference,  double chestCircumference){
        super(brand, material, size, price, quantity);
        setWaistCircumference(waistCircumference);
        setDressColor(dressColor);
        setHipCircumference(hipCircumference);
        setChestCircumference(chestCircumference);
    }

    /**
     * Конструктор копіювання.
     * @param other інший об'єкт класу Dress
     */
    public Dress(Dress other) {
        super(other);
        setWaistCircumference(other.getWaistCircumference());
        setDressColor(other.getDressColor());
        setHipCircumference(other.getHipCircumference());
        setChestCircumference(other.getChestCircumference());
    }

    /**
     * Перевизначений метод, що потрібен для створення копії об'єкта.
     * @return копія об'єкта типу Dress
     */
    @Override
    public Clothes copy() {
        return new Dress(this);
    }

    /**
     * Гетер для отримання значення параметра обхвату талії.
     * @return this.waistCircumference
     */
    public double getWaistCircumference() {
        return waistCircumference;
    }

    /**
     * Сетер для встановлення значення параметра обхвату талії.
     * @param waistCircumference обхват талії сукні
     * @throws InvalidFieldValueException Якщо передане значення дорівнює або менше нуля
     */
    public void setWaistCircumference(double waistCircumference) {
        if(waistCircumference <= 0) {
            throw new InvalidFieldValueException("Поле waistCircumference не може бути менше або дорівнювати нулю!");
        }
        this.waistCircumference = waistCircumference;
    }

    /**
     * Гетер для отримання значення кольору сукні.
     * @return this.dressColor
     */
    public String getDressColor() {
        return dressColor;
    }

    /**
     * Сетер для встановлення значення кольору сукні.
     * @param dressColor колір сукні
     * @throws InvalidFieldValueException Якщо передано null-значення або порожній рядок
     */
    public void setDressColor(String dressColor) {
        if(dressColor == null || dressColor.trim().isEmpty()) {
            throw new InvalidFieldValueException("Поле dressColor має бути заповненим!");
        }
        this.dressColor = dressColor;
    }

    /**
     * Гетер для отримання значення параметра обхвату стегон.
     * @return this.hipCircumference
     */
    public double getHipCircumference() {
        return hipCircumference;
    }

    /**
     * Сетер для встановлення значення параметра обхвату стегон.
     * @param hipCircumference обхват стегон сукні
     * @throws InvalidFieldValueException Якщо передане значення дорівнює або менше нуля
     */
    public void setHipCircumference(double hipCircumference) {
        if(hipCircumference <= 0) {
            throw new InvalidFieldValueException("Поле hipCircumference не може бути менше або дорівнювати нулю!");
        }
        this.hipCircumference = hipCircumference;
    }

    /**
     * Гетер для отримання значення параметра обхвату грудей.
     * @return this.chestCircumference
     */
    public double getChestCircumference() {
        return chestCircumference;
    }

    /**
     * Сетер для встановлення значення параметра обхвату грудей.
     * @param chestCircumference обхват грудей сукні
     * @throws InvalidFieldValueException Якщо передане значення дорівнює або менше нуля
     */
    public void setChestCircumference(double chestCircumference) {
        if(chestCircumference <= 0) {
            throw new InvalidFieldValueException("Поле chestCircumference не може бути менше або дорівнювати нулю!");
        }
        this.chestCircumference = chestCircumference;
    }

    /**
     * Перевизначений метод toString().
     * Повертає опис об'єкта типу Dress.
     * @return String
     */
    @Override
    public String toString() {
        return super.toString() + "\nКолір сукні: " + this.dressColor + "\nОбхват талії: " + this.waistCircumference +
                "\nОбхват стегон: " +  this.hipCircumference + "\nОбхват грудей: " + this.chestCircumference;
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
        Dress dress = (Dress) o;
        return (this.waistCircumference == dress.waistCircumference) && (Objects.equals(this.dressColor, dress.dressColor)) &&
                (this.hipCircumference == dress.hipCircumference) && (this.chestCircumference == dress.chestCircumference);
    }
}
