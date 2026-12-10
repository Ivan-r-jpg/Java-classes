package org.example;

import java.util.Objects;

/**
 * Клас Clothes описує одяг.
 * Містить приватні поля: ціна, бренд, матеріал, розмір, кількість на складі.
 * Містить статичне поле objectsCount та відповідний для отримання його значення метод getObjectsCount().
 * Містить сетери та гетери по всім полям.
 * Містить порожній, конструктор з параметрами та конструктор копіювання.
 * Містить перевизначені методи: toString() та equals(Object o).
 */
public class Clothes {
    private static int objectsCount = 0;
    private double price;
    private Brand brand;
    private String material;
    private Size size;
    private int quantity;

    /**
     * Порожній конструктор.
     * Потрібний для того аби швидко створити порожній екземпляр класу.
     */
    public Clothes(){
        objectsCount++;
    }

    /**
     * Конструктор з параметрами.
     * @param brand об'єкт класу Brand
     * @param material матеріал тканини
     * @param size розмір одягу
     * @param price ціна
     * @param quantity к-сть на складі
     */
    public Clothes(Brand brand, String material, Size size, double price, int quantity) {
        setBrand(brand);
        setMaterial(material);
        setSize(size);
        setPrice(price);
        setQuantity(quantity);
        objectsCount++;
    }

    /**
     * Конструктор копіювання.
     * @param other (інший об'єкт класу Clothes)
     * @throws NullPointerException Якщо передано порожній об'єкт класу
     */
    public Clothes(Clothes other) {
        if (other == null) throw new NullPointerException();

        setBrand(other.getBrand());
        setMaterial(other.getMaterial());
        setSize(other.getSize());
        setPrice(other.getPrice());
        setQuantity(other.getQuantity());
        objectsCount++;
    }

    /**
     * Гетер для повернення значення ціни об'єкта.
     * @return this.price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Сетер для встановлення значення ціни в об'єкт.
     * Всередині методу виконується перевірка на коректність внесеного значення.
     * @param price ціна
     * @throws IllegalArgumentException Якщо встановлена ціна менше нуля
     */
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Ціна не може бути менше нуля!");
        }
        this.price = price;
    }

    /**
     * Гетер для повернення значення назви бренду об'єкта.
     * @return this.brand
     */
    public Brand getBrand() {
        return brand;
    }

    /**
     * Сетер для встановлення значення назви бренду в об'єкт.
     * Всередині методу виконується перевірка на коректність внесеного значення.
     * @param brand об'єкт класу Brand
     * @throws IllegalArgumentException Якщо встановлений бренд має порожнє або null значення
     */
    public void setBrand(Brand brand) {
        if (brand == null) {
            throw new IllegalArgumentException("Поле brand має бути заповненим!");
        }
        this.brand = brand;
    }

    /**
     * Гетер для повернення значення назви матеріалу об'єкта.
     * @return this.material
     */
    public String getMaterial() {
        return material;
    }

    /**
     * Сетер для встановлення значення назви матеріалу в об'єкт.
     * Всередині методу виконується перевірка на коректність внесеного значення.
     * @param material матеріал тканини
     * @throws IllegalArgumentException Якщо встановлений матеріал має порожнє або null значення
     */
    public void setMaterial(String material) {
        if (material == null || material.trim().isEmpty()) {
            throw new IllegalArgumentException("Поле material має бути заповненим!");
        }
        this.material = material;
    }

    /**
     * Гетер для повернення значення розміру об'єкта.
     * @return this.size
     */
    public Size getSize() {
        return size;
    }

    /**
     * Сетер для встановлення значення розміру в об'єкт.
     * Всередині методу виконується перевірка на коректність внесеного значення.
     * @param size розмір одягу
     * @throws IllegalArgumentException Якщо встановлений розмір має порожнє або null значення
     */
    public void setSize(Size size) {
        if (size == null) {
            throw new IllegalArgumentException("Поле size має бути заповненим!");
        }
        this.size = size;
    }

    /**
     * Гетер для повернення значення кількості залишків об'єкта.
     * @return this.quantity
     */
    public int getQuantity() { return quantity; }

    /**
     * Сетер для встановлення значення кількості залишків в об'єкт.
     * Всередині методу виконується перевірка на коректність внесеного значення.
     * @param quantity к-сть на складі
     * @throws IllegalArgumentException Якщо встановлене значення менше нуля
     */
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Кількість товару не може бути менше нуля!");
        }
        this.quantity = quantity;
    }

    /**
     * Гетер, що повертає кількість об'єктів у класі.
     * @return objectsCount
     */
    public static int getObjectsCount() {
        return objectsCount;
    }

    /**
     * Перевизначений метод toString().
     * Повертає опис об'єкта типу Clothes.
     * @return String
     */
    @Override
    public String toString(){
        return "\nЦіна одягу: " + this.price + this.brand + "\nМатеріал: " + this.material
                + "\nРозмір: " + this.size
                + "\nКількість на складі: " + this.quantity;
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
        if (this == o) return true;
        if(o == null || this.getClass() != o.getClass()) return false;
        Clothes clothes = (Clothes) o;
        return (this.price == clothes.price) && (Objects.equals(this.brand, clothes.brand))
                && (Objects.equals(this.material, clothes.material))
                && (Objects.equals(this.size, clothes.size))
                && (this.quantity == clothes.quantity);
    }
}
