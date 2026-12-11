package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Клас для збереження та завантаження колекції одягу у форматі JSON.
 */
public class FileManager {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Метод, що зберігає список об'єктів ієрархії Clothes у JSON-файл.
     * @param clothesList список об'єктів для збереження
     * @param fileName шлях до файлу
     */
    public static void saveToJson(List<Clothes> clothesList, String fileName) {
        JsonArray jsonArray = new JsonArray();

        for (Clothes item : clothesList) {
            JsonObject jsonObject = GSON.toJsonTree(item).getAsJsonObject();
            jsonObject.addProperty("type", item.getClass().getSimpleName());
            jsonArray.add(jsonObject);
        }

        try (Writer writer = new FileWriter(fileName, StandardCharsets.UTF_8)) {
            GSON.toJson(jsonArray, writer);
            System.out.println("\n[УВАГА] - Дані успішно збережено у файл " + fileName);
        } catch (IOException e) {
            System.out.println("\n[ПОМИЛКА] - Не вдалося записати дані у файл: " + e.getMessage());
        }
    }

    /**
     * Метод, що завантажує список об'єктів ієрархії Clothes із JSON-файлу.
     * Помилкові або пошкоджені записи пропускаються з виведенням повідомлення.
     * @param fileName шлях до файлу
     * @return список завантажених об'єктів
     */
    public static List<Clothes> loadFromJson(String fileName) {
        List<Clothes> result = new ArrayList<Clothes>();
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("\n[УВАГА] - Файл " + fileName + " не знайдено. Починаємо з порожнього списку.");
            return result;
        }

        try (Reader reader = new FileReader(file, StandardCharsets.UTF_8)) {
            JsonElement rootElement = JsonParser.parseReader(reader);

            if (rootElement == null || rootElement.isJsonNull()) {
                return result;
            }
            if (!rootElement.isJsonArray()) {
                System.out.println("\n[ПОМИЛКА] - Некоректна структура JSON: очікувався масив об'єктів.");
                return result;
            }

            JsonArray jsonArray = rootElement.getAsJsonArray();

            for (int i = 0; i < jsonArray.size(); i++) {
                JsonElement element = jsonArray.get(i);
                try {
                    if (!element.isJsonObject()) {
                        throw new IllegalArgumentException("Елемент не є JSON-об'єктом.");
                    }

                    JsonObject obj = element.getAsJsonObject();
                    if (!obj.has("type") || obj.get("type").isJsonNull()) {
                        throw new IllegalArgumentException("Відсутнє обов'язкове поле 'type'.");
                    }

                    String type = obj.get("type").getAsString();
                    Clothes validatedItem = parseAndValidate(obj, type);
                    result.add(validatedItem);
                } catch (IllegalArgumentException | NullPointerException | JsonSyntaxException e) {
                    System.out.println("[ПОМИЛКА] - Пропущено некоректний запис №" + (i + 1) + ": " + e.getMessage());
                }
            }

            System.out.println("\n[УВАГА] - Завантажено об'єктів із файлу " + fileName + ": " + result.size());
        } catch (IOException e) {
            System.out.println("\n[ПОМИЛКА] - Помилка читання файлу: " + e.getMessage());
        } catch (JsonSyntaxException e) {
            System.out.println("\n[ПОМИЛКА] - Пошкоджений формат JSON у файлі " + fileName + ": " + e.getMessage());
        }

        return result;
    }

    /**
     * Метод, що десеріалізує об'єкт відповідно до поля type і перевіряє його поля через конструктор копіювання.
     */
    private static Clothes parseAndValidate(JsonObject obj, String type) {
        switch (type) {
            case "Clothes":
                return new Clothes(GSON.fromJson(obj, Clothes.class));
            case "Pants":
                return new Pants(GSON.fromJson(obj, Pants.class));
            case "Shirts":
                return new Shirts(GSON.fromJson(obj, Shirts.class));
            case "Dress":
                return new Dress(GSON.fromJson(obj, Dress.class));
            case "Jacket":
                return new Jacket(GSON.fromJson(obj, Jacket.class));
            default:
                throw new IllegalArgumentException("Невідомий тип об'єкта: " + type);
        }
    }
}
