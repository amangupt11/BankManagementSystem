package com.bank.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX application entry point.
 */
public class BankApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        DashboardView dashboard = new DashboardView(primaryStage);
        Scene scene = new Scene(dashboard.getRoot(), 900, 600);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());

        primaryStage.setTitle("Bank Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
