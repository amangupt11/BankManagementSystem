package com.bank.ui;

import com.bank.model.Account;
import com.bank.service.BankService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * Main dashboard - shows account list and action buttons.
 */
public class DashboardView {

    private final BorderPane root;
    private final TableView<Account> accountTable;
    private final ObservableList<Account> accountData;
    private final BankService service = BankService.getInstance();
    private final Stage stage;

    public DashboardView(Stage stage) {
        this.stage = stage;
        this.root = new BorderPane();
        this.root.getStyleClass().add("dashboard");

        // ===== HEADER =====
        Text title = new Text("Bank Management System");
        title.getStyleClass().add("title");
        HBox header = new HBox(title);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));
        header.getStyleClass().add("header");
        root.setTop(header);

        // ===== TABLE =====
        accountTable = new TableView<>();
        accountData = FXCollections.observableArrayList(service.getAllAccounts());
        accountTable.setItems(accountData);

        TableColumn<Account, String> col1 = new TableColumn<>("Account Number");
        col1.setCellValueFactory(new PropertyValueFactory<>("accountNumber"));
        col1.setPrefWidth(150);

        TableColumn<Account, String> col2 = new TableColumn<>("Holder Name");
        col2.setCellValueFactory(new PropertyValueFactory<>("holderName"));
        col2.setPrefWidth(200);

        TableColumn<Account, String> col3 = new TableColumn<>("Type");
        col3.setCellValueFactory(new PropertyValueFactory<>("accountType"));
        col3.setPrefWidth(120);

        TableColumn<Account, Double> col4 = new TableColumn<>("Balance");
        col4.setCellValueFactory(new PropertyValueFactory<>("balance"));
        col4.setPrefWidth(150);

        accountTable.getColumns().add(col1);
        accountTable.getColumns().add(col2);
        accountTable.getColumns().add(col3);
        accountTable.getColumns().add(col4);
        accountTable.setPlaceholder(new Label("No accounts yet. Create one to get started."));

        VBox center = new VBox(accountTable);
        center.setPadding(new Insets(20));
        VBox.setVgrow(accountTable, javafx.scene.layout.Priority.ALWAYS);
        root.setCenter(center);

        // ===== ACTION BUTTONS =====
        Button createBtn = makeBtn("➕  Create Account");
        Button depositBtn = makeBtn("💰  Deposit");
        Button withdrawBtn = makeBtn("💸  Withdraw");
        Button transferBtn = makeBtn("🔁  Transfer");
        Button historyBtn = makeBtn("📜  History");
        Button refreshBtn = makeBtn("🔄  Refresh");

        createBtn.setOnAction(e -> openCreateDialog());
        depositBtn.setOnAction(e -> openDepositDialog());
        withdrawBtn.setOnAction(e -> openWithdrawDialog());
        transferBtn.setOnAction(e -> openTransferDialog());
        historyBtn.setOnAction(e -> openHistoryDialog());
        refreshBtn.setOnAction(e -> refresh());

        HBox actions = new HBox(10, createBtn, depositBtn, withdrawBtn, transferBtn, historyBtn, refreshBtn);
        actions.setAlignment(Pos.CENTER);
        actions.setPadding(new Insets(15));
        actions.getStyleClass().add("action-bar");
        root.setBottom(actions);
    }

    private Button makeBtn(String text) {
        Button b = new Button(text);
        b.getStyleClass().add("action-btn");
        return b;
    }

    public BorderPane getRoot() {
        return root;
    }

    public void refresh() {
        accountData.setAll(service.getAllAccounts());
        accountTable.refresh();
    }

    private Account getSelected() {
        Account a = accountTable.getSelectionModel().getSelectedItem();
        if (a == null) {
            showInfo("Please select an account from the table first.");
        }
        return a;
    }

    private void openCreateDialog()   { new CreateAccountDialog(stage, this).show(); }
    private void openDepositDialog()  { Account a = getSelected(); if (a != null) new DepositDialog(stage, this, a).show(); }
    private void openWithdrawDialog() { Account a = getSelected(); if (a != null) new WithdrawDialog(stage, this, a).show(); }
    private void openTransferDialog() { Account a = getSelected(); if (a != null) new TransferDialog(stage, this, a).show(); }
    private void openHistoryDialog()  { Account a = getSelected(); if (a != null) new HistoryDialog(stage, a).show(); }

    static void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }

    static void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
