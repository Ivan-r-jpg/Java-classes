package org.example;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StoreExceptionTests {

    @Test
    public void shouldThrowObjectNotFoundExceptionWhenDeletingFromEmptyStore() {
        Store store = new Store();
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");

        ObjectNotFoundException ex = assertThrows(ObjectNotFoundException.class, () -> {
            store.delete(pants);
        });
        assertEquals("Такого одягу знайти не вдалося!", ex.getMessage());
    }

    @Test
    public void shouldThrowObjectNotFoundExceptionWhenDeletingNonExistingObject() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Clothes shirt = new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false);
        store.addNewClothes(pants, pants.getQuantity());

        assertThrows(ObjectNotFoundException.class, () -> {
            store.delete(shirt);
        });
    }

    @Test
    public void shouldThrowObjectNotFoundExceptionWhenUpdatingNonExistingObject() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Clothes shirt = new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false);
        Clothes updatedShirt = shirt.copy();
        updatedShirt.setPrice(90.0);
        store.addNewClothes(pants, 5);

        assertThrows(ObjectNotFoundException.class, () -> {
            store.update(shirt, updatedShirt);
        });
    }

    @Test
    public void shouldThrowObjectNotFoundExceptionWhenUpdatingInEmptyStore() {
        Store store = new Store();
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Clothes updatedPants = pants.copy();
        updatedPants.setPrice(120.0);

        assertThrows(ObjectNotFoundException.class, () -> {
            store.update(pants, updatedPants);
        });
    }

    @Test
    public void shouldThrowInvalidFieldValueExceptionForInvalidClothesFields() {
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");

        assertThrows(InvalidFieldValueException.class, () -> {
            pants.setPrice(-50.0);
        });
        assertThrows(InvalidFieldValueException.class, () -> {
            pants.setBrand("   ");
        });
        assertThrows(InvalidFieldValueException.class, () -> {
            new Jacket("Adidas", "Нейлон", Size.L, 150.0, -1, "Пуховик", true);
        });
    }

    @Test
    public void shouldThrowInvalidFieldValueExceptionForInvalidStoreOperations() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");

        assertThrows(InvalidFieldValueException.class, () -> {
            store.setStoreName("");
        });
        assertThrows(InvalidFieldValueException.class, () -> {
            store.addNewClothes(null, 5);
        });
        assertThrows(InvalidFieldValueException.class, () -> {
            store.addNewClothes(pants, 0);
        });
    }

    @Test
    public void shouldThrowNotJSONObjectExceptionWhenElementIsNotJsonObject() {
        JsonElement primitiveElement = JsonParser.parseString("\"просто рядок\"");
        JsonElement arrayElement = JsonParser.parseString("[1, 2, 3]");

        assertThrows(NotJSONObjectException.class, () -> {
            FileManager.parseElement(primitiveElement);
        });
        assertThrows(NotJSONObjectException.class, () -> {
            FileManager.parseElement(arrayElement);
        });
    }

    @Test
    public void shouldThrowInvalidFieldValueExceptionWhenJsonTypeIsMissingOrUnknown() {
        JsonElement noType = JsonParser.parseString("{\"brand\": \"Nike\", \"price\": 100}");
        JsonElement unknownType = JsonParser.parseString("{\"type\": \"Shoes\", \"brand\": \"Nike\"}");

        assertThrows(InvalidFieldValueException.class, () -> {
            FileManager.parseElement(noType);
        });
        assertThrows(InvalidFieldValueException.class, () -> {
            FileManager.parseElement(unknownType);
        });
    }
}