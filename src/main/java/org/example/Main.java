package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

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
        List<Clothes> clothesArr = FileManager.loadFromJson(FILE_NAME);
        while (isProgramRunning) {
            System.out.println("\nЛаскаво просимо у меню програми (Оберіть одну з наступних дій):" +
                    "\n1 - Пошук об’єкта;" +
                    "\n2 - Створити новий об'єкт;" +
                    "\n3 - Вивести інформацію про всі об'єкти;" +
                    "\n4 - Завершити роботу.\n");
            System.out.print("-> Введіть ваш вибір: ");
            String choice = sc.nextLine().trim();
            while (choice.trim().isEmpty()) {
                System.out.print("\n[ПОМИЛКА] - Вибір не може бути порожнім!\n\nВведіть ваш вибір: ");
                choice = sc.nextLine().trim();
            }
            switch (choice) {
                case "1":
                    printSubMenu(sc, clothesArr);
                    break;
                case "2":
                    boolean isSubMenuRunning = true;
                    while (isSubMenuRunning) {
                        System.out.println("\nПідменю програми (Оберіть одну з наступних дій):" +
                                "\n1 - Створити об'єкт класу Clothes;" +
                                "\n2 - Створити об'єкт класу Pants;" +
                                "\n3 - Створити об'єкт класу Shirts;" +
                                "\n4 - Створити об'єкт класу Dress;" +
                                "\n5 - Створити об'єкт класу Jacket;" +
                                "\n6 - Повернутися назад до головного меню програми.\n");
                        System.out.print("-> Введіть ваш вибір: ");
                        choice = sc.nextLine().trim();
                        while (choice.trim().isEmpty()) {
                            System.out.print("\n[ПОМИЛКА] - Вибір не може бути порожнім!\n\nВведіть ваш вибір: ");
                            choice = sc.nextLine().trim();
                        }
                        switch (choice) {
                            case "1":
                                System.out.println("\nОдяг під номером " + (clothesArr.size() + 1) + ":");
                                status = false; // Змінна-флаг для керування циклом while
                                while (!status) {
                                    try {
                                        Clothes base = readBaseClothes(sc);

                                        clothesArr.add(base);
                                        System.out.println("\n[УВАГА] - Об'єкт класу Clothes успішно створено!");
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
                                System.out.println("\nОдяг під номером " + (clothesArr.size() + 1) + ":");
                                status = false; // Змінна-флаг для керування циклом while
                                while (!status) {
                                    try {
                                        Clothes base = readBaseClothes(sc);
                                        System.out.print("Введіть довжину штанів (см): ");
                                        double length = Double.parseDouble(sc.nextLine());
                                        System.out.print("Вкажіть крій штанів (наприклад, slim, regular, wide): ");
                                        String fit = sc.nextLine();

                                        clothesArr.add(new Pants(base.getBrand(), base.getMaterial(), base.getSize(), base.getPrice(), base.getQuantity(),
                                                length, fit));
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
                            case "3":
                                System.out.println("\nОдяг під номером " + (clothesArr.size() + 1) + ":");
                                status = false; // Змінна-флаг для керування циклом while
                                while (!status) {
                                    try {
                                        Clothes base = readBaseClothes(sc);
                                        System.out.print("Вкажіть тип рукавів: ");
                                        String sleeveType = sc.nextLine();
                                        System.out.print("Чи є комір? (так / ні): ");
                                        boolean hasCollar = readYesNo(sc);

                                        clothesArr.add(new Shirts(base.getBrand(), base.getMaterial(), base.getSize(), base.getPrice(), base.getQuantity(),
                                                sleeveType, hasCollar));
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
                            case "4":
                                System.out.println("\nОдяг під номером " + (clothesArr.size() + 1) + ":");
                                status = false;
                                while (!status) {
                                    try {
                                        Clothes base = readBaseClothes(sc);

                                        System.out.print("Вкажіть обхват талії (см): ");
                                        double waistCircumference = Double.parseDouble(sc.nextLine());
                                        System.out.print("Вкажіть колір сукні: ");
                                        String dressColor = sc.nextLine();
                                        System.out.print("Вкажіть обхват стегон (см): ");
                                        double hipCircumference = Double.parseDouble(sc.nextLine());
                                        System.out.print("Вкажіть обхват грудей (см): ");
                                        double chestCircumference = Double.parseDouble(sc.nextLine());

                                        clothesArr.add(new Dress(
                                                base.getBrand(), base.getMaterial(), base.getSize(),
                                                base.getPrice(), base.getQuantity(),
                                                waistCircumference, dressColor, hipCircumference, chestCircumference
                                        ));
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
                            case "5":
                                System.out.println("\nОдяг під номером " + (clothesArr.size() + 1) + ":");
                                status = false;
                                while (!status) {
                                    try {
                                        Clothes base = readBaseClothes(sc);

                                        System.out.print("Вкажіть тип куртки: ");
                                        String jacketType = sc.nextLine();
                                        System.out.print("Чи є манжет? (так / ні): ");
                                        boolean hasCuff = readYesNo(sc);

                                        clothesArr.add(new Jacket(
                                                base.getBrand(), base.getMaterial(), base.getSize(),
                                                base.getPrice(), base.getQuantity(),
                                                jacketType, hasCuff
                                        ));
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
                            case "6":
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
                    if (clothesArr.isEmpty()) {
                        System.out.println("\n[ПОМИЛКА] - Не можна вивести всі об'єкти, адже ще не створено жодного!");
                    } else {
                        int iter = 1; // Змінна для підрахунку номера поточної ітерації виведення результатів
                        System.out.println("\nСписок створених об'єктів:");
                        for (Clothes cl : clothesArr) {
                            System.out.println("\nОдяг №" + iter + ":");
                            System.out.println(cl);
                            iter++;
                        }
                    }
                    break;
                case "4":
                    FileManager.saveToJson(clothesArr, FILE_NAME);
                    System.out.println("\n[УВАГА] - Завершення роботи програми...");
                    isProgramRunning = false;
                    break;
                default:
                    System.out.println("\n[УВАГА] - Оберіть один із варіантів виконання програми! (1 або 2 або 3 або 4)");
                    break;
            }
        }
        sc.close();
    }

    private static Clothes readBaseClothes(Scanner sc) {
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

        return new Clothes(brand, material, size, price, quantity);
    }

    private static boolean readYesNo(Scanner sc) {
        String input = sc.nextLine().trim().toLowerCase();
        if (!input.equals("так") && !input.equals("ні")) {
            throw new IllegalArgumentException("Введіть 'так' або 'ні'!");
        }
        return input.equals("так");
    }

    private static void printSubMenu(Scanner sc, List<Clothes> clothesArr) {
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
                printResult(searchByBrand (clothesArr, brand));
                break;
                case "2":
                    try {
                        System.out.print("\nВведіть розмір одягу (" + Arrays.toString(Size.values()) + "): ");
                        Size size = Size.valueOf(sc.nextLine().trim().toUpperCase());
                        printResult(searchBySize(clothesArr, size));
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
                            printResult(searchByPriceRange(clothesArr, minPrice, maxPrice));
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

    private static List<Clothes> searchByBrand(List<Clothes> list, String brand) {
        List<Clothes> results = new ArrayList<Clothes>();
        for (Clothes item : list) {
            if(item.getBrand().equalsIgnoreCase(brand)) {
                results.add(item);
            }
        }
        return results;
    }

    private static List<Clothes> searchBySize(List<Clothes> list, Size size) {
        List<Clothes> results = new ArrayList<Clothes>();
        for (Clothes item : list) {
            if (item.getSize() == size) {
                results.add(item);
            }
        }
        return results;
    }

    private static List<Clothes> searchByPriceRange(List<Clothes> list, double minPrice, double maxPrice) {
        List<Clothes> results = new ArrayList<Clothes>();
        for (Clothes item : list) {
            if (item.getPrice() >= minPrice && item.getPrice() <= maxPrice) {
                results.add(item);
            }
        }
        return results;
    }
}
