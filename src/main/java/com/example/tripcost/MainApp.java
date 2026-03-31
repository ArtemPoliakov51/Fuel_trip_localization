package com.example.tripcost;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Locale;
import java.util.ResourceBundle;

public class MainApp extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        loadView(new Locale("en", "US"));
    }

    public static void loadView(Locale locale) throws Exception {
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);

        FXMLLoader loader = new FXMLLoader(
                MainApp.class.getResource("/main-view.fxml"),
                bundle
        );

        Scene scene = new Scene(loader.load(), 500, 400);

        primaryStage.setTitle("Trip Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}