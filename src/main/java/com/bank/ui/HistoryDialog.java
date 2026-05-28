package com.bank.ui;

import com.bank.model.Account;
import com.bank.model.Transaction;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class HistoryDialog {

    private final Stage dialog;

    public HistoryDialog(Stage owner, Account account) {
        dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.setTitle("Transaction History - " + account.getAccountNumber());

        VBox box = new VBox(10);
        box.setPadding(new Insets(20));

        Label header = new Label(account.getHolderName() + " | Current Balance: ₹" + account.getBalance());
        header.getStyleClass().add("subtitle");

        TableView<Transaction> table = new TableView<>();
        table.setItems(FXCollections.observableArrayList(account.getTransactions()));

        TableColumn<Transaction, String> tCol = new TableColumn<>("Time");
        tCol.setCellValueFactory(new PropertyValueFactory<>("formattedTime"));
        tCol.setPrefWidth(160);

        TableColumn<Transaction, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setPrefWidth(180);

        TableColumn<Transaction, Double> amtCol = new TableColumn<>("Amount");
        amtCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        amtCol.setPrefWidth(100);

        TableColumn<Transaction, Double> balCol = new TableColumn<>("Balance After");
        balCol.setCellValueFactory(new PropertyValueFactory<>("balanceAfter"));
        balCol.setPrefWidth(120);

        table.getColumns().add(tCol);
        table.getColumns().add(typeCol);
        table.getColumns().add(amtCol);
        table.getColumns().add(balCol);
        table.setPlaceholder(new Label("No transactions yet."));

        box.getChildren().addAll(header, table);

        Scene scene = new Scene(box, 600, 400);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        dialog.setScene(scene);
    }

    public void show() { dialog.showAndWait(); }
}
