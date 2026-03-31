package com.example.tripcost.controller;

import com.example.tripcost.MainApp;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class MainController {

    @FXML
    private Label titleLabel;

    @FXML
    private TextField distanceField;

    @FXML
    private TextField consumptionField;

    @FXML
    private TextField priceField;

    @FXML
    private Label resultLabel;

    @FXML
    private Button calculateButton;

    private ResourceBundle bundle;
    private Locale currentLocale;

    @FXML
    public void initialize() {
        currentLocale = Locale.getDefault();
        if (currentLocale.getLanguage().equals("fr")) {
            currentLocale = new Locale("fr", "FR");
        } else {
            currentLocale = new Locale("en", "US");
        }
        bundle = ResourceBundle.getBundle("messages", currentLocale);
    }

    @FXML
    private void calculate() {
        try {
            double distance = Double.parseDouble(distanceField.getText());
            double consumption = Double.parseDouble(consumptionField.getText());
            double price = Double.parseDouble(priceField.getText());

            double fuelNeeded = (consumption / 100.0) * distance;
            double totalCost = fuelNeeded * price;

            String text = MessageFormat.format(
                    bundle.getString("result.label"),
                    String.format("%.2f", fuelNeeded),
                    String.format("%.2f", totalCost)
            );

            resultLabel.setText(text);
        } catch (Exception e) {
            resultLabel.setText(bundle.getString("invalid.input"));
        }
    }

    @FXML
    private void switchToEnglish() {
        try {
            MainApp.loadView(new Locale("en", "US"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void switchToFrench() {
        try {
            MainApp.loadView(new Locale("fr", "FR"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}