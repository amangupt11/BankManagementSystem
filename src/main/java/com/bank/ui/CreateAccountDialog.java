package com.bank.ui;

import com.bank.service.BankService;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class CreateAccountDialog {

    private final Stage dialog;
    private final DashboardView dashboard;

    public CreateAccountDialog(Stage owner, DashboardView dashboard) {
        this.dashboard = dashboard;
        this.dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.setTitle("Create New Account");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        Label nameLbl = new Label("Holder Name:");
        TextField nameField = new TextField();
        Label typeLbl = new Label("Account Type:");
        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("SAVINGS", "CURRENT");
        typeBox.setValue("SAVINGS");
        Label balLbl = new Label("Opening Balance:");
        TextField balField = new TextField("1000");

        grid.add(nameLbl, 0, 0); grid.add(nameField, 1, 0);
        grid.add(typeLbl, 0, 1); grid.add(typeBox,  1, 1);
        grid.add(balLbl,  0, 2); grid.add(balField, 1, 2);

        Button submit = new Button("Create Account");
        submit.getStyleClass().add("action-btn");
        Button cancel = new Button("Cancel");
        cancel.setOnAction(e -> dialog.close());

        submit.setOnAction(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) { DashboardView.showError("Holder name is required."); return; }
            double bal;
            try { bal = Double.parseDouble(balField.getText().trim()); }
            catch (NumberFormatException ex) { DashboardView.showError("Invalid opening balance."); return; }
            if (bal < 0) { DashboardView.showError("Opening balance cannot be negative."); return; }

            BankService svc = BankService.getInstance();
            if ("SAVINGS".equals(typeBox.getValue())) {
                if (bal < 1000) { DashboardView.showError("Savings account needs minimum 1000."); return; }
                svc.createSavingsAccount(name, bal);
            } else {
                svc.createCurrentAccount(name, bal);
            }
            dashboard.refresh();
            DashboardView.showInfo("Account created successfully!");
            dialog.close();
        });

        VBox buttons = new VBox(10, submit, cancel);
        grid.add(buttons, 1, 3);

        Scene scene = new Scene(grid, 380, 250);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        dialog.setScene(scene);
    }

    public void show() { dialog.showAndWait(); }
}
