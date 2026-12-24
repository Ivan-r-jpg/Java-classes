package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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

    private static final Logger LOGGER = LoggerFactory.getLogger(FileManager.class);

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
            LOGGER.info("Дані успішно збережено у файл {}", fileName);
        } catch (IOException e) {
            System.out.println("\n[ПОМИЛКА] - Не вдалося записати дані у файл: " + e.getMessage());
            LOGGER.error("Не вдалося записати дані у файл {}: {}", fileName, e.getMessage());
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
            LOGGER.warn("Файл {} не знайдено. Починаємо з порожнього списку", fileName);
            return result;
        }

        try (Reader reader = new FileReader(file, StandardCharsets.UTF_8)) {
            JsonElement rootElement = JsonParser.parseReader(reader);

            if (rootElement == null || rootElement.isJsonNull()) {
                return result;
            }
            if (!rootElement.isJsonArray()) {
                System.out.println("\n[ПОМИЛКА] - Некоректна структура JSON: очікувався масив об'єктів.");
                LOGGER.warn("Некоректна структура JSON: очікувався масив об'єктів");
                return result;
            }

            JsonArray jsonArray = rootElement.getAsJsonArray();

            for (int i = 0; i < jsonArray.size(); i++) {
                JsonElement element = jsonArray.get(i);
                try {
                    Clothes validatedItem = parseElement(element);
                    result.add(validatedItem);
                } catch (InvalidFieldValueException | NullPointerException | JsonSyntaxException | NotJSONObjectException e) {
                    System.out.println("[ПОМИЛКА] - Пропущено некоректний запис №" + (i + 1) + ": " + e.getMessage());
                    LOGGER.warn("Пропущено некоректний запис №{}: {}", i+1, e.getMessage());
                }
            }

            System.out.println("\n[УВАГА] - Завантажено об'єктів із файлу " + fileName + ": " + result.size());
            LOGGER.info("Завантажено об'єктів із файлу {}: {}", fileName, result.size());
        } catch (IOException e) {
            System.out.println("\n[ПОМИЛКА] - Помилка читання файлу: " + e.getMessage());
            LOGGER.error("Помилка читання файлу {}: {}", fileName, e.getMessage());
        } catch (JsonSyntaxException e) {
            System.out.println("\n[ПОМИЛКА] - Пошкоджений формат JSON у файлі " + fileName + ": " + e.getMessage());
            LOGGER.error("Пошкоджений формат JSON у файлі {}: {}", fileName, e.getMessage());
        }

        return result;
    }

    /**
     * Метод, що десеріалізує об'єкт відповідно до поля type і перевіряє його поля через конструктор копіювання.
     */
    private static Clothes parseAndValidate(JsonObject obj, String type) {
        switch (type) {
            case "Pants":
                return new Pants(GSON.fromJson(obj, Pants.class));
            case "Shirts":
                return new Shirts(GSON.fromJson(obj, Shirts.class));
            case "Dress":
                return new Dress(GSON.fromJson(obj, Dress.class));
            case "Jacket":
                return new Jacket(GSON.fromJson(obj, Jacket.class));
            default:
                throw new InvalidFieldValueException("Невідомий тип об'єкта: " + type);
        }
    }

    /**
     * Перевіряє JSON-елемент та перетворює його на валідний об'єкт ієрархії Clothes.
     *
     * @param element елемент JSON-масиву
     * @return валідний об'єкт Clothes
     * @throws NotJSONObjectException     якщо елемент не є JSON-об'єктом
     * @throws InvalidFieldValueException якщо відсутнє поле type, тип невідомий або поля некоректні
     */
    static Clothes parseElement(JsonElement element) {
        if (element == null || !element.isJsonObject()) {
            throw new NotJSONObjectException("Елемент не є JSON-об'єктом.");
        }

        JsonObject obj = element.getAsJsonObject();
        if (!obj.has("type") || obj.get("type").isJsonNull()) {
            throw new InvalidFieldValueException("Відсутнє обов'язкове поле 'type'.");
        }

        String type = obj.get("type").getAsString();
        return parseAndValidate(obj, type);
    }
}
