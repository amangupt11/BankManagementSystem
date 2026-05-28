package com.bank.ui;

import com.bank.model.Account;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class DepositDialog {

    private final Stage dialog;

    public DepositDialog(Stage owner, DashboardView dashboard, Account account) {
        dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.setTitle("Deposit Money");

        VBox box = new VBox(10);
        box.setPadding(new Insets(20));

        Label info = new Label("Account: " + account.getAccountNumber() + " (" + account.getHolderName() + ")");
        Label balLbl = new Label(String.format("Current Balance: ₹%.2f", account.getBalance()));
        Label amtLbl = new Label("Amount to deposit:");
        TextField amtField = new TextField();
        Button submit = new Button("Deposit");
        submit.getStyleClass().add("action-btn");
        Button cancel = new Button("Cancel");
        cancel.setOnAction(e -> dialog.close());

        submit.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(amtField.getText().trim());
                account.deposit(amt);
                dashboard.refresh();
                DashboardView.showInfo(String.format("Deposited ₹%.2f. New balance: ₹%.2f", amt, account.getBalance()));
                dialog.close();
            } catch (NumberFormatException ex) {
                DashboardView.showError("Please enter a valid number.");
            } catch (IllegalArgumentException ex) {
                DashboardView.showError(ex.getMessage());
            }
        });

        box.getChildren().addAll(info, balLbl, amtLbl, amtField, submit, cancel);

        Scene scene = new Scene(box, 360, 260);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        dialog.setScene(scene);
    }

    public void show() { dialog.showAndWait(); }
}
