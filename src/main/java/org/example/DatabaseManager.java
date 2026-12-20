package org.example;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.List;
import java.util.Properties;

/**
 * Клас для встановлення підключення з БД та наповнення таблиці даними.
 */
public class DatabaseManager {
    private final String url;
    private final String user;
    private final String password;

    /**
     * Конструктор класу. Зчитує параметри конфігурації з файлу в атрибути класу.
     * @param configPath шлях до файлу конфігурації
     * @throws RuntimeException Якщо виникли помилки при зчитуванні з файлу
     */
    public DatabaseManager(String configPath) {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(configPath)) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Не вдалося зчитати файл конфігурації: " + configPath, e);
        }
        this.url = props.getProperty("db.url");
        this.user = props.getProperty("db.user");
        this.password = props.getProperty("db.password");
    }

    /**
     * Метод для виконання операції INSERT до БД. Використовується PreparedStatement.
     * @param item об'єкт класу Clothes
     */
    public void insertClothes(Clothes item) {
        String sql = "INSERT INTO clothes (" +
                "type, brand, material, size, price, quantity, " +
                "length, fit, sleeve_type, has_collar, " +
                "waist_circumference, dress_color, hip_circumference, chest_circumference, " +
                "jacket_type, has_cuff" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Базові поля (1–6)
            stmt.setString(1, item.getClass().getSimpleName());
            stmt.setString(2, item.getBrand());
            stmt.setString(3, item.getMaterial());
            stmt.setString(4, item.getSize().name());
            stmt.setDouble(5, item.getPrice());
            stmt.setInt(6, item.getQuantity());

            // Поля підкласів за замовчуванням NULL (7–16)
            stmt.setNull(7, Types.NUMERIC);
            stmt.setNull(8, Types.VARCHAR);
            stmt.setNull(9, Types.VARCHAR);
            stmt.setNull(10, Types.BOOLEAN);
            stmt.setNull(11, Types.NUMERIC);
            stmt.setNull(12, Types.VARCHAR);
            stmt.setNull(13, Types.NUMERIC);
            stmt.setNull(14, Types.NUMERIC);
            stmt.setNull(15, Types.VARCHAR);
            stmt.setNull(16, Types.BOOLEAN);

            // Заповнення специфічних полів залежно від підкласу
            if (item instanceof Pants) {
                Pants p = (Pants) item;
                stmt.setDouble(7, p.getLength());
                stmt.setString(8, p.getFit());
            } else if (item instanceof Shirts) {
                Shirts s = (Shirts) item;
                stmt.setString(9, s.getSleeveType());
                stmt.setBoolean(10, s.isHasCollar());
            } else if (item instanceof Dress) {
                Dress d = (Dress) item;
                stmt.setDouble(11, d.getWaistCircumference());
                stmt.setString(12, d.getDressColor());
                stmt.setDouble(13, d.getHipCircumference());
                stmt.setDouble(14, d.getChestCircumference());
            } else if (item instanceof Jacket) {
                Jacket j = (Jacket) item;
                stmt.setString(15, j.getJacketType());
                stmt.setBoolean(16, j.isHasCuff());
            }

            stmt.executeUpdate();
            System.out.println("\n[УВАГА] - Об'єкт успішно збережено в базу даних!");
        } catch (SQLException e) {
            System.out.println("\n[ПОМИЛКА] - Помилка роботи з БД: " + e.getMessage());
        }
    }

    /**
     * Метод для перевірки наявності рядків в таблиці.
     * @return true або false
     */
    public boolean isTableEmpty() {
        String sql = "SELECT COUNT(*) FROM clothes";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int count = rs.getInt(1);
                return count == 0;
            }
        } catch (SQLException e) {
            System.out.println("\n[ПОМИЛКА] - Не вдалося перевірити стан таблиці: " + e.getMessage());
        }
        return false;
    }

    /**
     * Метод для додавання готових об'єктів з файлу input.json до таблиці БД.
     * @param items список об'єктів класу Clothes
     */
    public void seedIfEmpty(List<Clothes> items) {
        if (!isTableEmpty()) {
            System.out.println("\n[УВАГА] - База даних уже містить записи. Початкове заповнення пропущено!");
            return;
        }

        if (items == null || items.isEmpty()) {
            System.out.println("\n[УВАГА] - Немає даних для початкового заповнення БД!");
            return;
        }

        for (Clothes item : items) {
            insertClothes(item);
        }
        System.out.println("\n[УВАГА] - Початкове заповнення БД завершено!");
    }
}
