package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProgramTests {

    @Test
    public void setterExceptionTest(){
        Clothes clothes = new Clothes();
        assertThrows(IllegalArgumentException.class, () -> {clothes.setBrand(null);});

        Brand brand = new Brand();
        assertThrows(IllegalArgumentException.class, () -> {brand.setName(null);});
    }

    @Test
    public void constructorExceptionTest() {
        IllegalArgumentException exMaterial = assertThrows(IllegalArgumentException.class, () -> {
            new Clothes(new Brand("Zoho", "Some country"), null, null, -2, -10);
        });
        assertEquals("Поле material має бути заповненим!", exMaterial.getMessage());

        IllegalArgumentException exSize = assertThrows(IllegalArgumentException.class, () -> {
            new Clothes(new Brand("Zoho", "Some country"), "Синтетика", null, -2, -10);
        });
        assertEquals("Поле size має бути заповненим!", exSize.getMessage());

        IllegalArgumentException exPrice = assertThrows(IllegalArgumentException.class, () -> {
            new Clothes(new Brand("Zoho", "Some country"), "Синтетика", Size.S, -2, -10);
        });
        assertEquals("Ціна не може бути менше нуля!", exPrice.getMessage());

        IllegalArgumentException exQuantity = assertThrows(IllegalArgumentException.class, () -> {
            new Clothes(new Brand("Zoho", "Some country"), "Синтетика", Size.S, 25, -10);
        });
        assertEquals("Кількість товару не може бути менше нуля!", exQuantity.getMessage());

        IllegalArgumentException exBrandName = assertThrows(IllegalArgumentException.class, () -> {
            new Brand(null, "Some country");
        });
        assertEquals("Поле name класу Brand має бути заповненим!", exBrandName.getMessage());

        IllegalArgumentException exBrandCountry = assertThrows(IllegalArgumentException.class, () -> {
            new Brand("Some name", null);
        });
        assertEquals("Поле country класу Brand має бути заповненим!", exBrandCountry.getMessage());
    }

    @Test
    public void constructorTest(){
        Clothes clothes = new Clothes(new Brand("Nike", "Some country"), "Шовк", Size.M, 100, 10);
        assertEquals(new Brand("Nike", "Some country"), clothes.getBrand());
        assertEquals("Шовк", clothes.getMaterial());
        assertEquals(Size.M, clothes.getSize());
        assertEquals(100, clothes.getPrice());
        assertEquals(10, clothes.getQuantity());
    }

    @Test
    public void objectsTest(){
        Clothes clothes1 = new Clothes(new Brand("Zara", "Some country"), "Конопля", Size.S, 95, 0);
        Clothes clothes2 = new Clothes(new Brand("Zara", "Some country"), "Конопля", Size.S, 95, 0);
        assertEquals(clothes1, clothes2);
        Clothes clothes3 = new Clothes(new Brand("Adidas", "Some country"), "Льон", Size.S, 95, 0);
        assertNotEquals(clothes3, clothes1);
    }

    @Test
    public void incrementTest(){
        int countBefore = Clothes.getObjectsCount();
        Clothes someClothes = new Clothes();
        assertEquals(countBefore+1, Clothes.getObjectsCount());
    }

    @Test
    public void copyTest(){
        Clothes someClothes = new Clothes(new Brand("Nike", "USA"), "Бавовна", Size.M, 100, 5);
        Clothes newClothes = new Clothes(someClothes);

        assertEquals(someClothes, newClothes);
        assertNotSame(someClothes, newClothes);
    }
}
