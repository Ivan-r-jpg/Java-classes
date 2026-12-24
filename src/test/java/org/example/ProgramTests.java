package org.example;

import org.junit.jupiter.api.Test;

import java.util.UUID;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProgramTests {

    @Test
    public void testClothesIsAbstract() {
        assertTrue(Modifier.isAbstract(Clothes.class.getModifiers()));
    }

    @Test
    public void setterExceptionTest() {
        Clothes clothes = new Pants("Nike", "Бавовна", Size.M, 100, 5, 100, "regular");
        assertThrows(InvalidFieldValueException.class, () -> clothes.setBrand(null));
    }

    @Test
    public void constructorExceptionTest() {
        InvalidFieldValueException exMaterial = assertThrows(InvalidFieldValueException.class, () ->
                new Pants("Zoho", null, null, -2, -10, 100, "regular"));
        assertEquals("Поле material має бути заповненим!", exMaterial.getMessage());

        InvalidFieldValueException exSize = assertThrows(InvalidFieldValueException.class, () ->
                new Pants("Zoho", "Синтетика", null, -2, -10, 100, "regular"));
        assertEquals("Поле size має бути заповненим!", exSize.getMessage());

        InvalidFieldValueException exPrice = assertThrows(InvalidFieldValueException.class, () ->
                new Pants("Zoho", "Синтетика", Size.S, -2, -10, 100, "regular"));
        assertEquals("Ціна не може бути менше нуля!", exPrice.getMessage());

        InvalidFieldValueException exQuantity = assertThrows(InvalidFieldValueException.class, () ->
                new Pants("Zoho", "Синтетика", Size.S, 25, -10, 100, "regular"));
        assertEquals("Кількість товару не може бути менше нуля!", exQuantity.getMessage());
    }

    @Test
    public void constructorTest() {
        Clothes clothes = new Pants("Nike", "Шовк", Size.M, 100, 10, 102, "regular");
        assertEquals("Nike", clothes.getBrand());
        assertEquals("Шовк", clothes.getMaterial());
        assertEquals(Size.M, clothes.getSize());
        assertEquals(100, clothes.getPrice());
        assertEquals(10, clothes.getQuantity());
    }

    @Test
    public void objectsTest() {
        Clothes clothes1 = new Shirts("Zara", "Конопля", Size.S, 95, 0, "Довгий", true);
        Clothes clothes2 = new Shirts("Zara", "Конопля", Size.S, 95, 0, "Довгий", true);
        assertEquals(clothes1, clothes2);
        Clothes clothes3 = new Shirts("Adidas", "Льон", Size.S, 95, 0, "Довгий", true);
        assertNotEquals(clothes3, clothes1);
    }

    @Test
    public void copyTest() {
        Pants someClothes = new Pants("Nike", "Бавовна", Size.M, 100, 5, 105, "slim");
        Pants newClothes = new Pants(someClothes);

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
        assertThrows(InvalidFieldValueException.class, () ->
                new Pants("Levi's", "Джинс", Size.L, 120, 5, -10, "slim"));
        assertThrows(InvalidFieldValueException.class, () ->
                new Pants("Levi's", "Джинс", Size.L, 120, 5, 100, "   "));

        assertThrows(InvalidFieldValueException.class, () ->
                new Shirts("Zara", "Бавовна", Size.M, 60, 8, "", true));

        assertThrows(InvalidFieldValueException.class, () ->
                new Dress("Gucci", "Шовк", Size.S, 300, 2, 0,
                        "Червоний", 92.0, 88.0));
        assertThrows(InvalidFieldValueException.class, () ->
                new Dress("Gucci", "Шовк", Size.S, 300, 2, 65.0,
                        "   ", 92.0, 88.0));
        assertThrows(InvalidFieldValueException.class, () ->
                new Dress("Gucci", "Шовк", Size.S, 300, 2, 65.0,
                        "Червоний", -5, 88.0));
        assertThrows(InvalidFieldValueException.class, () ->
                new Dress("Gucci", "Шовк", Size.S, 300, 2, 65.0,
                        "Червоний", 92.0, 0));
        assertThrows(InvalidFieldValueException.class, () ->
                new Jacket("The North Face", "Нейлон", Size.XL, 250, 4, "", true));
        assertThrows(InvalidFieldValueException.class, () ->
                new Jacket("The North Face", "Нейлон", Size.XL, 250, 4, null, false));
    }

    @Test
    public void polymorphismTest() {
        List<Clothes> list = new ArrayList<>();
        list.add(new Pants("Levi's", "Джинс", Size.L, 120, 5, 105, "slim"));
        list.add(new Shirts("Zara", "Льон", Size.S, 70, 3, "Короткий", false));

        assertEquals(2, list.size());
        assertTrue(list.get(0).toString().contains("Довжина штанів: 105.0"));
        assertTrue(list.get(1).toString().contains("Тип рукава: Короткий"));

        list.add(new Dress("Gucci", "Шовк", Size.S, 300, 2, 65.0, "Червоний", 92.0, 88.0));
        list.add(new Jacket("The North Face", "Нейлон", Size.XL, 250, 4, "Пуховик", true));

        assertEquals(4, list.size());
        assertTrue(list.get(2).toString().contains("Колір сукні: Червоний"));
        assertTrue(list.get(3).toString().contains("Тип куртки: Пуховик"));
    }

    @Test
    public void testStoreConstructorAndGetters() {
        Store store = new Store("Galileo", "вул. Незалежності 2");

        assertEquals("Galileo", store.getStoreName());
        assertEquals("вул. Незалежності 2", store.getStoreAddress());
        assertTrue(store.getClothesList().isEmpty());
        assertTrue(store.getQuantities().isEmpty());
    }

    @Test
    public void testStoreInvalidNameAndAddress() {
        assertThrows(InvalidFieldValueException.class, () -> new Store("", "Адреса"));
        assertThrows(InvalidFieldValueException.class, () -> new Store(null, "Адреса"));
        assertThrows(InvalidFieldValueException.class, () -> new Store("Galileo", "   "));
        assertThrows(InvalidFieldValueException.class, () -> new Store("Galileo", null));
    }

    @Test
    public void testAddNewClothesUniqueItems() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes item1 = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Clothes item2 = new Shirts("Adidas", "Поліестер", Size.L, 95.0, 3, "Короткий", false);

        store.addNewClothes(item1, 5);
        store.addNewClothes(item2, 3);

        assertEquals(2, store.getClothesList().size());
        assertEquals(2, store.getQuantities().size());
        assertEquals(5, store.getQuantities().get(0));
        assertEquals(3, store.getQuantities().get(1));
    }

    @Test
    public void testAddNewClothesDuplicateUpdatesQuantity() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes item1 = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Clothes duplicate = new Pants("Nike", "Бавовна", Size.M, 85.0, 4, 102, "slim");

        store.addNewClothes(item1, 5);
        store.addNewClothes(duplicate, 4);

        assertEquals(1, store.getClothesList().size());
        assertEquals(9, store.getQuantities().get(0));
        assertEquals(9, store.getClothesList().get(0).getQuantity());
    }

    @Test
    public void testAddNewClothesInvalidParams() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes item = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");

        assertThrows(InvalidFieldValueException.class, () -> store.addNewClothes(null, 5));
        assertThrows(InvalidFieldValueException.class, () -> store.addNewClothes(item, 0));
        assertThrows(InvalidFieldValueException.class, () -> store.addNewClothes(item, -3));
    }

    @Test
    public void testSearchByBrand() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        store.addNewClothes(new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim"), 5);
        store.addNewClothes(new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Довгий", true), 3);

        List<Clothes> found = store.searchByBrand("nike");
        assertEquals(1, found.size());
        assertEquals("Nike", found.get(0).getBrand());

        List<Clothes> notFound = store.searchByBrand("Puma");
        assertTrue(notFound.isEmpty());
    }

    @Test
    public void testSearchBySize() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        store.addNewClothes(new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim"), 5);
        store.addNewClothes(new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Довгий", true), 3);
        store.addNewClothes(new Dress("Mango", "Шовк", Size.S, 240.0, 2, 65, "Синій", 90, 86), 2);

        List<Clothes> foundS = store.searchBySize(Size.S);
        assertEquals(2, foundS.size());

        List<Clothes> foundXL = store.searchBySize(Size.XL);
        assertTrue(foundXL.isEmpty());
    }

    @Test
    public void testSearchByPriceRange() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        store.addNewClothes(new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Довгий", true), 3);
        store.addNewClothes(new Pants("Nike", "Бавовна", Size.M, 100.0, 5, 102, "slim"), 5);
        store.addNewClothes(new Dress("Mango", "Шовк", Size.S, 240.0, 2, 65, "Синій", 90, 86), 2);

        List<Clothes> found = store.searchByPriceRange(70.0, 100.0);
        assertEquals(2, found.size());

        List<Clothes> notFound = store.searchByPriceRange(300.0, 500.0);
        assertTrue(notFound.isEmpty());
    }

    @Test
    public void testGetClothesListReturnsDefensiveCopy() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        store.addNewClothes(new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim"), 5);

        List<Clothes> copy = store.getClothesList();
        copy.clear();

        assertEquals(1, store.getClothesList().size());
    }

    @Test
    public void testStoreEquals() {
        Store store1 = new Store("Galileo", "вул. Незалежності 2");
        Store store2 = new Store("Galileo", "вул. Незалежності 2");
        Clothes item1 = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Clothes item2 = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");

        store1.addNewClothes(item1, 5);
        store2.addNewClothes(item2, 5);

        assertEquals(store1, store2);
    }

    @Test
    public void testCompareToNullThrowsException() {
        Clothes item = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        assertThrows(NullPointerException.class, () -> item.compareTo(null));
    }

    @Test
    public void testCompareToAllCriteria() {
        Clothes adidas = new Pants("Adidas", "Бавовна", Size.M, 100.0, 3, 100, "regular");
        Clothes nikeCheap = new Shirts("nike", "Бавовна", Size.S, 80.0, 2, "Короткий", false);
        Clothes nikeExpensiveS = new Shirts("Nike", "Бавовна", Size.S, 120.0, 2, "Довгий", true);
        Clothes nikeExpensiveL = new Jacket("Nike", "Бавовна", Size.L, 120.0, 2, "Вітровка", true);
        Clothes nikeExpensiveLSilk = new Jacket("Nike", "Шовк", Size.L, 120.0, 2, "Вітровка", true);
        Clothes nikeSame = new Jacket("NIKE", "шовк", Size.L, 120.0, 1, "Парка", false);

        assertTrue(adidas.compareTo(nikeCheap) < 0);
        assertTrue(nikeCheap.compareTo(adidas) > 0);
        assertTrue(nikeCheap.compareTo(nikeExpensiveS) < 0);
        assertTrue(nikeExpensiveS.compareTo(nikeExpensiveL) < 0);
        assertTrue(nikeExpensiveL.compareTo(nikeExpensiveLSilk) < 0);
        assertEquals(0, nikeExpensiveLSilk.compareTo(nikeSame));
    }

    @Test
    public void testSortEmptyList() {
        List<Clothes> emptyList = new ArrayList<>();
        Collections.sort(emptyList);
        assertTrue(emptyList.isEmpty());
    }

    @Test
    public void testSortSingleElementList() {
        List<Clothes> singleList = new ArrayList<>();
        Clothes jacket = new Jacket("Zara", "Нейлон", Size.M, 150.0, 2, "Пуховик", true);
        singleList.add(jacket);

        Collections.sort(singleList);

        assertEquals(1, singleList.size());
        assertEquals(jacket, singleList.get(0));
    }

    @Test
    public void testSortMultipleElements() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes zara = new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false);
        Clothes nikeExpensive = new Pants("Nike", "Джинс", Size.L, 120.0, 4, 105, "regular");
        Clothes adidas = new Jacket("Adidas", "Нейлон", Size.XL, 200.0, 2, "Вітровка", true);
        Clothes nikeCheap = new Dress("Nike", "Шовк", Size.M, 90.0, 1, 65, "Чорний", 92, 88);

        store.addNewClothes(zara, 3);
        store.addNewClothes(nikeExpensive, 4);
        store.addNewClothes(adidas, 2);
        store.addNewClothes(nikeCheap, 1);

        List<Clothes> sorted = store.getClothesList();
        Collections.sort(sorted);

        assertEquals(4, sorted.size());
        assertEquals("Adidas", sorted.get(0).getBrand());
        assertEquals(nikeCheap, sorted.get(1));
        assertEquals(nikeExpensive, sorted.get(2));
        assertEquals("Zara", sorted.get(3).getBrand());

        assertEquals("Zara", store.getClothesList().get(0).getBrand());
    }

    @Test
    public void testComparatorByBrand() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes zara = new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false);
        Clothes nike = new Pants("nike", "Джинс", Size.L, 120.0, 4, 105, "regular");
        Clothes adidas = new Jacket("Adidas", "Нейлон", Size.XL, 200.0, 2, "Вітровка", true);

        store.addNewClothes(zara, 3);
        store.addNewClothes(nike, 4);
        store.addNewClothes(adidas, 2);

        List<Clothes> sorted = store.getClothesList();
        Comparator<Clothes> byBrand = (o1, o2) -> o1.getBrand().compareToIgnoreCase(o2.getBrand());

        Collections.sort(sorted, byBrand);

        assertEquals("Adidas", sorted.get(0).getBrand());
        assertEquals("nike", sorted.get(1).getBrand());
        assertEquals("Zara", sorted.get(2).getBrand());
        assertEquals("Zara", store.getClothesList().get(0).getBrand());
    }

    @Test
    public void testComparatorByPrice() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes expensive = new Jacket("Adidas", "Нейлон", Size.XL, 200.0, 2, "Вітровка", true);
        Clothes cheap = new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false);
        Clothes medium = new Pants("Nike", "Джинс", Size.L, 120.0, 4, 105, "regular");

        store.addNewClothes(expensive, 2);
        store.addNewClothes(cheap, 3);
        store.addNewClothes(medium, 4);

        List<Clothes> sorted = store.getClothesList();
        Comparator<Clothes> byPrice = (o1, o2) -> Double.compare(o1.getPrice(), o2.getPrice());

        Collections.sort(sorted, byPrice);

        assertEquals(70.0, sorted.get(0).getPrice());
        assertEquals(120.0, sorted.get(1).getPrice());
        assertEquals(200.0, sorted.get(2).getPrice());
        assertEquals(200.0, store.getClothesList().get(0).getPrice());
    }

    @Test
    public void testComparatorBySize() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes sizeXL = new Jacket("Adidas", "Нейлон", Size.XL, 200.0, 2, "Вітровка", true);
        Clothes sizeXS = new Dress("Mango", "Шовк", Size.XS, 150.0, 1, 62, "Синій", 88, 84);
        Clothes sizeM = new Pants("Nike", "Джинс", Size.M, 120.0, 4, 105, "regular");

        store.addNewClothes(sizeXL, 2);
        store.addNewClothes(sizeXS, 1);
        store.addNewClothes(sizeM, 4);

        List<Clothes> sorted = store.getClothesList();
        Comparator<Clothes> bySize = (o1, o2) -> o1.getSize().compareTo(o2.getSize());


        Collections.sort(sorted, bySize);

        assertEquals(Size.XS, sorted.get(0).getSize());
        assertEquals(Size.M, sorted.get(1).getSize());
        assertEquals(Size.XL, sorted.get(2).getSize());
        assertEquals(Size.XL, store.getClothesList().get(0).getSize());
    }

    @Test
    public void testUuidGenerationAndUniqueness() {
        Clothes item1 = new Pants("Nike", "Бавовна", Size.M, 100.0, 5, 102, "slim");
        Clothes item2 = new Pants("Nike", "Бавовна", Size.M, 100.0, 5, 102, "slim");
        Pants copy = new Pants((Pants) item1);

        assertTrue(item1 instanceof Identifiable);
        assertNotNull(item1.getUuid());
        assertNotNull(item2.getUuid());
        assertNotEquals(item1.getUuid(), item2.getUuid());
        assertEquals(item1.getUuid(), copy.getUuid());
    }

    @Test
    public void testToStringAndToShortStringContainUuid() {
        Clothes shirt = new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false);
        String uuidStr = shirt.getUuid().toString();

        assertTrue(shirt.toString().contains("UUID: " + uuidStr));
        assertEquals("Shirts: Zara | UUID: " + uuidStr, shirt.toShortString());
    }

    @Test
    public void testSearchByUuidFound() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Clothes jacket = new Jacket("Adidas", "Нейлон", Size.XL, 200.0, 2, "Вітровка", true);

        store.addNewClothes(pants, 5);
        store.addNewClothes(jacket, 2);

        List<Clothes> found = store.searchByUUID(jacket.getUuid());

        assertEquals(1, found.size());
        assertEquals(jacket.getUuid(), found.get(0).getUuid());
        assertEquals("Adidas", found.get(0).getBrand());
    }

    @Test
    public void testSearchByUuidNotFoundAndNull() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        store.addNewClothes(new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim"), 5);

        List<Clothes> notFound = store.searchByUUID(UUID.randomUUID());
        assertTrue(notFound.isEmpty());

        List<Clothes> nullResult = store.searchByUUID(null);
        assertTrue(nullResult.isEmpty());
    }

    @Test
    public void testUpdateExistingObject() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Pants pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        store.addNewClothes(pants, 5);

        Pants updatedPants = (Pants) pants.copy();
        updatedPants.setBrand("Adidas");
        updatedPants.setPrice(110.0);
        updatedPants.setQuantity(12);
        updatedPants.setFit("regular");

        boolean result = store.update(pants, updatedPants);

        assertTrue(result);
        assertEquals(1, store.getClothesList().size());
        assertEquals(1, store.getQuantities().size());
        assertEquals(updatedPants, store.getClothesList().get(0));
        assertNotEquals(pants, store.getClothesList().get(0));
        assertEquals(12, store.getQuantities().get(0));
        assertEquals(pants.getUuid(), store.getClothesList().get(0).getUuid());
    }

    @Test
    public void testUpdateNotFoundEmptyAndNull() {
        Store emptyStore = new Store("Galileo", "вул. Незалежності 2");
        Pants pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Shirts shirt = new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false);

        assertThrows(ObjectNotFoundException.class, () -> emptyStore.update(pants, shirt));

        Store store = new Store("Galileo", "вул. Незалежності 2");
        store.addNewClothes(pants, 5);

        assertThrows(ObjectNotFoundException.class, () -> store.update(shirt, pants));
        assertFalse(store.update(null, shirt));
        assertFalse(store.update(pants, null));
        assertFalse(store.update(null, null));
        assertEquals(1, store.getClothesList().size());
        assertEquals(pants, store.getClothesList().get(0));
    }

    @Test
    public void testDeleteExistingObject() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Clothes shirt = new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false);

        store.addNewClothes(pants, 5);
        store.addNewClothes(shirt, 3);

        boolean result = store.delete(pants);

        assertTrue(result);
        assertEquals(1, store.getClothesList().size());
        assertEquals(1, store.getQuantities().size());
        assertEquals(shirt, store.getClothesList().get(0));
        assertEquals(3, store.getQuantities().get(0));
        assertTrue(store.searchByUUID(pants.getUuid()).isEmpty());
    }

    @Test
    public void testDeleteNotFoundEmptyAndNull() {
        Store emptyStore = new Store("Galileo", "вул. Незалежності 2");
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        Clothes shirt = new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false);

        assertThrows(ObjectNotFoundException.class, () -> emptyStore.delete(pants));

        Store store = new Store("Galileo", "вул. Незалежності 2");
        store.addNewClothes(pants, 5);

        assertThrows(ObjectNotFoundException.class, () -> store.delete(shirt));
        assertFalse(store.delete(null));
        assertEquals(1, store.getClothesList().size());
        assertEquals(1, store.getQuantities().size());
    }

    @Test
    public void testCopyMethodAllSubclasses() {
        Clothes[] items = new Clothes[]{
                new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim"),
                new Shirts("Zara", "Льон", Size.S, 70.0, 3, "Короткий", false),
                new Dress("Mango", "Шовк", Size.S, 240.0, 2, 65, "Синій", 90, 86),
                new Jacket("Adidas", "Нейлон", Size.XL, 200.0, 2, "Вітровка", true)
        };

        for (Clothes original : items) {
            Clothes copied = original.copy();
            assertNotSame(original, copied);
            assertEquals(original, copied);
            assertEquals(original.getUuid(), copied.getUuid());

            copied.setPrice(999.0);
            assertNotEquals(original.getPrice(), copied.getPrice());
        }
    }

    @Test
    public void testStoreReturnsDeepCopies() {
        Store store = new Store("Galileo", "вул. Незалежності 2");
        Clothes pants = new Pants("Nike", "Бавовна", Size.M, 85.0, 5, 102, "slim");
        store.addNewClothes(pants, 5);

        Clothes fromList = store.getClothesList().get(0);
        fromList.setBrand("Changed");
        fromList.setPrice(1.0);

        Clothes fromSearch = store.searchByUUID(pants.getUuid()).get(0);
        fromSearch.setQuantity(999);

        Clothes stored = store.getClothesList().get(0);
        assertEquals("Nike", stored.getBrand());
        assertEquals(85.0, stored.getPrice());
        assertEquals(5, stored.getQuantity());
        assertEquals(5, store.getQuantities().get(0));
    }
}