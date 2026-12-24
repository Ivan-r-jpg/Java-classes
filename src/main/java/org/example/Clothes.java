package org.example;

import java.util.Objects;
import java.util.UUID;

/**
 * Абстрактний клас Clothes описує загальні параметри одягу.
 * Містить приватні поля: унікальний ідентифікатор, ціна, бренд, матеріал, розмір, кількість на складі.
 * Містить сетери та гетери по всім полям.
 * Містить порожній, конструктор з параметрами та конструктор копіювання.
 * Містить перевизначені методи: toString() та equals(Object o).
 */
public abstract class Clothes implements Comparable<Clothes>, Identifiable {
    private UUID uuid;
    private double price;
    private String brand;
    private String material;
    private Size size;
    private int quantity;

    /**
     * Порожній конструктор.
     * Потрібний для того аби швидко створити порожній екземпляр класу.
     */
    public Clothes() {
        this.uuid = UUID.randomUUID();
    }

    /**
     * Конструктор з параметрами.
     * @param brand об'єкт класу Brand
     * @param material матеріал тканини
     * @param size розмір одягу
     * @param price ціна
     * @param quantity к-сть на складі
     */
    public Clothes(String brand, String material, Size size, double price, int quantity) {
        this.uuid = UUID.randomUUID();
        setBrand(brand);
        setMaterial(material);
        setSize(size);
        setPrice(price);
        setQuantity(quantity);
    }

    /**
     * Конструктор копіювання.
     * @param other (інший об'єкт класу Clothes)
     * @throws NullPointerException Якщо передано порожній об'єкт класу
     */
    public Clothes(Clothes other) {
        if (other == null) throw new NullPointerException();
        if (other.getUuid() == null) {
            this.uuid = UUID.randomUUID();
        }
        else {
            this.uuid = other.uuid;
        }
        setBrand(other.getBrand());
        setMaterial(other.getMaterial());
        setSize(other.getSize());
        setPrice(other.getPrice());
        setQuantity(other.getQuantity());
    }

    /**
     * Абстрактний метод для створення копій, що реалізовують всі нащадки.
     */
    public abstract Clothes copy();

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
     * @throws InvalidFieldValueException Якщо встановлена ціна менше нуля
     */
    public void setPrice(double price) {
        if (price < 0) {
            throw new InvalidFieldValueException("Ціна не може бути менше нуля!");
        }
        this.price = price;
    }

    /**
     * Гетер для повернення значення назви бренду об'єкта.
     * @return this.brand
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Сетер для встановлення значення назви бренду в об'єкт.
     * Всередині методу виконується перевірка на коректність внесеного значення.
     * @param brand назва бренду
     * @throws InvalidFieldValueException Якщо встановлений бренд має порожнє або null значення
     */
    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new InvalidFieldValueException("Поле brand має бути заповненим!");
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
     * @throws InvalidFieldValueException Якщо встановлений матеріал має порожнє або null значення
     */
    public void setMaterial(String material) {
        if (material == null || material.trim().isEmpty()) {
            throw new InvalidFieldValueException("Поле material має бути заповненим!");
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
     * @throws InvalidFieldValueException Якщо встановлений розмір має порожнє або null значення
     */
    public void setSize(Size size) {
        if (size == null) {
            throw new InvalidFieldValueException("Поле size має бути заповненим!");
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
     * @throws InvalidFieldValueException Якщо встановлене значення менше нуля
     */
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new InvalidFieldValueException("Кількість товару не може бути менше нуля!");
        }
        this.quantity = quantity;
    }

    /**
     * Перевизначений метод toString().
     * Повертає опис об'єкта типу Clothes.
     * @return String
     */
    @Override
    public String toString() {
        return "\nUUID: " + this.uuid + "\nЦіна одягу: " + this.price + "\nБренд: " + this.brand + "\nМатеріал: " + this.material
                + "\nРозмір: " + this.size
                + "\nКількість на складі: " + this.quantity;
    }

    /**
     * Метод для виводу короткої інформації про об'єкт
     * @return String
     */
    public String toShortString() {
        return this.getClass().getSimpleName() + ": " + this.brand + " | UUID: " + this.uuid;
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
                && (Objects.equals(this.size, clothes.size));
    }

    /**
     * Перевизначений метод compareTo(T other)
     * @param other the object to be compared.
     * @return int - якщо більше 0, то this переважає, якщо 0 - об'єкти рівні, якщо менше 0, то other переважає
     * @throws NullPointerException Якщо замість об'єкта Clothes передано null-значення
     */
    @Override
    public int compareTo(Clothes other) {
        if (other == null) {
            throw new NullPointerException("Неможливо порівняти з null!");
        }
        int result = this.brand.compareToIgnoreCase(other.brand);
        if(result != 0) {
            return result;
        }
        result = Double.compare(this.price, other.price);
        if(result != 0) {
            return result;
        }
        result = this.size.compareTo(other.size);
        if(result != 0) {
            return result;
        }
        return this.material.compareToIgnoreCase(other.material);
    }

    /**
     * Перевизначений метод інтерфейсу Identifiable.
     * @return унікальний ідентифікатор об'єкта
     */
    @Override
    public UUID getUuid() {
        return this.uuid;
    }
}
