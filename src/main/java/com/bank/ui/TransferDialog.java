package com.bank.ui;

import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Account;
import com.bank.service.BankService;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TransferDialog {

    private final Stage dialog;

    public TransferDialog(Stage owner, DashboardView dashboard, Account fromAccount) {
        dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.setTitle("Transfer Money");

        VBox box = new VBox(10);
        box.setPadding(new Insets(20));

        Label from = new Label("From: " + fromAccount.getAccountNumber() + " (Balance: ₹" + fromAccount.getBalance() + ")");
        Label toLbl = new Label("To account:");
        ComboBox<Account> toBox = new ComboBox<>();
        for (Account a : BankService.getInstance().getAllAccounts()) {
            if (!a.getAccountNumber().equals(fromAccount.getAccountNumber())) {
                toBox.getItems().add(a);
            }
        }
        if (!toBox.getItems().isEmpty()) toBox.setValue(toBox.getItems().get(0));

        Label amtLbl = new Label("Amount:");
        TextField amtField = new TextField();
        Button submit = new Button("Transfer");
        submit.getStyleClass().add("action-btn");
        Button cancel = new Button("Cancel");
        cancel.setOnAction(e -> dialog.close());

        submit.setOnAction(e -> {
            Account target = toBox.getValue();
            if (target == null) { DashboardView.showError("Please select a target account."); return; }
            try {
                double amt = Double.parseDouble(amtField.getText().trim());
                fromAccount.transferTo(target, amt);
                dashboard.refresh();
                DashboardView.showInfo(String.format("Transferred ₹%.2f to %s", amt, target.getAccountNumber()));
                dialog.close();
            } catch (NumberFormatException ex) {
                DashboardView.showError("Please enter a valid number.");
            } catch (IllegalArgumentException ex) {
                DashboardView.showError(ex.getMessage());
            } catch (InsufficientBalanceException ex) {
                DashboardView.showError(ex.getMessage());
            }
        });

        box.getChildren().addAll(from, toLbl, toBox, amtLbl, amtField, submit, cancel);

        Scene scene = new Scene(box, 400, 300);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        dialog.setScene(scene);
    }

    public void show() { dialog.showAndWait(); }
}
