package org.example;

import java.util.Objects;

public class Shirts extends Clothes{
    private String sleeveType;
    private boolean hasCollar;

    public Shirts(){}

    public Shirts(String brand, String material, Size size, double price, int quantity, String sleeveType, boolean hasCollar) {
        super(brand, material, size, price, quantity);
        setSleeveType(sleeveType);
        setHasCollar(hasCollar);
    }

    public Shirts(Shirts other){
        super(other);
        setSleeveType(other.getSleeveType());
        setHasCollar(other.isHasCollar());
    }

    public String getSleeveType() {
        return sleeveType;
    }

    public void setSleeveType(String sleeveType) {
        if(sleeveType == null || sleeveType.trim().isEmpty()){
            throw new IllegalArgumentException("Поле sleeveType має бути заповненим!");
        }
        this.sleeveType = sleeveType;
    }

    public boolean isHasCollar() {
        return hasCollar;
    }

    public void setHasCollar(boolean hasCollar) {
        this.hasCollar = hasCollar;
    }

    @Override
    public String toString() {
        return super.toString() + "\nТип рукава: " + this.sleeveType + "\nНаявність коміру: " + (this.hasCollar ? "Так" : "Ні");
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Shirts shirts = (Shirts) o;
        return Objects.equals(this.sleeveType, shirts.sleeveType) && this.hasCollar == shirts.hasCollar;
    }
}
