package org.example;

import java.util.*;

/**
 * Головний клас програми.
 * Містить метод main().
 */
public class Main {
    /**
     * Метод main() виконує функцію консольного меню програми.
     *
     * @param args
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean status = false;
        boolean isProgramRunning = true;
        final String FILE_NAME = "input.json";
        Store store = new Store("Galileo", "Україна, Сумська область, м. Охтирка, вул. Незалежності 2");
        List<Clothes> clothesArr = FileManager.loadFromJson(FILE_NAME);
        for(Clothes item : clothesArr) {
            store.addNewClothes(item, item.getQuantity());
        }
        while (isProgramRunning) {
            System.out.println("\nЛаскаво просимо у меню програми (Оберіть одну з наступних дій):" +
                    "\n1 - Пошук об’єкта;" +
                    "\n2 - Створити новий об'єкт;" +
                    "\n3 - Вивести інформацію про всі об'єкти;" +
                    "\n4 - Вивести відсортовану інформацію про всі товари;" +
                    "\n5 - Завершити роботу.\n");
            System.out.print("-> Введіть ваш вибір: ");
            String choice = sc.nextLine().trim();
            while (choice.trim().isEmpty()) {
                System.out.print("\n[ПОМИЛКА] - Вибір не може бути порожнім!\n\nВведіть ваш вибір: ");
                choice = sc.nextLine().trim();
            }
            switch (choice) {
                case "1":
                    printSubMenu(sc, store);
                    break;
                case "2":
                    boolean isSubMenuRunning = true;
                    while (isSubMenuRunning) {
                        System.out.println("\nПідменю програми (Оберіть одну з наступних дій):" +
                                "\n1 - Створити об'єкт класу Pants;" +
                                "\n2 - Створити об'єкт класу Shirts;" +
                                "\n3 - Створити об'єкт класу Dress;" +
                                "\n4 - Створити об'єкт класу Jacket;" +
                                "\n5 - Повернутися назад до головного меню програми.\n");
                        System.out.print("-> Введіть ваш вибір: ");
                        choice = sc.nextLine().trim();
                        while (choice.trim().isEmpty()) {
                            System.out.print("\n[ПОМИЛКА] - Вибір не може бути порожнім!\n\nВведіть ваш вибір: ");
                            choice = sc.nextLine().trim();
                        }
                        switch (choice) {
                            case "1":
                                System.out.println("\nОдяг під номером " + (store.getClothesList().size() + 1) + ":");
                                status = false; // Змінна-флаг для керування циклом while
                                while (!status) {
                                    try {
                                        Base base = readBaseClothes(sc);
                                        System.out.print("Введіть довжину штанів (см): ");
                                        double length = Double.parseDouble(sc.nextLine());
                                        System.out.print("Вкажіть крій штанів (наприклад, slim, regular, wide): ");
                                        String fit = sc.nextLine();

                                        store.addNewClothes(new Pants(base.brand, base.material, base.size, base.price, base.quantity,
                                                length, fit), base.quantity);
                                        System.out.println("\n[УВАГА] - Об'єкт класу Pants успішно створено!");
                                        status = true;
                                    } catch (NullPointerException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено значення null у поле об'єкта!");
                                    } catch (NumberFormatException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                                    } catch (IllegalArgumentException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                    }
                                }
                                break;
                            case "2":
                                System.out.println("\nОдяг під номером " + (store.getClothesList().size() + 1) + ":");
                                status = false; // Змінна-флаг для керування циклом while
                                while (!status) {
                                    try {
                                        Base base = readBaseClothes(sc);
                                        System.out.print("Вкажіть тип рукавів: ");
                                        String sleeveType = sc.nextLine();
                                        System.out.print("Чи є комір? (так / ні): ");
                                        boolean hasCollar = readYesNo(sc);

                                        store.addNewClothes(new Shirts(base.brand, base.material, base.size, base.price, base.quantity,
                                                sleeveType, hasCollar), base.quantity);
                                        System.out.println("\n[УВАГА] - Об'єкт класу Shirts успішно створено!");
                                        status = true;
                                    } catch (NullPointerException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено значення null у поле об'єкта!");
                                    } catch (NumberFormatException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                                    } catch (IllegalArgumentException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                    }
                                }
                                break;
                            case "3":
                                System.out.println("\nОдяг під номером " + (store.getClothesList().size() + 1) + ":");
                                status = false;
                                while (!status) {
                                    try {
                                        Base base = readBaseClothes(sc);

                                        System.out.print("Вкажіть обхват талії (см): ");
                                        double waistCircumference = Double.parseDouble(sc.nextLine());
                                        System.out.print("Вкажіть колір сукні: ");
                                        String dressColor = sc.nextLine();
                                        System.out.print("Вкажіть обхват стегон (см): ");
                                        double hipCircumference = Double.parseDouble(sc.nextLine());
                                        System.out.print("Вкажіть обхват грудей (см): ");
                                        double chestCircumference = Double.parseDouble(sc.nextLine());

                                        store.addNewClothes(new Dress(
                                                base.brand, base.material, base.size,
                                                base.price, base.quantity,
                                                waistCircumference, dressColor, hipCircumference, chestCircumference
                                        ), base.quantity);
                                        System.out.println("\n[УВАГА] - Об'єкт класу Dress успішно створено!");
                                        status = true;
                                    } catch (NullPointerException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено значення null у поле об'єкта!");
                                    } catch (NumberFormatException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                                    } catch (IllegalArgumentException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                    }
                                }
                                break;

                            case "4":
                                System.out.println("\nОдяг під номером " + (store.getClothesList().size() + 1) + ":");
                                status = false;
                                while (!status) {
                                    try {
                                        Base base = readBaseClothes(sc);

                                        System.out.print("Вкажіть тип куртки: ");
                                        String jacketType = sc.nextLine();
                                        System.out.print("Чи є манжет? (так / ні): ");
                                        boolean hasCuff = readYesNo(sc);

                                        store.addNewClothes(new Jacket(
                                                base.brand, base.material, base.size,
                                                base.price, base.quantity,
                                                jacketType, hasCuff
                                        ), base.quantity);
                                        System.out.println("\n[УВАГА] - Об'єкт класу Jacket успішно створено!");
                                        status = true;
                                    } catch (NullPointerException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено значення null у поле об'єкта!");
                                    } catch (NumberFormatException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                                    } catch (IllegalArgumentException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                    }
                                }
                                break;
                            case "5":
                                System.out.println("\n[ПОВІДОМЛЕННЯ] - Вихід у головне меню...");
                                isSubMenuRunning = false;
                                break;
                            default:
                                System.out.println("\n[УВАГА] - Оберіть один із варіантів виконання програми!");
                                break;
                        }
                    }
                    break;
                case "3":
                    System.out.println(store);
                    break;
                case "4":
                    List<Clothes> clothesList = store.getClothesList();
                    if(clothesList.isEmpty()) {
                        System.out.println("\n[УВАГА] - Список товарів зараз порожній, нічого поки сортувати!");
                        break;
                    }
                    printSortSubMenu(sc, store);
                    System.out.println("\nРЕЗУЛЬТАТИ СОРТУВАННЯ:");
                    printSorted(clothesList);
                        break;
                case "5":
                    FileManager.saveToJson(store.getClothesList(), FILE_NAME);
                    System.out.println("\n[УВАГА] - Завершення роботи програми...");
                    isProgramRunning = false;
                    break;
                default:
                    System.out.println("\n[УВАГА] - Оберіть один із варіантів виконання програми! (1 або 2 або 3 або 4 або 5)");
                    break;
            }
        }
        sc.close();
    }

    private static class Base {
        private final double price;
        private final String brand;
        private final String material;
        private final Size size;
        private final int quantity;

        public Base(String brand, String material, Size size, double price, int quantity) {
            this.brand = brand;
            this.material = material;
            this.size = size;
            this.price = price;
            this.quantity = quantity;
        }

    }
    private static Base readBaseClothes(Scanner sc) {
        System.out.print("\nНазвіть бренд одягу: ");
        String brand = sc.nextLine();
        System.out.print("Оберіть розмір одягу (" + Arrays.toString(Size.values()) + "): ");
        Size size = Size.valueOf(sc.nextLine().trim().toUpperCase());
        System.out.print("Вкажіть матеріал з чого вироблений одяг: ");
        String material = sc.nextLine();
        System.out.print("Назвіть ціну даного одягу ($): ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Введіть кількість даного одягу на складі: ");
        int quantity = Integer.parseInt(sc.nextLine());

        return new Base(brand, material, size, price, quantity);
    }

    private static boolean readYesNo(Scanner sc) {
        String input = sc.nextLine().trim().toLowerCase();
        if (!input.equals("так") && !input.equals("ні")) {
            throw new IllegalArgumentException("Введіть 'так' або 'ні'!");
        }
        return input.equals("так");
    }

    private static void printSubMenu(Scanner sc, Store store) {
        boolean isSubMenuRunning = true;
        while (isSubMenuRunning) {
            System.out.println("\nПідменю програми (Оберіть одну з наступних дій):" +
                    "\n1 - Пошук за брендом;" +
                    "\n2 - Пошук за розміром;" +
                    "\n3 - Пошук за діапазоном цін;" +
                    "\n4 - Повернутися назад до головного меню програми.\n");
            System.out.print("-> Введіть ваш вибір: ");
            String choice = sc.nextLine().trim();
            while (choice.trim().isEmpty()) {
                System.out.print("\n[ПОМИЛКА] - Вибір не може бути порожнім!\n\nВведіть ваш вибір: ");
                choice = sc.nextLine().trim();
            }
            switch (choice) {
                case "1":
                System.out.print("\nВведіть назву бренду, за яким плануєте шукати речі: ");
                String brand = sc.nextLine().trim();
                while(brand.isEmpty()) {
                    System.out.print("\n[УВАГА] - Ви ввели порожній рядок!\n\nВведіть ще раз назву бренду, за яким плануєте шукати речі: ");
                    brand = sc.nextLine().trim();
                }
                printResult(store.searchByBrand(brand));
                break;
                case "2":
                    try {
                        System.out.print("\nВведіть розмір одягу (" + Arrays.toString(Size.values()) + "): ");
                        Size size = Size.valueOf(sc.nextLine().trim().toUpperCase());
                        printResult(store.searchBySize(size));
                    } catch (IllegalArgumentException e) {
                        System.out.println("\n[ПОМИЛКА] - Некоректний розмір! Оберіть значення зі списку.");
                    }
                    break;
                case "3":
                    try {
                        System.out.print("\nВведіть мінімальну ціну ($): ");
                        double minPrice = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Введіть максимальну ціну ($): ");
                        double maxPrice = Double.parseDouble(sc.nextLine().trim());
                        if (minPrice < 0 || maxPrice < 0 || minPrice > maxPrice) {
                            System.out.println("\n[ПОМИЛКА] - Некоректний діапазон цін!");
                        } else {
                            printResult(store.searchByPriceRange(minPrice, maxPrice));
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                    }
                    break;
                case "4":
                    System.out.println("\n[ПОВІДОМЛЕННЯ] - Вихід у головне меню...");
                    isSubMenuRunning = false;
                    break;
                default:
                    System.out.println("\n[УВАГА] - Оберіть один із варіантів виконання програми!");
                    break;
            }
        }
    }

    private static void printResult (List<Clothes> results) {
        if (results.isEmpty()) {
            System.out.println("\n[УВАГА] - Жоден об'єкт не відповідає заданим умовам пошуку!");
        } else {
            System.out.println("\n[УСПІХ] - Знайдено об'єктів: " + results.size());
            int iter = 1;
            for (Clothes item : results) {
                System.out.println("\nРезультат №" + iter + ":");
                System.out.println(item);
                iter++;
            }
        }
    }

    private static void printSorted(List<Clothes> sortedList) {
        int iter = 1;
        for (Clothes item : sortedList) {
            System.out.println("\nТовар №" + iter + ":");
            System.out.println(item);
            iter++;
        }
    }

    private static void printSortSubMenu(Scanner sc, Store store) {
        List<Clothes> clothesList = store.getClothesList();
        if (clothesList.isEmpty()) {
            System.out.println("\n[УВАГА] - Список товарів зараз порожній, нічого поки сортувати!");
            return;
        }

        boolean isSortMenuRunning = true;
        while (isSortMenuRunning) {
            System.out.println("\nОберіть критерій сортування:" +
                    "\n1 - Сортувати за брендом (А-Я);" +
                    "\n2 - Сортувати за ціною (від дешевших до дорожчих);" +
                    "\n3 - Сортувати за розміром (XS-XXL);" +
                    "\n0 - Повернутися в головне меню.\n");
            System.out.print("-> Введіть ваш вибір: ");
            String choice = sc.nextLine().trim();

            Comparator<Clothes> comparator = null;

            switch (choice) {
                case "1":
                    comparator = new Comparator<Clothes>() {
                        @Override
                        public int compare(Clothes o1, Clothes o2) {
                            return o1.getBrand().compareToIgnoreCase(o2.getBrand());
                        }
                    };
                    break;
                case "2":
                    comparator = new Comparator<Clothes>() {
                        @Override
                        public int compare(Clothes o1, Clothes o2) {
                            return Double.compare(o1.getPrice(), o2.getPrice());
                        }
                    };
                    break;
                case "3":
                    comparator = new Comparator<Clothes>() {
                        @Override
                        public int compare(Clothes o1, Clothes o2) {
                            return o1.getSize().compareTo(o2.getSize());
                        }
                    };
                    break;
                case "0":
                    System.out.println("\n[ПОВІДОМЛЕННЯ] - Вихід у головне меню...");
                    isSortMenuRunning = false;
                    break;
                default:
                    System.out.println("\n[УВАГА] - Оберіть один із варіантів (0, 1, 2 або 3)!");
                    break;
            }

            if (comparator != null) {
                List<Clothes> sortedList = store.getClothesList();
                Collections.sort(sortedList, comparator);
                System.out.println("\nРЕЗУЛЬТАТИ СОРТУВАННЯ:");
                printSorted(sortedList);
            }
        }
    }
}
