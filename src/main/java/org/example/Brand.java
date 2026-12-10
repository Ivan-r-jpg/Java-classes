package org.example;

import java.util.Objects;

/**
 * Агрегатний клас Brand, що є незалежним класом та може бути частиною класу Clothes.
 * Містить приватні поля: name, country.
 * Містить відповідно гетери та сетери.
 * Містить порожній та конструктор з параметрами.
 * Містить перевизначені методи: toString() та equals(Object o).
 */
public class Brand {
    private String name;
    private String country;

    /**
     * Порожній конструктор.
     * Потрібний для того аби швидко створити порожній екземпляр класу.
     */
    public Brand(){}

    /**
     * Конструктор з параметрами.
     * @param name назва бренду
     * @param country назва країни-виробника
     */
    public Brand(String name, String country) {
        setName(name);
        setCountry(country);
    }

    /**
     * Гетер для отримання назви бренду.
     * @return this.name
     */
    public String getName() {
        return name;
    }

    /**
     * Сетер для встановлення назви бренду.
     * @param name назва бренду
     * @throws IllegalArgumentException Якщо передано null-значення або порожній рядок
     */
    public void setName(String name) {
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Поле name класу Brand має бути заповненим!");
        }
        this.name = name;
    }

    /**
     * Гетер для отримання назви країни-виробника.
     * @return this.country
     */
    public String getCountry() {
        return country;
    }

    /**
     * Сетер для встановлення назви країни-виробника.
     * @param country назва країни-виробника
     * @throws IllegalArgumentException Якщо передано null-значення або порожній рядок
     */
    public void setCountry(String country) {
        if(country == null || country.trim().isEmpty()){
            throw new IllegalArgumentException("Поле country класу Brand має бути заповненим!");
        }
        this.country = country;
    }

    /**
     * Перевизначений метод toString().
     * Повертає опис об'єкта типу Brand.
     * @return String
     */
    @Override
    public String toString(){
        return "\nНазва бренду одягу: " + this.name + "\nКраїна-виробник: " + this.country;
    }

    /**
     * Перевизначений метод equals(Object o).
     * Містить параметр - об'єкт, з яким порівнюється об'єкт класу.
     * Метод повертає true або false: true - якщо два об'єкти однакові, або false - якщо вони різні.
     * @param o the reference object with which to compare
     * @return true або false
     */
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Brand brand = (Brand) o;
        return Objects.equals(name, brand.name) && Objects.equals(country, brand.country);
    }
}
