package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.List;
import java.util.UUID;

public class StoreController {

    private static final String FILE_NAME = "input.json";

    @FXML private ComboBox<String> typeComboBox;
    @FXML private TextField brandField;
    @FXML private TextField materialField;

    @FXML private ComboBox<Size> sizeComboBox;
    @FXML private TextField priceField;
    @FXML private TextField quantityField;

    @FXML private Label statusLabel;
    @FXML private ListView<String> clothesListView;

    @FXML private TextField uuidSearchField;
    @FXML private TextArea resultArea;

    private Store store;

    @FXML
    public void initialize() {
        store = new Store("Galileo", "Україна, Сумська область, м. Охтирка, вул. Незалежності 2");

        List<Clothes> loadedClothes = FileManager.loadFromJson(FILE_NAME);
        for (Clothes item : loadedClothes) {
            store.addNewClothes(item, item.getQuantity());
        }

        typeComboBox.getItems().addAll("Pants", "Shirts", "Dress", "Jacket");
        sizeComboBox.getItems().addAll(Size.values());

        statusLabel.setText("Завантажено товарів із " + FILE_NAME + ": " + store.getClothesList().size());
        resultArea.setEditable(false);
        resultArea.setWrapText(true);
        
        clothesListView.getSelectionModel().selectedIndexProperty().addListener((obs, oldVal, newVal) -> {
            int index = newVal.intValue();
            List<Clothes> list = store.getClothesList();
            if (index >= 0 && index < list.size()) {
                uuidSearchField.setText(list.get(index).getUuid().toString());
            }
        });

        refreshListView();
    }

    @FXML
    private void onAddClick() {
        String type = typeComboBox.getValue();
        String brand = brandField.getText().trim();
        String material = materialField.getText().trim();
        Size size = sizeComboBox.getValue();
        String priceText = priceField.getText().trim();
        String quantityText = quantityField.getText().trim();

        if (type == null || brand.isEmpty() || material.isEmpty()
                || size == null || priceText.isEmpty() || quantityText.isEmpty()) {
            statusLabel.setText("Помилка: заповніть усі поля!");
            return;
        }

        double price;
        int quantity;
        try {
            price = Double.parseDouble(priceText);
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            statusLabel.setText("Помилка: ціна має бути числом, а кількість — цілим числом.");
            return;
        }

        try {
            Clothes item;
            switch (type) {
                case "Pants":
                    item = new Pants(brand, material, size, price, quantity, 100.0, "Regular");
                    break;
                case "Shirts":
                    item = new Shirts(brand, material, size, price, quantity, "Long", true);
                    break;
                case "Dress":
                    item = new Dress(brand, material, size, price, quantity, 65.0, "Black", 92.0, 88.0);
                    break;
                case "Jacket":
                    item = new Jacket(brand, material, size, price, quantity, "Casual", true);
                    break;
                default:
                    statusLabel.setText("Невідомий тип одягу.");
                    return;
            }

            store.addNewClothes(item, quantity);
            FileManager.saveToJson(store.getClothesList(), FILE_NAME);
            refreshListView();
            clearInputFields();
            statusLabel.setText("Додано та збережено: " + item.toShortString());
        } catch (IllegalArgumentException e) {
            statusLabel.setText("Помилка: " + e.getMessage());
        }
    }

    @FXML
    private void onSearchClick() {
        String input = uuidSearchField.getText().trim();
        if (input.isEmpty()) {
            resultArea.setText("Введіть UUID для пошуку.");
            return;
        }

        UUID uuid;
        try {
            uuid = UUID.fromString(input);
        } catch (IllegalArgumentException e) {
            resultArea.setText("Некоректний формат UUID (xxxxxxxx-xxxx-Mxxx-Nxxx-xxxxxxxxxxxx).");
            return;
        }

        List<Clothes> found = store.searchByUUID(uuid);
        if (!found.isEmpty()) {
            resultArea.setText(found.get(0).toString().trim());
        } else {
            resultArea.setText("Товар із UUID " + uuid + " не знайдено.");
        }
    }

    private void refreshListView() {
        clothesListView.getItems().clear();
        for (Clothes item : store.getClothesList()) {
            clothesListView.getItems().add(item.toShortString());
        }
    }

    private void clearInputFields() {
        brandField.clear();
        materialField.clear();
        priceField.clear();
        quantityField.clear();
    }
}