package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProgramTests {

    @Test
    public void setterExceptionTest(){
        Clothes clothes = new Clothes();
        assertThrows(IllegalArgumentException.class, () -> {clothes.setBrand(null);});
    }

    @Test
    public void constructorExceptionTest() {
        IllegalArgumentException exMaterial = assertThrows(IllegalArgumentException.class, () -> {
            new Clothes("Zoho", null, null, -2, -10);
        });
        assertEquals("Поле material має бути заповненим!", exMaterial.getMessage());

        IllegalArgumentException exSize = assertThrows(IllegalArgumentException.class, () -> {
            new Clothes("Zoho", "Синтетика", null, -2, -10);
        });
        assertEquals("Поле size має бути заповненим!", exSize.getMessage());

        IllegalArgumentException exPrice = assertThrows(IllegalArgumentException.class, () -> {
            new Clothes("Zoho", "Синтетика", Size.S, -2, -10);
        });
        assertEquals("Ціна не може бути менше нуля!", exPrice.getMessage());

        IllegalArgumentException exQuantity = assertThrows(IllegalArgumentException.class, () -> {
            new Clothes("Zoho", "Синтетика", Size.S, 25, -10);
        });
        assertEquals("Кількість товару не може бути менше нуля!", exQuantity.getMessage());
    }

    @Test
    public void constructorTest(){
        Clothes clothes = new Clothes("Nike", "Шовк", Size.M, 100, 10);
        assertEquals("Nike", clothes.getBrand());
        assertEquals("Шовк", clothes.getMaterial());
        assertEquals(Size.M, clothes.getSize());
        assertEquals(100, clothes.getPrice());
        assertEquals(10, clothes.getQuantity());
    }

    @Test
    public void objectsTest(){
        Clothes clothes1 = new Clothes("Zara", "Конопля", Size.S, 95, 0);
        Clothes clothes2 = new Clothes("Zara", "Конопля", Size.S, 95, 0);
        assertEquals(clothes1, clothes2);
        Clothes clothes3 = new Clothes("Adidas", "Льон", Size.S, 95, 0);
        assertNotEquals(clothes3, clothes1);
    }

    @Test
    public void copyTest(){
        Clothes someClothes = new Clothes("Nike", "Бавовна", Size.M, 100, 5);
        Clothes newClothes = new Clothes(someClothes);

        assertEquals(someClothes, newClothes);
        assertNotSame(someClothes, newClothes);
    }

    @Test
    public void derivedClassesConstructorTest() {
        Pants pants = new Pants("Levi's", "Джинс", Size.L, 120, 5, 105.5, "regular");
        assertEquals("Levi's", pants.getBrand());
        assertEquals(105.5, pants.getLength());
        assertEquals("regular", pants.getFit());

        Shirts shirt = new Shirts("Zara", "Бавовна", Size.M, 60, 8, "Довгий", true);
        assertEquals("Довгий", shirt.getSleeveType());
        assertTrue(shirt.isHasCollar());

        Dress dress = new Dress("Gucci", "Шовк", Size.S, 300, 2, 65.0,
                "Червоний", 92.0, 88.0);
        assertEquals("Gucci", dress.getBrand());
        assertEquals(65.0, dress.getWaistCircumference());
        assertEquals("Червоний", dress.getDressColor());
        assertEquals(92.0, dress.getHipCircumference());
        assertEquals(88.0, dress.getChestCircumference());

        Jacket jacket = new Jacket("The North Face", "Нейлон", Size.XL, 250, 4,
                "Пуховик", true);
        assertEquals("Пуховик", jacket.getJacketType());
        assertTrue(jacket.isHasCuff());
    }

    @Test
    public void derivedClassesExceptionTest() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pants("Levi's", "Джинс", Size.L, 120, 5, -10, "slim"));
        assertThrows(IllegalArgumentException.class, () ->
                new Pants("Levi's", "Джинс", Size.L, 120, 5, 100, "   "));

        assertThrows(IllegalArgumentException.class, () ->
                new Shirts("Zara", "Бавовна", Size.M, 60, 8, "", true));

        assertThrows(IllegalArgumentException.class, () ->
                new Dress("Gucci", "Шовк", Size.S, 300, 2, 0,
                        "Червоний", 92.0, 88.0));
        assertThrows(IllegalArgumentException.class, () ->
                new Dress("Gucci", "Шовк", Size.S, 300, 2, 65.0,
                        "   ", 92.0, 88.0));
        assertThrows(IllegalArgumentException.class, () ->
                new Dress("Gucci", "Шовк", Size.S, 300, 2, 65.0,
                        "Червоний", -5, 88.0));
        assertThrows(IllegalArgumentException.class, () ->
                new Dress("Gucci", "Шовк", Size.S, 300, 2, 65.0,
                        "Червоний", 92.0, 0));

        assertThrows(IllegalArgumentException.class, () ->
                new Jacket("The North Face", "Нейлон", Size.XL, 250, 4, "", true));
        assertThrows(IllegalArgumentException.class, () ->
                new Jacket("The North Face", "Нейлон", Size.XL, 250, 4, null, false));
    }

    @Test
    public void polymorphismTest() {
        List<Clothes> list = new ArrayList<>();
        list.add(new Clothes("Nike", "Бавовна", Size.M, 50, 10));
        list.add(new Pants("Levi's", "Джинс", Size.L, 120, 5, 105, "slim"));
        list.add(new Shirts("Zara", "Льон", Size.S, 70, 3, "Короткий", false));

        assertEquals(3, list.size());
        assertTrue(list.get(1).toString().contains("Довжина штанів: 105.0"));
        assertTrue(list.get(2).toString().contains("Тип рукава: Короткий"));

        list.add(new Dress("Gucci", "Шовк", Size.S, 300, 2, 65.0, "Червоний", 92.0, 88.0));
        list.add(new Jacket("The North Face", "Нейлон", Size.XL, 250, 4, "Пуховик", true));

        assertEquals(5, list.size());
        assertTrue(list.get(3).toString().contains("Колір сукні: Червоний"));
        assertTrue(list.get(4).toString().contains("Тип куртки: Пуховик"));
    }
}
