package ui;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.*;
import service.*;

public class MainUI extends Application {

    private HotelManager manager = new HotelManager();
    private TableView<Room> table = new TableView<>();

    @Override
    public void start(Stage stage) {

        // ===== ROOM INPUT =====
        TextField roomNo = new TextField();
        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Single", "Double", "Deluxe");

        Button addRoomBtn = new Button("Add Room");
        addRoomBtn.setOnAction(e -> {
            try {
                Room r = RoomFactory.createRoom(
                        typeBox.getValue(),
                        Integer.parseInt(roomNo.getText())
                );
                manager.addRoom(r);
                updateTable(manager.getRooms());
                showSuccess("Room added successfully!");
                roomNo.clear();
                typeBox.setValue(null);
            } catch (Exception ex) {
                showError("Invalid room details!");
            }
        });

        // ===== TABLE VIEW =====
        TableColumn<Room, String> colNo = new TableColumn<>("Room No");
        colNo.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getRoomNumber())));

        TableColumn<Room, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getType()));

        TableColumn<Room, String> colPrice = new TableColumn<>("Price");
        colPrice.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getPrice())));

        TableColumn<Room, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().isAvailable() ? "Available" : "Booked"));

        table.getColumns().addAll(colNo, colType, colPrice, colStatus);
        table.setPrefHeight(200);

        // ===== COLOR CODING =====
        table.setRowFactory(tv -> new TableRow<Room>() {
            @Override
            protected void updateItem(Room room, boolean empty) {
                super.updateItem(room, empty);

                if (room == null || empty) {
                    setStyle("");
                } else if (room.isAvailable()) {
                    setStyle("-fx-background-color: #d4edda;"); // green
                } else {
                    setStyle("-fx-background-color: #f8d7da;"); // red
                }
            }
        });

        // ===== VIEW BUTTONS =====
        Button viewAllBtn = new Button("View All Rooms");
        viewAllBtn.setOnAction(e -> updateTable(manager.getRooms()));

        Button availableBtn = new Button("Show Available Rooms");
        availableBtn.setOnAction(e -> {
            var available = manager.getRooms().stream()
                    .filter(Room::isAvailable)
                    .toList();
            updateTable(available);
        });

        // ===== BOOKING =====
        TextField cname = new TextField();
        TextField phone = new TextField();
        TextField bookRoomNo = new TextField();
        TextField days = new TextField();

        Button bookBtn = new Button("Book Room");
        bookBtn.setOnAction(e -> {
            try {
                Booking b = manager.bookRoom(
                        cname.getText(),
                        phone.getText(),
                        Integer.parseInt(bookRoomNo.getText()),
                        Integer.parseInt(days.getText())
                );

                if (b != null) {
                    showSuccess("Booking Successful!\nBill: ₹" + b.getTotalBill());
                    updateTable(manager.getRooms());
                } else {
                    showError("Room not available!");
                }

                cname.clear();
                phone.clear();
                bookRoomNo.clear();
                days.clear();

            } catch (Exception ex) {
                showError("Invalid input!");
            }
        });

        // ===== CHECKOUT =====
        TextField checkoutRoom = new TextField();
        Button checkoutBtn = new Button("Checkout");

        checkoutBtn.setOnAction(e -> {
            try {
                manager.checkout(Integer.parseInt(checkoutRoom.getText()));
                showSuccess("Checkout successful!");
                updateTable(manager.getRooms());
                checkoutRoom.clear();
            } catch (Exception ex) {
                showError("Invalid room!");
            }
        });

        // ===== LAYOUT =====
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(15);
        grid.setVgap(15);

        // Room Section
        grid.add(new Label("Room Number"), 0, 0);
        grid.add(roomNo, 1, 0);

        grid.add(new Label("Room Type"), 2, 0);
        grid.add(typeBox, 3, 0);

        grid.add(addRoomBtn, 4, 0);

        grid.add(viewAllBtn, 1, 1);
        grid.add(availableBtn, 2, 1);

        // Customer Section
        grid.add(new Label("Customer Name"), 1, 2);
        grid.add(new Label("Phone Number"), 2, 2);

        grid.add(new Label("Customer"), 0, 3);
        grid.add(cname, 1, 3);
        grid.add(phone, 2, 3);

        // Booking Section
        grid.add(new Label("Room Number"), 1, 4);
        grid.add(new Label("No. of Days"), 2, 4);

        grid.add(new Label("Booking"), 0, 5);
        grid.add(bookRoomNo, 1, 5);
        grid.add(days, 2, 5);
        grid.add(bookBtn, 4, 5);

        // Checkout Section
        grid.add(new Label("Checkout Room"), 0, 6);
        grid.add(checkoutRoom, 1, 6);
        grid.add(checkoutBtn, 2, 6);

        VBox root = new VBox(15, grid, table);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 800, 500);

        stage.setTitle("Hotel Management System");
        stage.setScene(scene);
        stage.show();
    }

    // ===== ALERT METHODS =====
    private void showSuccess(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void updateTable(java.util.List<Room> rooms) {
        table.getItems().setAll(rooms);
    }
}