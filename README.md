# 🏨 Hotel Management System (JavaFX + OOP)

A desktop-based Hotel Management System built using **JavaFX** and **Object-Oriented Programming (OOP)** principles.
The application provides a clean graphical interface to manage rooms, customers, bookings, and checkouts efficiently.

---

## 📌 Features

### 🔹 Room Management

* Add new rooms with:

  * Room Number
  * Room Type (Single / Double / Deluxe)
* View all rooms in a structured table
* Filter and display only available rooms
* Real-time availability tracking

### 🔹 Customer & Booking

* Capture customer details:

  * Name
  * Phone Number
* Book rooms for a specified number of days
* Prevent booking of already occupied rooms
* Automatic bill calculation based on room type and duration

### 🔹 Checkout System

* Release rooms upon checkout
* Instantly update room availability

### 🔹 User Interface

* Built using JavaFX components:

  * `Label`, `TextField`, `Button`, `ComboBox`, `TableView`
* Clean layout using `GridPane` and `VBox`
* Color-coded room status:

  * 🟢 Available
  * 🔴 Booked
* Popup alerts for success and error handling

---

## 🧠 OOP Concepts Used

* **Encapsulation** → Private fields with getters/setters
* **Inheritance** → `SingleRoom`, `DoubleRoom`, `DeluxeRoom` extend `Room`
* **Polymorphism** → Overridden `calculatePrice()` method
* **Abstraction** → Abstract `Room` class
* **Design Pattern** → Factory Pattern (`RoomFactory` for object creation)

---

## 🏗️ Project Structure

```
hotel-management/
│
├── src/
│   ├── Main.java
│   ├── model/
│   │   ├── Room.java
│   │   ├── SingleRoom.java
│   │   ├── DoubleRoom.java
│   │   ├── DeluxeRoom.java
│   │   ├── Customer.java
│   │   └── Booking.java
│   │
│   ├── service/
│   │   ├── HotelManager.java
│   │   └── RoomFactory.java
│   │
│   └── ui/
│       └── MainUI.java
```

---

## ⚙️ Technologies Used

* Java (JDK 17/21/26)
* JavaFX SDK
* VS Code (or IntelliJ)
* OOP Design Principles

---


## 🚀 Key Highlights

* Fully functional standalone desktop application
* Clean separation of UI, business logic, and data models
* Real-world simulation of hotel booking workflow
* Professional UI with TableView and dynamic updates

---

## 📈 Future Enhancements

* Database integration (MySQL / SQLite)
* Login system (Admin/User roles)
* Date-based booking system
* File persistence (save/load data)
* Search and sorting features

---

## 👩‍💻 Author

Developed as part of an Object-Oriented Software Development project.

---



