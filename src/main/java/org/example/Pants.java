package org.example;

import java.util.Objects;

public class Pants extends Clothes {
    private double length;
    private String fit;


    public Pants(String brand, String material, Size size, double price, int quantity, double length, String fit) {
        super(brand, material, size, price, quantity);
        setLength(length);
        setFit(fit);
    }

    public Pants(){}

    public double getLength() {
        return length;
    }

    public Pants(Pants other){
        super(other);
        setLength(other.getLength());
        setFit(other.getFit());
    }

    public void setLength(double length) {
        if(length <= 0){
            throw new IllegalArgumentException("Довжина штанів не може дорівнювати або бути менше нуля!");
        }
        this.length = length;
    }

    public String getFit() {
        return fit;
    }

    public void setFit(String fit) {
        if(fit == null || fit.trim().isEmpty()){
            throw new IllegalArgumentException("Поле fit має бути заповненим!");
        }
        this.fit = fit;
    }

    @Override
    public String toString() {
        return super.toString() + "\nДовжина штанів: " + this.length + "\nКрій: " + this.fit;
    }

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
