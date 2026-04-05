package com.example.tripcost.controller;

import com.example.tripcost.Localization;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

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

    private String currentLang = "en";

    @FXML
    public void initialize() {
        resultLabel.setText(Localization.getText("result", currentLang));
    }

    @FXML
    private void calculate() {
        try {
            double distance = Double.parseDouble(distanceField.getText());
            double consumption = Double.parseDouble(consumptionField.getText());
            double price = Double.parseDouble(priceField.getText());

            double fuelNeeded = (consumption / 100.0) * distance;
            double totalCost = fuelNeeded * price;

            String text = Localization.getText("result", currentLang) + ": "
                    + String.format("%.2f", fuelNeeded)
                    + " / "
                    + String.format("%.2f", totalCost);

            resultLabel.setText(text);

        } catch (Exception e) {
            resultLabel.setText(Localization.getText("error.invalid", currentLang));
        }
    }

    @FXML
    private void switchToEnglish() {
        currentLang = "en";
        resultLabel.setText(Localization.getText("result", currentLang));
    }

    @FXML
    private void switchToFrench() {
        currentLang = "fr";
        resultLabel.setText(Localization.getText("result", currentLang));
    }
}