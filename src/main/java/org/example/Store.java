package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Агрегатний клас Store.
 * Містить приватні поля: назву, адрес магазину, одяг, кількість кожного типу одягу на складі.
 * Містить сетери та гетери по всім полям.
 * Містить порожній, конструктор з параметрами.
 * Містить перевизначені методи: toString() та equals(Object o).
 */
public class Store {
    private String storeName;
    private String storeAddress;
    private ArrayList<Clothes> clothesArrayList;
    private ArrayList<Integer> quantities;

    /**
     * Порожній конструктор.
     */
    public Store() {
        this.clothesArrayList = new ArrayList<Clothes>();
        this.quantities = new ArrayList<Integer>();
    }

    /**
     * Конструктор з параметрами.
     * @param name назва магазину
     * @param address адрес магазину
     */
    public Store (String name, String address) {
        setStoreName(name);
        setStoreAddress(address);
        this.clothesArrayList = new ArrayList<Clothes>();
        this.quantities = new ArrayList<Integer>();
    }

    /**
     * Сетер для встановлення значення назви магазину.
     * @param name назва магазину
     * @throws InvalidFieldValueException Якщо передано null-значення або порожній рядок
     */
    public void setStoreName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidFieldValueException("Поле storeName об'єкту Store має бути заповненим!");
        }
        this.storeName = name;
    }

    /**
     * Гетер для отримання значення назви магазину.
     * @return this.storeName
     */
    public String getStoreName() {
        return storeName;
    }

    /**
     * Сетер для встановлення значення адреси магазину.
     * @param address адреса магазину
     * @throws InvalidFieldValueException Якщо передано null-значення або порожній рядок
     */
    public void setStoreAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new InvalidFieldValueException("Поле storeAddress об'єкту Store має бути заповненим!");
        }
        this.storeAddress = address;
    }

    /**
     * Гетер для отримання значення адреси магазину.
     * @return this.storeAddress
     */
    public String getStoreAddress() {
        return storeAddress;
    }

    /**
     * Гетер для отримання списку одягу.
     * @return копія списку одягу
     */
    public List<Clothes> getClothesList() {
        List<Clothes> copyList = new ArrayList<Clothes>();
        for(Clothes item : this.clothesArrayList) {
            copyList.add(item.copy());
        }
        return copyList;
    }

    /**
     * Гетер для отримання кількості кожного виду одягу на магазині.
     * @return копія списку кількостей одягу кожного типу на магазині
     */
    public List<Integer> getQuantities() {
        return new ArrayList<Integer>(this.quantities);
    }

    /**
     * Метод, що необхідний для додавання одягу до колекції.
     * @param cl об'єкт типу Clothes
     * @param quantity к-сть даного одягу на складі
     * @throws InvalidFieldValueException Якщо передано порожній об'єкт або quantity менше нуля
     */
    public void addNewClothes(Clothes cl, int quantity) {
        if (cl == null || quantity <= 0) {
            throw new InvalidFieldValueException("Неможливо додати дану позицію, тому що передано неправильні параметри!");
        }
        for (int i = 0; i < clothesArrayList.size(); i++) {
            if (clothesArrayList.get(i).equals(cl)) {
                int newQuantity = quantities.get(i) + quantity;
                quantities.set(i, newQuantity);
                clothesArrayList.get(i).setQuantity(newQuantity);
                return;
            }
        }
        cl.setQuantity(quantity);
        clothesArrayList.add(cl);
        quantities.add(quantity);
    }

    /**
     * Метод для пошуку необхідного товару по бренду.
     * @param brand бренд одягу
     * @return results - масив зі знайденими об'єктами
     */
    public List<Clothes> searchByBrand(String brand) {
        List<Clothes> results = new ArrayList<Clothes>();
        for (Clothes item : this.clothesArrayList) {
            if (item.getBrand().equalsIgnoreCase(brand)) {
                results.add(item.copy());
            }
        }
        return results;
    }

    /**
     * Метод для пошуку необхідного товару по розміру.
     * @param size розмір одягу
     * @return results - масив зі знайденими об'єктами
     */
    public List<Clothes> searchBySize(Size size) {
        List<Clothes> results = new ArrayList<Clothes>();
        for (Clothes item : this.clothesArrayList) {
            if (item.getSize() == size) {
                results.add(item.copy());
            }
        }
        return results;
    }

    /**
     * Метод для пошуку необхідного товару по ціновому діапазону.
     * @param minPrice найменша ціна для пошуку
     * @param maxPrice найбільша ціна для пошуку
     * @return results - масив зі знайденими об'єктами
     */
    public List<Clothes> searchByPriceRange(double minPrice, double maxPrice) {
        List<Clothes> results = new ArrayList<Clothes>();
        for (Clothes item : this.clothesArrayList) {
            if (item.getPrice() >= minPrice && item.getPrice() <= maxPrice) {
                results.add(item.copy());
            }
        }
        return results;
    }

    /**
     * Метод для пошуку необхідного товару за унікальним ідентифікатором.
     * @param uuid унікальний ідентифікатор одягу
     * @return список з одного (якщо знайдено) або нуль елементів (якщо не знайдено)
     */
    public List<Clothes> searchByUUID (UUID uuid) {
        List<Clothes> results = new ArrayList<Clothes>();
        if (uuid == null) {
            return results;
        }
        for(Clothes item : this.clothesArrayList) {
            if (item.getUuid().equals(uuid)) {
                results.add(item.copy());
                break;
            }
        }
        return results;
    }

    /**
     * Метод для оновлення атрибутів одягу.
     * @param oldObject старий об'єкт
     * @param newObject оновлений об'єкт
     * @return true або false в залежності, від того чи вдалося оновити об'єкт
     * @throws ObjectNotFoundException Якщо не вдалося знайти старий об'єкт
     */
    public boolean update(Clothes oldObject, Clothes newObject) {
        if (oldObject == null || newObject == null) {
            return false;
        }
        int index = clothesArrayList.indexOf(oldObject);
        if(index == -1) {
            throw new ObjectNotFoundException("Такого одягу знайти не вдалося!");
        }
        clothesArrayList.set(index, newObject);
        quantities.set(index, newObject.getQuantity());
        return true;
    }

    /**
     * Метод для видалення одягу.
     * @param object об'єкт для видалення
     * @return true або false в залежності, від того чи вдалося видалити об'єкт
     * @throws ObjectNotFoundException Якщо не вдалося знайти об'єкт
     */
    public boolean delete(Clothes object) {
        if (object == null) {
            return false;
        }
        int index = clothesArrayList.indexOf(object);
        if (index == -1) {
            throw new ObjectNotFoundException("Такого одягу знайти не вдалося!");
        }
        clothesArrayList.remove(index);
        quantities.remove(index);
        return true;
    }

    /**
     * Перевизначений метод toString().
     * Повертає опис всіх товарів, що знаходяться на магазині.
     * @return String
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Магазин: ").append(storeName)
                .append("\nАдреса: ").append(storeAddress)
                .append("\nКількість позицій: ").append(clothesArrayList.size());

        if (clothesArrayList.isEmpty()) {
            sb.append("\n[УВАГА] - У магазині поки що немає товарів.");
        } else {
            sb.append("\n\nСписок товарів у магазині:");
            for (int i = 0; i < clothesArrayList.size(); i++) {
                sb.append("\n\nТовар №").append(i + 1).append(":\n");
                sb.append(clothesArrayList.get(i));
                sb.append("\nКількість у магазині: ").append(quantities.get(i));
            }
        }
        return sb.toString();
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
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Store store = (Store) o;
        return Objects.equals(storeName, store.storeName)
                && Objects.equals(storeAddress, store.storeAddress)
                && Objects.equals(clothesArrayList, store.clothesArrayList)
                && Objects.equals(quantities, store.quantities);
    }

}
