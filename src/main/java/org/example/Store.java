package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Store {
    private String storeName;
    private String storeAddress;
    private ArrayList<Clothes> clothesArrayList;
    private ArrayList<Integer> quantities;

    public Store() {
        this.clothesArrayList = new ArrayList<Clothes>();
        this.quantities = new ArrayList<Integer>();
    }

    public Store (String name, String address) {
        setStoreName(name);
        setStoreAddress(address);
        this.clothesArrayList = new ArrayList<Clothes>();
        this.quantities = new ArrayList<Integer>();
    }

    public void setStoreName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Поле storeName об'єкту Store має бути заповненим!");
        }
        this.storeName = name;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Поле storeAddress об'єкту Store має бути заповненим!");
        }
        this.storeAddress = address;
    }

    public String getStoreAddress() {
        return storeAddress;
    }

    public List<Clothes> getClothesList() {
        return new ArrayList<Clothes>(this.clothesArrayList);
    }

    public List<Integer> getQuantities() {
        return new ArrayList<Integer>(this.quantities);
    }

    public void addNewClothes(Clothes cl, int quantity) {
        if (cl == null || quantity <= 0) {
            throw new IllegalArgumentException("Неможливо додати дану позицію, тому що передано неправильні параметри!");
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

    public List<Clothes> searchByBrand(String brand) {
        List<Clothes> results = new ArrayList<Clothes>();
        for (Clothes item : this.clothesArrayList) {
            if (item.getBrand().equalsIgnoreCase(brand)) {
                results.add(item);
            }
        }
        return results;
    }

    public List<Clothes> searchBySize(Size size) {
        List<Clothes> results = new ArrayList<Clothes>();
        for (Clothes item : this.clothesArrayList) {
            if (item.getSize() == size) {
                results.add(item);
            }
        }
        return results;
    }

    public List<Clothes> searchByPriceRange(double minPrice, double maxPrice) {
        List<Clothes> results = new ArrayList<Clothes>();
        for (Clothes item : this.clothesArrayList) {
            if (item.getPrice() >= minPrice && item.getPrice() <= maxPrice) {
                results.add(item);
            }
        }
        return results;
    }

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
