package com.example.lab1_converter_fedyaeva;

import com.example.lab1_converter_fedyaeva.model.Product;
import com.example.lab1_converter_fedyaeva.model.UnitOfMeasurement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.TextField;
import javafx.util.StringConverter;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    @FXML
    private Label welcomeText;

    @FXML
    private ComboBox<Product> productComboBox;
    @FXML
    private ComboBox<UnitOfMeasurement> unitComboBox;
    @FXML
    private ComboBox<UnitOfMeasurement> unit2ComboBox;

    @FXML
    private TextField amountField;

    @FXML
    private Label otvet;

    @FXML
    protected void onConvertButtonClick() {
        // Валидация — все поля должны быть заполнены
        Product product = productComboBox.getValue();
        UnitOfMeasurement fromUnit = unitComboBox.getValue();
        UnitOfMeasurement toUnit = unit2ComboBox.getValue();
        String amountText = amountField.getText().trim();

        if (product == null || fromUnit == null || toUnit == null || amountText.isEmpty()) {
            otvet.setText("Заполните все поля!");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountText.replace(",", "."));
        } catch (NumberFormatException e) {
            otvet.setText("Введите корректное число!");
            return;
        }

        if (amount <= 0) {
            otvet.setText("Количество должно быть больше 0!");
            return;
        }

        // Сначала переводим всё в граммы, затем в целевую единицу
        double grams = toGrams(amount, fromUnit, product);
        double result = fromGrams(grams, toUnit, product);

        // Форматируем: если целое — без дробной части
        String formatted = (result == Math.floor(result))
                ? String.valueOf((long) result)
                : String.format("%.2f", result);

        otvet.setText(formatted + " " + toUnit.getName());
    }

    @FXML
    protected void onClearButtonClick() {
        productComboBox.setValue(null);
        unitComboBox.setValue(null);
        unit2ComboBox.setValue(null);
        amountField.clear();
        otvet.setText("");
    }

    private double toGrams(double amount, UnitOfMeasurement unit, Product product) {
        return switch (unit) {
            case GRAMM      -> amount;
            case KILOGRAMM  -> amount * 1000.0;
            case CUP_250    -> amount * product.getGramsPerCup250();
            case CUP_200    -> amount * product.getGramsPerCup200();
        };
    }

    private double fromGrams(double grams, UnitOfMeasurement unit, Product product) {
        return switch (unit) {
            case GRAMM      -> grams;
            case KILOGRAMM  -> grams / 1000.0;
            case CUP_250    -> grams / product.getGramsPerCup250();
            case CUP_200    -> grams / product.getGramsPerCup200();
        };
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void onOpenProductComboBox() {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Products
        initializeProducts();
        initializeProductConverter();

        // UnitOfMe
        initializeUnits();
        initializeUnitConverter();
        initializeUnit2Converter();
    }

    private void initializeProducts() {
        ObservableList<Product> products = FXCollections.observableArrayList(
                Product.values()
        );

        productComboBox.setItems(products);
    }

    private void initializeUnits() {
        ObservableList<UnitOfMeasurement> units = FXCollections.observableArrayList(
                UnitOfMeasurement.values()
        );
        unitComboBox.setItems(units);
        unit2ComboBox.setItems(units);
    }

    private void initializeProductConverter() {
        productComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Product product) {
                return product != null ? product.getName() : "";
            }

            @Override
            public Product fromString(String string) {
                // This method handles converting a typed string back to an object (if editable)
                // For display purposes, you might not need a complex implementation here.
                return null;
            }
        }
        );
    }
    private void initializeUnitConverter() {
        unitComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(UnitOfMeasurement product) {
                return product != null ? product.getName() : "";
            }
            @Override
            public UnitOfMeasurement fromString(String string) {
                // This method handles converting a typed string back to an object (if editable)
                // For display purposes, you might not need a complex implementation here.
                return null;
            }
        }
        );
    }
    private void initializeUnit2Converter() {
        unit2ComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(UnitOfMeasurement product) {
                return product != null ? product.getName() : "";
            }
            @Override
            public UnitOfMeasurement fromString(String string) {
                // This method handles converting a typed string back to an object (if editable)
                // For display purposes, you might not need a complex implementation here.
                 return null;
            }
        }
        );
    }



}
