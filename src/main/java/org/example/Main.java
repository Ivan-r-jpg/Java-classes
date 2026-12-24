package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/**
 * Головний клас програми.
 * Містить метод main().
 */
public class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);
    /**
     * Метод main() виконує функцію консольного меню програми.
     *
     * @param args
     */
    public static void main(String[] args) {
        LOGGER.info("Початок роботи програми");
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
                    "\n3 - Модифікувати об'єкт;" +
                    "\n4 - Видалити об'єкт;" +
                    "\n5 - Вивести інформацію про всі об'єкти;" +
                    "\n6 - Вивести відсортовану інформацію про всі товари;" +
                    "\n7 - Завершити роботу.\n");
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

                                        Pants newPants = new Pants(base.brand, base.material, base.size, base.price, base.quantity,
                                                length, fit);

                                        store.addNewClothes(newPants, base.quantity);
                                        System.out.println("\n[УВАГА] - Об'єкт класу Pants успішно створено!");
                                        status = true;
                                        LOGGER.info("Об'єкт типу {} з UUID: {} - успішно створено", newPants.getClass().getSimpleName(), newPants.getUuid());
                                    } catch (NullPointerException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено значення null у поле об'єкта!");
                                        LOGGER.warn("Введено значення null у поле об'єкта");
                                    } catch (NumberFormatException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                                        LOGGER.warn("Введено нечислове значення");
                                    } catch (IllegalArgumentException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                        LOGGER.warn("{}", e.getMessage());
                                    } catch (InvalidFieldValueException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                        LOGGER.warn("{}", e.getMessage());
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

                                        Shirts newShirts = new Shirts(base.brand, base.material, base.size, base.price, base.quantity,
                                                sleeveType, hasCollar);

                                        store.addNewClothes(newShirts, base.quantity);
                                        System.out.println("\n[УВАГА] - Об'єкт класу Shirts успішно створено!");
                                        status = true;
                                        LOGGER.info("Об'єкт типу {} з UUID: {} - успішно створено", newShirts.getClass().getSimpleName(), newShirts.getUuid());
                                    } catch (NullPointerException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено значення null у поле об'єкта!");
                                        LOGGER.warn("Введено значення null у поле об'єкта");
                                    } catch (NumberFormatException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                                        LOGGER.warn("Введено нечислове значення");
                                    } catch (IllegalArgumentException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                        LOGGER.warn("{}", e.getMessage());
                                    } catch (InvalidFieldValueException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                        LOGGER.warn("{}", e.getMessage());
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

                                        Dress newDress = new Dress(
                                                base.brand, base.material, base.size,
                                                base.price, base.quantity,
                                                waistCircumference, dressColor, hipCircumference, chestCircumference
                                        );

                                        store.addNewClothes(newDress, base.quantity);
                                        System.out.println("\n[УВАГА] - Об'єкт класу Dress успішно створено!");
                                        status = true;
                                        LOGGER.info("Об'єкт типу {} з UUID: {} - успішно створено", newDress.getClass().getSimpleName(), newDress.getUuid());
                                    } catch (NullPointerException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено значення null у поле об'єкта!");
                                        LOGGER.warn("Введено значення null у поле об'єкта");
                                    } catch (NumberFormatException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                                        LOGGER.warn("Введено нечислове значення");
                                    } catch (IllegalArgumentException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                        LOGGER.warn("{}", e.getMessage());
                                    } catch (InvalidFieldValueException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                        LOGGER.warn("{}", e.getMessage());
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

                                        Jacket newJacket = new Jacket(
                                                base.brand, base.material, base.size,
                                                base.price, base.quantity,
                                                jacketType, hasCuff
                                        );
                                        store.addNewClothes(newJacket, base.quantity);
                                        System.out.println("\n[УВАГА] - Об'єкт класу Jacket успішно створено!");
                                        status = true;
                                        LOGGER.info("Об'єкт типу {} з UUID: {} - успішно створено", newJacket.getClass().getSimpleName(), newJacket.getUuid());
                                    } catch (NullPointerException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено значення null у поле об'єкта!");
                                        LOGGER.warn("Введено значення null у поле об'єкта");
                                    } catch (NumberFormatException e) {
                                        System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                                        LOGGER.warn("Введено нечислове значення");
                                    } catch (IllegalArgumentException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                        LOGGER.warn("{}", e.getMessage());
                                    } catch (InvalidFieldValueException e) {
                                        System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                                        LOGGER.warn("{}", e.getMessage());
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
                    printUpdateMenu(sc, store);
                    break;
                case "4":
                    printDelete(sc, store);
                    break;
                case "5":
                    System.out.println(store);
                    break;
                case "6":
                    printSortSubMenu(sc, store);
                    break;
                case "7":
                    FileManager.saveToJson(store.getClothesList(), FILE_NAME);
                    System.out.println("\n[УВАГА] - Завершення роботи програми...");
                    isProgramRunning = false;
                    LOGGER.info("Завершення роботи програми");
                    break;
                default:
                    System.out.println("\n[УВАГА] - Оберіть один із варіантів виконання програми!");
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
                    "\n1 - Пошук за UUID;" +
                    "\n2 - Пошук за брендом;" +
                    "\n3 - Пошук за розміром;" +
                    "\n4 - Пошук за діапазоном цін;" +
                    "\n5 - Повернутися назад до головного меню програми.\n");
            System.out.print("-> Введіть ваш вибір: ");
            String choice = sc.nextLine().trim();
            while (choice.trim().isEmpty()) {
                System.out.print("\n[ПОМИЛКА] - Вибір не може бути порожнім!\n\nВведіть ваш вибір: ");
                choice = sc.nextLine().trim();
            }
            switch (choice) {
                case "1":
                    System.out.print("\nВведіть ідентифікатор одягу, який бажаєте знайти: ");
                    String str = sc.nextLine().trim();
                    while(str.isEmpty()) {
                        System.out.print("\n[УВАГА] - Ви ввели порожній рядок!\n\nВведіть ще раз ідентифікатор одягу, який бажаєте знайти: ");
                        str = sc.nextLine().trim();
                    }
                    try {
                       UUID uuid = UUID.fromString(str);
                        printResult(store.searchByUUID(uuid));
                    }
                    catch(IllegalArgumentException e) {
                        System.out.println("\n[ПОМИЛКА] - Введено неправильний формат (Формат: xxxxxxxx-xxxx-Mxxx-Nxxx-xxxxxxxxxxxx)!");
                        LOGGER.warn("Введено неправильний формат (Формат: xxxxxxxx-xxxx-Mxxx-Nxxx-xxxxxxxxxxxx)");
                    }
                    break;
                case "2":
                System.out.print("\nВведіть назву бренду, за яким плануєте шукати речі: ");
                String brand = sc.nextLine().trim();
                while(brand.isEmpty()) {
                    System.out.print("\n[УВАГА] - Ви ввели порожній рядок!\n\nВведіть ще раз назву бренду, за яким плануєте шукати речі: ");
                    brand = sc.nextLine().trim();
                }
                printResult(store.searchByBrand(brand));
                break;
                case "3":
                    try {
                        System.out.print("\nВведіть розмір одягу (" + Arrays.toString(Size.values()) + "): ");
                        Size size = Size.valueOf(sc.nextLine().trim().toUpperCase());
                        printResult(store.searchBySize(size));
                    } catch (IllegalArgumentException e) {
                        System.out.println("\n[ПОМИЛКА] - Некоректний розмір! Оберіть значення зі списку!");
                        LOGGER.warn("Некоректний розмір! Оберіть значення зі списку");
                    }
                    break;
                case "4":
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
                        LOGGER.warn("Введено нечислове значення");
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
                    comparator = (o1, o2) ->  o1.getBrand().compareToIgnoreCase(o2.getBrand());
                    break;
                case "2":
                    comparator = (o1, o2) -> Double.compare(o1.getPrice(), o2.getPrice());
                    break;
                case "3":
                    comparator = (o1, o2) -> o1.getSize().compareTo(o2.getSize());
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

    private static void printUpdateMenu(Scanner sc, Store store) {
        if (store.getClothesList().isEmpty()) {
            System.out.println("\n[УВАГА] - Список товарів зараз порожній, нічого поки змінювати!");
            return;
        }

        System.out.print("\nВведіть ідентифікатор об'єкта (UUID), який ви бажаєте змінити: ");
        String str = sc.nextLine().trim();
        while (str.isEmpty()) {
            System.out.print("\n[УВАГА] - Ви ввели порожній рядок!\n\nВведіть ще раз UUID одягу: ");
            str = sc.nextLine().trim();
        }

        UUID uuid;
        try {
            uuid = UUID.fromString(str);
        } catch (IllegalArgumentException e) {
            System.out.println("\n[ПОМИЛКА] - Введено неправильний формат (Формат: xxxxxxxx-xxxx-Mxxx-Nxxx-xxxxxxxxxxxx)!");
            LOGGER.warn("Введено неправильний формат (Формат: xxxxxxxx-xxxx-Mxxx-Nxxx-xxxxxxxxxxxx)");
            return;
        }

        List<Clothes> foundList = store.searchByUUID(uuid);
        if (foundList.isEmpty()) {
            System.out.println("\n[УВАГА] - Об'єкт із таким UUID не знайдено!");
            return;
        }

        printResult(foundList);
        Clothes clothes = foundList.get(0);

        boolean isUpdateMenuRunning = true;
        while (isUpdateMenuRunning) {
            System.out.print("\nОберіть, що бажаєте змінити в одязі типу " + clothes.getClass().getSimpleName()
                    + " під брендом " + clothes.getBrand() + ":"
                    + "\n1 - Змінити бренд;"
                    + "\n2 - Змінити розмір;"
                    + "\n3 - Змінити ціну ($);"
                    + "\n4 - Змінити матеріал;"
                    + "\n5 - Змінити кількість на складі;");

            switch (clothes.getClass().getSimpleName()) {
                case "Pants":
                    System.out.print("\n6 - Змінити довжину штанів (см);"
                            + "\n7 - Змінити тип крою;");
                    break;
                case "Shirts":
                    System.out.print("\n6 - Змінити тип рукава;"
                            + "\n7 - Змінити наявність коміра;");
                    break;
                case "Dress":
                    System.out.print("\n6 - Змінити колір сукні;"
                            + "\n7 - Змінити обхват талії (см);"
                            + "\n8 - Змінити обхват стегон (см);"
                            + "\n9 - Змінити обхват грудей (см);");
                    break;
                case "Jacket":
                    System.out.print("\n6 - Змінити тип куртки;"
                            + "\n7 - Змінити наявність манжети;");
                    break;
            }
            System.out.println("\n0 - Вийти до головного меню.\n");
            System.out.print("-> Введіть ваш вибір: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("\n[ПОВІДОМЛЕННЯ] - Вихід у головне меню...");
                isUpdateMenuRunning = false;
                continue;
            }

            Clothes updatedClothes = clothes.copy();

            try {
                boolean isChanged = updateBase(choice, sc, updatedClothes)
                        || updateSpecific(choice, sc, updatedClothes);

                if (isChanged) {
                    if (store.update(clothes, updatedClothes)) {
                        clothes = updatedClothes;
                        System.out.println("\n[УСПІХ] - Об'єкт успішно оновлено!");
                        LOGGER.info("Об'єкт типу {} з UUID: {} - успішно оновлено", clothes.getClass().getSimpleName(), clothes.getUuid());
                    } else {
                        System.out.println("\n[ПОМИЛКА] - Не вдалося оновити об'єкт у магазині!");
                        LOGGER.warn("Об'єкт типу {} з UUID: {} - не вдалося оновити", clothes.getClass().getSimpleName(), clothes.getUuid());
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("\n[ПОМИЛКА] - Введено нечислове значення!");
                LOGGER.warn("Введено нечислове значення");
            } catch (ObjectNotFoundException e) {
                System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                LOGGER.warn("{}", e.getMessage());
            } catch(IllegalArgumentException e) {
                System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                LOGGER.warn("{}", e.getMessage());
            } catch (InvalidFieldValueException e) {
                System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                LOGGER.warn("{}", e.getMessage());
            }
        }
    }

    private static boolean updateBase(String choice, Scanner sc, Clothes clothes) {
        switch (choice) {
            case "1":
                System.out.print("\nВведіть нове значення для бренду: ");
                clothes.setBrand(sc.nextLine().trim());
                return true;
            case "2":
                System.out.print("\nВведіть нове значення для розміру (" + Arrays.toString(Size.values()) + "): ");
                clothes.setSize(Size.valueOf(sc.nextLine().trim().toUpperCase()));
                return true;
            case "3":
                System.out.print("\nВведіть нове значення для ціни ($): ");
                clothes.setPrice(Double.parseDouble(sc.nextLine().trim()));
                return true;
            case "4":
                System.out.print("\nВведіть нове значення для матеріалу: ");
                clothes.setMaterial(sc.nextLine().trim());
                return true;
            case "5":
                System.out.print("\nВведіть нове значення для кількості на складі: ");
                clothes.setQuantity(Integer.parseInt(sc.nextLine().trim()));
                return true;
            default:
                return false;
        }
    }

    private static boolean updateSpecific(String choice, Scanner sc, Clothes clothes) {
        switch (clothes.getClass().getSimpleName()) {
            case "Pants":
                switch (choice) {
                    case "6":
                        System.out.print("\nВведіть нову довжину штанів (см): ");
                        ((Pants) clothes).setLength(Double.parseDouble(sc.nextLine().trim()));
                        return true;
                    case "7":
                        System.out.print("\nВведіть новий тип крою: ");
                        ((Pants) clothes).setFit(sc.nextLine().trim());
                        return true;
                }
                break;
            case "Shirts":
                switch (choice) {
                    case "6":
                        System.out.print("\nВведіть новий тип рукава: ");
                        ((Shirts) clothes).setSleeveType(sc.nextLine().trim());
                        return true;
                    case "7":
                        System.out.print("\nЧи є комір? (так / ні): ");
                        ((Shirts) clothes).setHasCollar(readYesNo(sc));
                        return true;
                }
                break;
            case "Dress":
                switch (choice) {
                    case "6":
                        System.out.print("\nВведіть новий колір сукні: ");
                        ((Dress) clothes).setDressColor(sc.nextLine().trim());
                        return true;
                    case "7":
                        System.out.print("\nВведіть новий обхват талії (см): ");
                        ((Dress) clothes).setWaistCircumference(Double.parseDouble(sc.nextLine().trim()));
                        return true;
                    case "8":
                        System.out.print("\nВведіть новий обхват стегон (см): ");
                        ((Dress) clothes).setHipCircumference(Double.parseDouble(sc.nextLine().trim()));
                        return true;
                    case "9":
                        System.out.print("\nВведіть новий обхват грудей (см): ");
                        ((Dress) clothes).setChestCircumference(Double.parseDouble(sc.nextLine().trim()));
                        return true;
                }
                break;
            case "Jacket":
                switch (choice) {
                    case "6":
                        System.out.print("\nВведіть новий тип куртки: ");
                        ((Jacket) clothes).setJacketType(sc.nextLine().trim());
                        return true;
                    case "7":
                        System.out.print("\nЧи є манжет? (так / ні): ");
                        ((Jacket) clothes).setHasCuff(readYesNo(sc));
                        return true;
                }
                break;
        }
        System.out.println("\n[УВАГА] - Оберіть коректний пункт меню!");
        return false;
    }

    private static void printDelete(Scanner sc, Store store) {
        if (store.getClothesList().isEmpty()) {
            System.out.println("\n[УВАГА] - Список товарів зараз порожній, нічого видаляти!");
            return;
        }

        System.out.print("\nВведіть ідентифікатор об'єкта (UUID), який ви бажаєте видалити: ");
        String str = sc.nextLine().trim();
        while (str.isEmpty()) {
            System.out.print("\n[УВАГА] - Ви ввели порожній рядок!\n\nВведіть ще раз UUID одягу: ");
            str = sc.nextLine().trim();
        }

        UUID uuid;
        try {
            uuid = UUID.fromString(str);
        } catch (IllegalArgumentException e) {
            System.out.println("\n[ПОМИЛКА] - Введено неправильний формат (Формат: xxxxxxxx-xxxx-Mxxx-Nxxx-xxxxxxxxxxxx)!");
            LOGGER.warn("Введено неправильний формат (Формат: xxxxxxxx-xxxx-Mxxx-Nxxx-xxxxxxxxxxxx)");
            return;
        }

        List<Clothes> foundList = store.searchByUUID(uuid);
        if (foundList.isEmpty()) {
            System.out.println("\n[УВАГА] - Об'єкт із таким UUID не знайдено!");
            return;
        }

        printResult(foundList);
        Clothes target = foundList.get(0);

        boolean isConfirmed = false;
        boolean isValidAnswer = false;
        while (!isValidAnswer) {
            try {
                System.out.print("\nВи впевнені, що бажаєте видалити цей об'єкт? (так / ні): ");
                isConfirmed = readYesNo(sc);
                isValidAnswer = true;
            } catch (IllegalArgumentException e) {
                System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
                LOGGER.warn("{}", e.getMessage());
            }
        }

        try {
            if (isConfirmed) {
                if (store.delete(target)) {
                    System.out.println("\n[УСПІХ] - Об'єкт успішно видалено з магазину!");
                    LOGGER.info("Об'єкт типу {} з UUID: {} - успішно видалено", target.getClass().getSimpleName(), target.getUuid());
                } else {
                    System.out.println("\n[ПОМИЛКА] - Не вдалося видалити об'єкт!");
                    LOGGER.warn("Об'єкт типу {} з UUID: {} - не вдалося видалити", target.getClass().getSimpleName(), target.getUuid());
                }
            } else {
                System.out.println("\n[ПОВІДОМЛЕННЯ] - Видалення скасовано.");
            }
        } catch(ObjectNotFoundException e) {
            System.out.println("\n[ПОМИЛКА] - " + e.getMessage());
            LOGGER.warn("{}", e.getMessage());
        }
    }
}
