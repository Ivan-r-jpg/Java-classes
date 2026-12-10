package org.example;

import java.util.Objects;

public class Brand {
    private String name;
    private String country;

    public Brand(){}

    public Brand(String name, String country) {
        setName(name);
        setCountry(country);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Поле name класу Brand має бути заповненим!");
        }
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        if(country == null || country.trim().isEmpty()){
            throw new IllegalArgumentException("Поле country класу Brand має бути заповненим!");
        }
        this.country = country;
    }

    @Override
    public String toString(){
        return "\nНазва бренду одягу: " + this.name + "\nКраїна-виробник: " + this.country;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Brand brand = (Brand) o;
        return Objects.equals(name, brand.name) && Objects.equals(country, brand.country);
    }
}
