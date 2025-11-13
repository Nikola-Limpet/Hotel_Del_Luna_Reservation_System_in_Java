import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;
import java.io.FileInputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

public class HotelReservationGUI extends Application {
    private ArrayList<Booking> bookings;
    private ArrayList<Room> rooms;
    private String bookingsFile = "bookings.txt";
    private String roomsFile = "rooms.txt";
    private int nextBookingID = 1;
    private Stage primaryStage;
    private Scene mainScene;

    // Color Palette
    private static final String COLOR_CREAM = "#f0e491";
    private static final String COLOR_LIGHT_GREEN = "#bbc863";
    private static final String COLOR_MEDIUM_GREEN = "#658c58";
    private static final String COLOR_DARK_GREEN = "#31694e";
    private static final String COLOR_WHITE = "#ffffff";
    private static final String COLOR_BACKGROUND = "#f5f5f0";

    // Enhanced Status Colors
    private static final String COLOR_AVAILABLE = "#4CAF50"; // Bright green for available
    private static final String COLOR_OCCUPIED = "#FF6B6B";  // Soft red for occupied
    private static final String COLOR_SUCCESS = "#81C784";   // Light green for success
    private static final String COLOR_WARNING = "#FFB74D";   // Orange for warnings

    // Font family (Geist)
    private static final String FONT_FAMILY = "Geist";
    private static Font geistFont;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Hotel del Luna - Reservation System");

        // Set application icon
        try {
            Image icon = new Image(new FileInputStream("hotel.png"));
            primaryStage.getIcons().add(icon);
            System.out.println("Hotel icon loaded successfully!");
        } catch (Exception e) {
            System.out.println("Could not load hotel icon: " + e.getMessage());
        }

        // Load Geist font
        try {
            geistFont = Font.loadFont(new File("Geist/Geist-VariableFont_wght.ttf").toURI().toString(), 14);
            if (geistFont != null) {
                System.out.println("Geist font loaded successfully!");
            }
        } catch (Exception e) {
            System.out.println("Could not load Geist font, using system default.");
        }

        // Load data
        loadData();

        // Create main dashboard
        mainScene = createMainDashboard();

        primaryStage.setScene(mainScene);
        primaryStage.setWidth(1200);
        primaryStage.setHeight(800);
        primaryStage.setMinWidth(1200);
        primaryStage.setMinHeight(800);
        primaryStage.setOnCloseRequest(e -> {
            e.consume();
            handleExit();
        });
        primaryStage.show();
    }

    private void loadData() {
        this.bookings = FileHandler.loadBookings(bookingsFile);
        this.rooms = FileHandler.loadRooms(roomsFile);

        if (rooms.isEmpty()) {
            initializeRooms();
        }

        if (!bookings.isEmpty()) {
            nextBookingID = bookings.stream()
                    .mapToInt(Booking::getBookingID)
                    .max()
                    .orElse(0) + 1;
        }
    }

    private void initializeRooms() {
        rooms.add(new Room(101, "Standard", 100.0));
        rooms.add(new Room(102, "Standard", 100.0));
        rooms.add(new Room(103, "Standard", 100.0));
        rooms.add(new Room(201, "Deluxe", 150.0));
        rooms.add(new Room(202, "Deluxe", 150.0));
        rooms.add(new Room(203, "Deluxe", 150.0));
        rooms.add(new Room(301, "Luxury", 250.0));
        rooms.add(new Room(302, "Luxury", 250.0));
        rooms.add(new Room(303, "Luxury", 250.0));
    }

    private Scene createMainDashboard() {
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: " + COLOR_BACKGROUND + ";");

        // Header
        VBox header = createHeader();
        mainLayout.setTop(header);

        // Center content with menu buttons
        VBox centerContent = new VBox(20);
        centerContent.setAlignment(Pos.CENTER);
        centerContent.setPadding(new Insets(30));

        // Add character images and welcome text
        HBox welcomeSection = new HBox(30);
        welcomeSection.setAlignment(Pos.CENTER);

        // Hotel Owner Image (Left)
        try {
            Image ownerImage = new Image(new FileInputStream("hotel-owner-at-top-left.png"));
            ImageView ownerView = new ImageView(ownerImage);
            ownerView.setFitWidth(140);
            ownerView.setFitHeight(190);
            ownerView.setPreserveRatio(true);
            ownerView.setStyle("-fx-effect: dropshadow(gaussian, rgba(49,105,78,0.3), 15, 0, 0, 3);");
            welcomeSection.getChildren().add(ownerView);
        } catch (Exception e) {
            System.out.println("Could not load hotel owner image: " + e.getMessage());
        }

        // Welcome text with emojis
        VBox welcomeTextBox = new VBox(10);
        welcomeTextBox.setAlignment(Pos.CENTER);

        Text welcomeText = new Text("🌙 Welcome to Hotel del Luna 🏨");
        welcomeText.setFont(Font.font("Geist", FontWeight.BOLD, 28));
        welcomeText.setStyle("-fx-fill: " + COLOR_DARK_GREEN + ";");

        Text subWelcome = new Text("✨ Your Dream Destination ✨");
        subWelcome.setFont(Font.font("Geist", FontWeight.NORMAL, 16));
        subWelcome.setStyle("-fx-fill: " + COLOR_MEDIUM_GREEN + "; -fx-font-style: italic;");

        welcomeTextBox.getChildren().addAll(welcomeText, subWelcome);
        welcomeSection.getChildren().add(welcomeTextBox);

        // Manager Image (Right)
        try {
            Image managerImage = new Image(new FileInputStream("manager-at-top-right.png"));
            ImageView managerView = new ImageView(managerImage);
            managerView.setFitWidth(140);
            managerView.setFitHeight(190);
            managerView.setPreserveRatio(true);
            managerView.setStyle("-fx-effect: dropshadow(gaussian, rgba(49,105,78,0.3), 15, 0, 0, 3);");
            welcomeSection.getChildren().add(managerView);
        } catch (Exception e) {
            System.out.println("Could not load manager image: " + e.getMessage());
        }

        // Statistics panel
        HBox statsPanel = createStatsPanel();

        // Menu buttons
        GridPane buttonGrid = new GridPane();
        buttonGrid.setHgap(25);
        buttonGrid.setVgap(25);
        buttonGrid.setAlignment(Pos.CENTER);

        Button bookRoomBtn = createDashboardButton("🛏️ Book a Room");
        Button viewAvailBtn = createDashboardButton("🏨 Room Availability");
        Button viewBookingsBtn = createDashboardButton("📋 View Bookings");
        Button searchBtn = createDashboardButton("🔍 Search Booking");
        Button cancelBtn = createDashboardButton("❌ Cancel Reservation");
        Button exitBtn = createDashboardButton("💾 Save & Exit");

        bookRoomBtn.setOnAction(e -> showBookingForm());
        viewAvailBtn.setOnAction(e -> showRoomAvailability());
        viewBookingsBtn.setOnAction(e -> showAllBookings());
        searchBtn.setOnAction(e -> showSearchForm());
        cancelBtn.setOnAction(e -> showCancelForm());
        exitBtn.setOnAction(e -> handleExit());

        buttonGrid.add(bookRoomBtn, 0, 0);
        buttonGrid.add(viewAvailBtn, 1, 0);
        buttonGrid.add(viewBookingsBtn, 0, 1);
        buttonGrid.add(searchBtn, 1, 1);
        buttonGrid.add(cancelBtn, 0, 2);
        buttonGrid.add(exitBtn, 1, 2);

        centerContent.getChildren().addAll(welcomeSection, statsPanel, buttonGrid);

        // Wrap center content in ScrollPane to make it scrollable
        ScrollPane scrollPane = new ScrollPane(centerContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: " + COLOR_BACKGROUND + "; -fx-background-color: " + COLOR_BACKGROUND + ";");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        mainLayout.setCenter(scrollPane);

        // Add professional footer
        mainLayout.setBottom(createFooter());

        return new Scene(mainLayout);
    }

    private VBox createHeader() {
        VBox header = new VBox(10);
        header.setStyle("-fx-background-color: " + COLOR_MEDIUM_GREEN + "; -fx-padding: 25;");
        header.setAlignment(Pos.CENTER);

        // Add hotel logo
        try {
            Image logoImage = new Image(new FileInputStream("hotel.png"));
            ImageView logo = new ImageView(logoImage);
            logo.setFitWidth(60);
            logo.setFitHeight(60);
            logo.setPreserveRatio(true);

            HBox logoBox = new HBox(logo);
            logoBox.setAlignment(Pos.CENTER);
            header.getChildren().add(logoBox);
        } catch (Exception e) {
            System.out.println("Could not load logo in header: " + e.getMessage());
        }

        Text title = new Text("HOTEL DEL LUNA");
        title.setFont(Font.font("Geist", FontWeight.BOLD, 44));
        title.setStyle("-fx-fill: white; -fx-letter-spacing: 2px;");

        Text subtitle = new Text("Where Dreams Meet Luxury Under the Moonlight");
        subtitle.setFont(Font.font("Geist", FontWeight.NORMAL, 18));
        subtitle.setStyle("-fx-fill: " + COLOR_CREAM + "; -fx-font-style: italic;");

        header.getChildren().addAll(title, subtitle);
        return header;
    }

    private VBox createFooter() {
        VBox footer = new VBox(8);
        footer.setStyle("-fx-background-color: " + COLOR_DARK_GREEN + "; -fx-padding: 20;");
        footer.setAlignment(Pos.CENTER);

        Text hotelInfo = new Text("Hotel del Luna");
        hotelInfo.setFont(Font.font("Geist", FontWeight.BOLD, 14));
        hotelInfo.setStyle("-fx-fill: white;");

        Text contactInfo = new Text("📍 123 Moonlight Avenue, Dream City | ☎ +1 (555) 123-4567 | ✉ reservations@hoteldelluna.com");
        contactInfo.setFont(Font.font("Geist", FontWeight.NORMAL, 12));
        contactInfo.setStyle("-fx-fill: " + COLOR_CREAM + ";");

        Text copyright = new Text("© 2025 Hotel del Luna. All Rights Reserved. | Check-in: 3:00 PM | Check-out: 11:00 AM");
        copyright.setFont(Font.font("Geist", FontWeight.NORMAL, 11));
        copyright.setStyle("-fx-fill: " + COLOR_LIGHT_GREEN + "; -fx-font-style: italic;");

        footer.getChildren().addAll(hotelInfo, contactInfo, copyright);
        return footer;
    }

    private HBox createStatsPanel() {
        HBox statsPanel = new HBox(30);
        statsPanel.setAlignment(Pos.CENTER);
        statsPanel.setStyle("-fx-background-color: white; -fx-padding: 25; -fx-background-radius: 12; " +
                "-fx-effect: dropshadow(gaussian, rgba(49,105,78,0.15), 10, 0, 0, 2);");

        long availableRooms = rooms.stream().filter(Room::isAvailable).count();
        long occupiedRooms = rooms.size() - availableRooms;
        int totalBookings = bookings.size();

        VBox stat1 = createStatBox("Available Rooms", String.valueOf(availableRooms), COLOR_MEDIUM_GREEN);
        VBox stat2 = createStatBox("Occupied Rooms", String.valueOf(occupiedRooms), COLOR_DARK_GREEN);
        VBox stat3 = createStatBox("Total Bookings", String.valueOf(totalBookings), COLOR_LIGHT_GREEN);

        statsPanel.getChildren().addAll(stat1, stat2, stat3);
        return statsPanel;
    }

    private VBox createStatBox(String label, String value, String color) {
        VBox statBox = new VBox(8);
        statBox.setAlignment(Pos.CENTER);
        statBox.setPrefWidth(180);

        Text valueText = new Text(value);
        valueText.setFont(Font.font("Geist", FontWeight.BOLD, 42));
        valueText.setStyle("-fx-fill: " + color + ";");

        Text labelText = new Text(label);
        labelText.setFont(Font.font("Geist", FontWeight.NORMAL, 14));
        labelText.setStyle("-fx-fill: " + COLOR_DARK_GREEN + ";");

        statBox.getChildren().addAll(valueText, labelText);
        return statBox;
    }

    private Button createDashboardButton(String text) {
        Button button = new Button(text);
        button.setPrefSize(280, 100);
        button.setStyle("-fx-background-color: white; -fx-text-fill: " + COLOR_DARK_GREEN + "; " +
                "-fx-font-family: 'Geist'; -fx-font-size: 17px; -fx-font-weight: 600; " +
                "-fx-background-radius: 12; -fx-border-color: " + COLOR_LIGHT_GREEN + "; " +
                "-fx-border-width: 2; -fx-border-radius: 12; " +
                "-fx-effect: dropshadow(gaussian, rgba(49,105,78,0.15), 10, 0, 0, 3);");

        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: " + COLOR_MEDIUM_GREEN + "; " +
                "-fx-text-fill: white; -fx-font-family: 'Geist'; -fx-font-size: 17px; -fx-font-weight: 600; " +
                "-fx-background-radius: 12; -fx-border-color: " + COLOR_MEDIUM_GREEN + "; " +
                "-fx-border-width: 2; -fx-border-radius: 12; " +
                "-fx-effect: dropshadow(gaussian, rgba(49,105,78,0.4), 15, 0, 0, 5); -fx-cursor: hand;"));

        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: white; " +
                "-fx-text-fill: " + COLOR_DARK_GREEN + "; -fx-font-family: 'Geist'; " +
                "-fx-font-size: 17px; -fx-font-weight: 600; -fx-background-radius: 12; " +
                "-fx-border-color: " + COLOR_LIGHT_GREEN + "; -fx-border-width: 2; -fx-border-radius: 12; " +
                "-fx-effect: dropshadow(gaussian, rgba(49,105,78,0.15), 10, 0, 0, 3);"));

        return button;
    }

    private void showBookingForm() {
        Stage bookingStage = new Stage();
        bookingStage.setTitle("Book a Room");
        bookingStage.setMinWidth(650);
        bookingStage.setMinHeight(750);

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: " + COLOR_BACKGROUND + "; -fx-background-color: " + COLOR_BACKGROUND + ";");

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: " + COLOR_BACKGROUND + ";");
        layout.setAlignment(Pos.TOP_CENTER);

        // Form container
        VBox formContainer = new VBox(18);
        formContainer.setStyle("-fx-background-color: white; -fx-padding: 35; -fx-background-radius: 12; " +
                "-fx-effect: dropshadow(gaussian, rgba(49,105,78,0.15), 10, 0, 0, 2);");
        formContainer.setPrefWidth(550);
        formContainer.setMaxWidth(550);

        Text formTitle = new Text("New Reservation");
        formTitle.setFont(Font.font("Geist", FontWeight.BOLD, 28));
        formTitle.setStyle("-fx-fill: " + COLOR_DARK_GREEN + ";");

        // Guest Name
        Label nameLabel = new Label("Guest Name");
        nameLabel.setFont(Font.font("Geist", FontWeight.BOLD, 16));
        nameLabel.setStyle("-fx-text-fill: " + COLOR_DARK_GREEN + ";");
        TextField nameField = new TextField();
        nameField.setPromptText("👤 Enter guest name");
        nameField.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 16px; -fx-padding: 12; " +
                "-fx-background-radius: 8; -fx-border-color: " + COLOR_LIGHT_GREEN + "; " +
                "-fx-border-radius: 8; -fx-border-width: 2; -fx-background-color: white;");
        nameField.setOnMouseEntered(e -> nameField.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 16px; -fx-padding: 12; " +
                "-fx-background-radius: 8; -fx-border-color: " + COLOR_MEDIUM_GREEN + "; " +
                "-fx-border-radius: 8; -fx-border-width: 2; -fx-background-color: #F1F8E9;"));
        nameField.setOnMouseExited(e -> nameField.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 16px; -fx-padding: 12; " +
                "-fx-background-radius: 8; -fx-border-color: " + COLOR_LIGHT_GREEN + "; " +
                "-fx-border-radius: 8; -fx-border-width: 2; -fx-background-color: white;"));
        nameField.setPrefWidth(480);

        // Room Type
        Label roomTypeLabel = new Label("Room Type");
        roomTypeLabel.setFont(Font.font("Geist", FontWeight.BOLD, 16));
        roomTypeLabel.setStyle("-fx-text-fill: " + COLOR_DARK_GREEN + ";");
        ComboBox<String> roomTypeCombo = new ComboBox<>();
        roomTypeCombo.getItems().addAll("🛏️ Standard - $100/night", "✨ Deluxe - $150/night", "👑 Luxury - $250/night");
        roomTypeCombo.setPromptText("🏨 Select room type");
        roomTypeCombo.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 16px;");
        roomTypeCombo.setPrefWidth(480);

        // Check-in Date
        Label checkInLabel = new Label("Check-in Date");
        checkInLabel.setFont(Font.font("Geist", FontWeight.BOLD, 16));
        checkInLabel.setStyle("-fx-text-fill: " + COLOR_DARK_GREEN + ";");
        DatePicker checkInPicker = new DatePicker();
        checkInPicker.setPromptText("📅 Select check-in date");
        checkInPicker.setValue(LocalDate.now());
        checkInPicker.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 16px;");
        checkInPicker.setPrefWidth(480);

        // Check-out Date
        Label checkOutLabel = new Label("Check-out Date");
        checkOutLabel.setFont(Font.font("Geist", FontWeight.BOLD, 16));
        checkOutLabel.setStyle("-fx-text-fill: " + COLOR_DARK_GREEN + ";");
        DatePicker checkOutPicker = new DatePicker();
        checkOutPicker.setPromptText("📅 Select check-out date");
        checkOutPicker.setValue(LocalDate.now().plusDays(1));
        checkOutPicker.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 16px;");
        checkOutPicker.setPrefWidth(480);

        // Price preview
        Label priceLabel = new Label("💰 Total Price: $0.00");
        priceLabel.setFont(Font.font("Geist", FontWeight.BOLD, 20));
        priceLabel.setStyle("-fx-text-fill: " + COLOR_MEDIUM_GREEN + "; -fx-padding: 15; " +
                "-fx-background-color: #F1F8E9; -fx-background-radius: 8;");

        // Update price when dates or room type changes
        Runnable updatePrice = () -> {
            if (roomTypeCombo.getValue() != null && checkInPicker.getValue() != null && checkOutPicker.getValue() != null) {
                String roomTypeValue = roomTypeCombo.getValue().split(" - ")[0];
                // Remove emoji prefix
                String roomType = roomTypeValue.replaceAll("[^a-zA-Z\\s]", "").trim();
                double rate = getRoomRate(roomType);
                LocalDate checkIn = checkInPicker.getValue();
                LocalDate checkOut = checkOutPicker.getValue();
                long nights = java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
                if (nights > 0) {
                    double total = nights * rate;
                    priceLabel.setText(String.format("💰 Total Price: $%.2f (%d nights)", total, nights));
                }
            }
        };

        roomTypeCombo.setOnAction(e -> updatePrice.run());
        checkInPicker.setOnAction(e -> updatePrice.run());
        checkOutPicker.setOnAction(e -> updatePrice.run());

        // Buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10, 0, 0, 0));

        Button confirmBtn = new Button("Confirm Booking");
        confirmBtn.setStyle("-fx-background-color: " + COLOR_MEDIUM_GREEN + "; -fx-text-fill: white; " +
                "-fx-font-family: 'Geist'; -fx-font-size: 16px; -fx-font-weight: 600; " +
                "-fx-padding: 14 40; -fx-background-radius: 8;");
        confirmBtn.setOnMouseEntered(e -> confirmBtn.setStyle("-fx-background-color: " + COLOR_DARK_GREEN + "; " +
                "-fx-text-fill: white; -fx-font-family: 'Geist'; -fx-font-size: 16px; -fx-font-weight: 600; " +
                "-fx-padding: 14 40; -fx-background-radius: 8; -fx-cursor: hand;"));
        confirmBtn.setOnMouseExited(e -> confirmBtn.setStyle("-fx-background-color: " + COLOR_MEDIUM_GREEN + "; " +
                "-fx-text-fill: white; -fx-font-family: 'Geist'; -fx-font-size: 16px; -fx-font-weight: 600; " +
                "-fx-padding: 14 40; -fx-background-radius: 8;"));
        confirmBtn.setOnAction(e -> {
            if (processBooking(nameField.getText(), roomTypeCombo.getValue(),
                    checkInPicker.getValue(), checkOutPicker.getValue())) {
                bookingStage.close();
                primaryStage.setScene(createMainDashboard());
            }
        });

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: " + COLOR_DARK_GREEN + "; " +
                "-fx-font-family: 'Geist'; -fx-font-size: 16px; -fx-font-weight: 600; " +
                "-fx-padding: 14 40; -fx-background-radius: 8; -fx-border-color: " + COLOR_LIGHT_GREEN + "; " +
                "-fx-border-width: 1.5; -fx-border-radius: 8;");
        cancelBtn.setOnAction(e -> bookingStage.close());

        buttonBox.getChildren().addAll(confirmBtn, cancelBtn);

        formContainer.getChildren().addAll(
                formTitle,
                new Separator(),
                nameLabel, nameField,
                roomTypeLabel, roomTypeCombo,
                checkInLabel, checkInPicker,
                checkOutLabel, checkOutPicker,
                priceLabel,
                buttonBox
        );

        layout.getChildren().add(formContainer);

        scrollPane.setContent(layout);

        Scene scene = new Scene(scrollPane, 800, 900);
        bookingStage.setScene(scene);
        bookingStage.setMaximized(true);
        bookingStage.show();
    }

    private double getRoomRate(String roomType) {
        switch (roomType) {
            case "Standard": return 100.0;
            case "Deluxe": return 150.0;
            case "Luxury": return 250.0;
            default: return 0.0;
        }
    }

    private boolean processBooking(String guestName, String roomTypeStr, LocalDate checkIn, LocalDate checkOut) {
        try {
            if (guestName == null || guestName.trim().isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Error", "Guest name cannot be empty.");
                return false;
            }

            if (roomTypeStr == null) {
                showAlert(Alert.AlertType.ERROR, "Error", "Please select a room type.");
                return false;
            }

            if (checkIn == null || checkOut == null) {
                showAlert(Alert.AlertType.ERROR, "Error", "Please select check-in and check-out dates.");
                return false;
            }

            if (!checkOut.isAfter(checkIn)) {
                showAlert(Alert.AlertType.ERROR, "Error", "Check-out date must be after check-in date.");
                return false;
            }

            if (checkIn.isBefore(LocalDate.now())) {
                showAlert(Alert.AlertType.ERROR, "Error", "Check-in date cannot be in the past.");
                return false;
            }

            String roomTypeValue = roomTypeStr.split(" - ")[0];
            // Remove emoji prefix
            String roomType = roomTypeValue.replaceAll("[^a-zA-Z\\s]", "").trim();
            Room availableRoom = findAvailableRoom(roomType);

            if (availableRoom == null) {
                showAlert(Alert.AlertType.ERROR, "Error", "No " + roomType + " rooms available.");
                return false;
            }

            long nights = java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
            Booking newBooking = new Booking(
                    nextBookingID++,
                    guestName,
                    roomType,
                    checkIn.toString(),
                    checkOut.toString(),
                    availableRoom.getRoomNumber()
            );

            double totalCost = newBooking.calculateTotalCost((int) nights, availableRoom.getPricePerNight());
            bookings.add(newBooking);
            availableRoom.setAvailable(false);

            saveData();

            showAlert(Alert.AlertType.INFORMATION, "Reservation Confirmed",
                    String.format("✨ Welcome to Hotel del Luna! ✨\n\n" +
                            "Your reservation has been confirmed.\n\n" +
                            "═══════════════════════════════\n" +
                            "Confirmation #: %d\n" +
                            "Guest Name: %s\n" +
                            "Room Number: %d (%s Suite)\n" +
                            "Total Amount: $%.2f\n" +
                            "═══════════════════════════════\n\n" +
                            "Thank you for choosing Hotel del Luna.\n" +
                            "We look forward to hosting you!",
                            newBooking.getBookingID(), guestName, availableRoom.getRoomNumber(), roomType, totalCost));

            return true;

        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "An error occurred: " + e.getMessage());
            return false;
        }
    }

    private Room findAvailableRoom(String roomType) {
        for (Room room : rooms) {
            if (room.getRoomType().equalsIgnoreCase(roomType) && room.isAvailable()) {
                return room;
            }
        }
        return null;
    }

    private void showRoomAvailability() {
        Stage availStage = new Stage();
        availStage.setTitle("Room Availability");

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: " + COLOR_BACKGROUND + ";");

        Text title = new Text("Room Availability");
        title.setFont(Font.font("Geist", FontWeight.BOLD, 28));
        title.setStyle("-fx-fill: " + COLOR_DARK_GREEN + ";");

        TableView<Room> table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-font-family: 'Geist';");

        TableColumn<Room, Integer> roomNumCol = new TableColumn<>("Room Number");
        roomNumCol.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        roomNumCol.setPrefWidth(200);
        roomNumCol.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 14px;");

        TableColumn<Room, String> typeCol = new TableColumn<>("Room Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        typeCol.setPrefWidth(200);
        typeCol.setStyle("-fx-font-size: 14px;");

        TableColumn<Room, Double> priceCol = new TableColumn<>("Price/Night");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("pricePerNight"));
        priceCol.setPrefWidth(200);
        priceCol.setCellFactory(column -> new TableCell<Room, Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(String.format("$%.2f", item));
                }
            }
        });

        TableColumn<Room, Boolean> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("available"));
        statusCol.setPrefWidth(200);
        statusCol.setCellFactory(column -> new TableCell<Room, Boolean>() {
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item ? "✅ Available" : "🔴 Occupied");
                    setStyle(item ?
                            "-fx-text-fill: " + COLOR_AVAILABLE + "; -fx-font-weight: bold; -fx-background-color: #E8F5E9; -fx-padding: 8; -fx-background-radius: 5;" :
                            "-fx-text-fill: " + COLOR_OCCUPIED + "; -fx-font-weight: bold; -fx-background-color: #FFEBEE; -fx-padding: 8; -fx-background-radius: 5;");
                }
            }
        });

        table.getColumns().addAll(roomNumCol, typeCol, priceCol, statusCol);

        ObservableList<Room> roomData = FXCollections.observableArrayList(rooms);
        table.setItems(roomData);

        Button closeBtn = new Button("Close");
        closeBtn.setStyle("-fx-background-color: " + COLOR_MEDIUM_GREEN + "; -fx-text-fill: white; " +
                "-fx-font-family: 'Geist'; -fx-font-size: 14px; -fx-font-weight: 600; " +
                "-fx-padding: 10 30; -fx-background-radius: 8;");
        closeBtn.setOnAction(e -> availStage.close());

        HBox buttonBox = new HBox(closeBtn);
        buttonBox.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(title, table, buttonBox);

        Scene scene = new Scene(layout, 900, 700);
        availStage.setScene(scene);
        availStage.setMaximized(true);
        availStage.show();
    }

    private void showAllBookings() {
        Stage bookingsStage = new Stage();
        bookingsStage.setTitle("All Bookings");

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: " + COLOR_BACKGROUND + ";");

        Text title = new Text("All Bookings");
        title.setFont(Font.font("Geist", FontWeight.BOLD, 28));
        title.setStyle("-fx-fill: " + COLOR_DARK_GREEN + ";");

        if (bookings.isEmpty()) {
            Label noBookings = new Label("No bookings found.");
            noBookings.setFont(Font.font("Geist", 16));
            noBookings.setStyle("-fx-text-fill: " + COLOR_DARK_GREEN + ";");
            layout.getChildren().add(noBookings);
        } else {
            TableView<Booking> table = new TableView<>();
            table.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-font-family: 'Geist';");

            TableColumn<Booking, Integer> idCol = new TableColumn<>("ID");
            idCol.setCellValueFactory(new PropertyValueFactory<>("bookingID"));
            idCol.setPrefWidth(80);
            idCol.setStyle("-fx-font-size: 14px;");

            TableColumn<Booking, String> guestCol = new TableColumn<>("Guest Name");
            guestCol.setCellValueFactory(new PropertyValueFactory<>("guestName"));
            guestCol.setPrefWidth(180);
            guestCol.setStyle("-fx-font-size: 14px;");

            TableColumn<Booking, Integer> roomCol = new TableColumn<>("Room");
            roomCol.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
            roomCol.setPrefWidth(100);
            roomCol.setStyle("-fx-font-size: 14px;");

            TableColumn<Booking, String> typeCol = new TableColumn<>("Type");
            typeCol.setCellValueFactory(new PropertyValueFactory<>("roomType"));
            typeCol.setPrefWidth(130);
            typeCol.setStyle("-fx-font-size: 14px;");

            TableColumn<Booking, String> checkInCol = new TableColumn<>("Check-in");
            checkInCol.setCellValueFactory(new PropertyValueFactory<>("checkInDate"));
            checkInCol.setPrefWidth(150);
            checkInCol.setStyle("-fx-font-size: 14px;");

            TableColumn<Booking, String> checkOutCol = new TableColumn<>("Check-out");
            checkOutCol.setCellValueFactory(new PropertyValueFactory<>("checkOutDate"));
            checkOutCol.setPrefWidth(150);
            checkOutCol.setStyle("-fx-font-size: 14px;");

            TableColumn<Booking, Double> priceCol = new TableColumn<>("Total Price");
            priceCol.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
            priceCol.setPrefWidth(150);
            priceCol.setCellFactory(column -> new TableCell<Booking, Double>() {
                @Override
                protected void updateItem(Double item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(String.format("$%.2f", item));
                        setStyle("-fx-text-fill: " + COLOR_MEDIUM_GREEN + "; -fx-font-weight: bold;");
                    }
                }
            });

            table.getColumns().addAll(idCol, guestCol, roomCol, typeCol, checkInCol, checkOutCol, priceCol);

            ObservableList<Booking> bookingData = FXCollections.observableArrayList(bookings);
            table.setItems(bookingData);

            layout.getChildren().add(table);
        }

        Button closeBtn = new Button("Close");
        closeBtn.setStyle("-fx-background-color: " + COLOR_MEDIUM_GREEN + "; -fx-text-fill: white; " +
                "-fx-font-family: 'Geist'; -fx-font-size: 14px; -fx-font-weight: 600; " +
                "-fx-padding: 10 30; -fx-background-radius: 8;");
        closeBtn.setOnAction(e -> bookingsStage.close());

        HBox buttonBox = new HBox(closeBtn);
        buttonBox.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(title, buttonBox);

        Scene scene = new Scene(layout, 1100, 700);
        bookingsStage.setScene(scene);
        bookingsStage.setMaximized(true);
        bookingsStage.show();
    }

    private void showSearchForm() {
        Stage searchStage = new Stage();
        searchStage.setTitle("Search Booking");

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: " + COLOR_BACKGROUND + ";");

        Text title = new Text("Search Booking");
        title.setFont(Font.font("Geist", FontWeight.BOLD, 28));
        title.setStyle("-fx-fill: " + COLOR_DARK_GREEN + ";");

        VBox formContainer = new VBox(15);
        formContainer.setStyle("-fx-background-color: white; -fx-padding: 30; -fx-background-radius: 12;");

        RadioButton searchByName = new RadioButton("Search by Guest Name");
        RadioButton searchByRoom = new RadioButton("Search by Room Number");
        searchByName.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 14px; -fx-text-fill: " + COLOR_DARK_GREEN + ";");
        searchByRoom.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 14px; -fx-text-fill: " + COLOR_DARK_GREEN + ";");
        ToggleGroup searchGroup = new ToggleGroup();
        searchByName.setToggleGroup(searchGroup);
        searchByRoom.setToggleGroup(searchGroup);
        searchByName.setSelected(true);

        TextField searchField = new TextField();
        searchField.setPromptText("Enter search term");
        searchField.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 14px; -fx-padding: 10;");

        TextArea resultsArea = new TextArea();
        resultsArea.setEditable(false);
        resultsArea.setPrefHeight(300);
        resultsArea.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 14px;");

        Button searchBtn = new Button("Search");
        searchBtn.setStyle("-fx-background-color: " + COLOR_MEDIUM_GREEN + "; -fx-text-fill: white; " +
                "-fx-font-family: 'Geist'; -fx-font-size: 14px; -fx-font-weight: 600; " +
                "-fx-padding: 10 30; -fx-background-radius: 8;");
        searchBtn.setOnAction(e -> {
            resultsArea.clear();
            if (searchByName.isSelected()) {
                searchByGuestName(searchField.getText(), resultsArea);
            } else {
                searchByRoomNumber(searchField.getText(), resultsArea);
            }
        });

        Button closeBtn = new Button("Close");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: " + COLOR_DARK_GREEN + "; " +
                "-fx-font-family: 'Geist'; -fx-font-size: 14px; -fx-font-weight: 600; " +
                "-fx-padding: 10 30; -fx-background-radius: 8; -fx-border-color: " + COLOR_LIGHT_GREEN + "; " +
                "-fx-border-width: 1.5; -fx-border-radius: 8;");
        closeBtn.setOnAction(e -> searchStage.close());

        HBox buttonBox = new HBox(15, searchBtn, closeBtn);
        buttonBox.setAlignment(Pos.CENTER);

        formContainer.getChildren().addAll(
                searchByName, searchByRoom,
                searchField,
                buttonBox,
                new Separator(),
                new Label("Results:"),
                resultsArea
        );

        layout.getChildren().addAll(title, formContainer);

        Scene scene = new Scene(layout, 750, 700);
        searchStage.setScene(scene);
        searchStage.setMaximized(true);
        searchStage.show();
    }

    private void searchByGuestName(String guestName, TextArea resultsArea) {
        if (guestName.trim().isEmpty()) {
            resultsArea.setText("Please enter a guest name.");
            return;
        }

        StringBuilder results = new StringBuilder();
        boolean found = false;

        for (Booking booking : bookings) {
            if (booking.getGuestName().toLowerCase().contains(guestName.toLowerCase())) {
                results.append(booking.toString()).append("\n\n");
                found = true;
            }
        }

        if (!found) {
            resultsArea.setText("No bookings found for guest: " + guestName);
        } else {
            resultsArea.setText(results.toString());
        }
    }

    private void searchByRoomNumber(String roomNumStr, TextArea resultsArea) {
        try {
            int roomNumber = Integer.parseInt(roomNumStr.trim());
            StringBuilder results = new StringBuilder();
            boolean found = false;

            for (Booking booking : bookings) {
                if (booking.getRoomNumber() == roomNumber) {
                    results.append(booking.toString()).append("\n\n");
                    found = true;
                }
            }

            if (!found) {
                resultsArea.setText("No bookings found for room number: " + roomNumber);
            } else {
                resultsArea.setText(results.toString());
            }

        } catch (NumberFormatException e) {
            resultsArea.setText("Error: Please enter a valid room number.");
        }
    }

    private void showCancelForm() {
        Stage cancelStage = new Stage();
        cancelStage.setTitle("Cancel Reservation");

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: " + COLOR_BACKGROUND + ";");

        VBox formContainer = new VBox(15);
        formContainer.setStyle("-fx-background-color: white; -fx-padding: 30; -fx-background-radius: 12;");

        Text title = new Text("Cancel Reservation");
        title.setFont(Font.font("Geist", FontWeight.BOLD, 28));
        title.setStyle("-fx-fill: " + COLOR_DARK_GREEN + ";");

        Label idLabel = new Label("Enter Booking ID:");
        idLabel.setFont(Font.font("Geist", FontWeight.BOLD, 16));
        idLabel.setStyle("-fx-text-fill: " + COLOR_DARK_GREEN + ";");

        TextField idField = new TextField();
        idField.setPromptText("Booking ID");
        idField.setStyle("-fx-font-family: 'Geist'; -fx-font-size: 16px; -fx-padding: 12;");

        Button cancelBookingBtn = new Button("Cancel Booking");
        cancelBookingBtn.setStyle("-fx-background-color: " + COLOR_DARK_GREEN + "; -fx-text-fill: white; " +
                "-fx-font-family: 'Geist'; -fx-font-size: 14px; -fx-font-weight: 600; " +
                "-fx-padding: 10 30; -fx-background-radius: 8;");
        cancelBookingBtn.setOnAction(e -> {
            if (processCancellation(idField.getText())) {
                cancelStage.close();
                primaryStage.setScene(createMainDashboard());
            }
        });

        Button closeBtn = new Button("Close");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: " + COLOR_DARK_GREEN + "; " +
                "-fx-font-family: 'Geist'; -fx-font-size: 14px; -fx-font-weight: 600; " +
                "-fx-padding: 10 30; -fx-background-radius: 8; -fx-border-color: " + COLOR_LIGHT_GREEN + "; " +
                "-fx-border-width: 1.5; -fx-border-radius: 8;");
        closeBtn.setOnAction(e -> cancelStage.close());

        HBox buttonBox = new HBox(15, cancelBookingBtn, closeBtn);
        buttonBox.setAlignment(Pos.CENTER);

        formContainer.getChildren().addAll(title, new Separator(), idLabel, idField, buttonBox);
        layout.getChildren().add(formContainer);

        Scene scene = new Scene(layout, 600, 450);
        cancelStage.setScene(scene);
        cancelStage.setMaximized(true);
        cancelStage.show();
    }

    private boolean processCancellation(String bookingIDStr) {
        try {
            int bookingID = Integer.parseInt(bookingIDStr.trim());

            Booking bookingToCancel = null;
            for (Booking booking : bookings) {
                if (booking.getBookingID() == bookingID) {
                    bookingToCancel = booking;
                    break;
                }
            }

            if (bookingToCancel == null) {
                showAlert(Alert.AlertType.ERROR, "Error", "Booking ID " + bookingID + " not found.");
                return false;
            }

            Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmAlert.setTitle("Hotel del Luna - Confirm Cancellation");
            confirmAlert.setHeaderText("Reservation Cancellation Request");
            confirmAlert.setContentText(String.format(
                    "Confirmation #: %d\n" +
                    "Guest Name: %s\n" +
                    "Room Number: %d\n\n" +
                    "Are you sure you want to cancel this reservation?\n" +
                    "This action cannot be undone.",
                    bookingID, bookingToCancel.getGuestName(), bookingToCancel.getRoomNumber()));

            Optional<ButtonType> result = confirmAlert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                for (Room room : rooms) {
                    if (room.getRoomNumber() == bookingToCancel.getRoomNumber()) {
                        room.setAvailable(true);
                        break;
                    }
                }

                bookings.remove(bookingToCancel);
                saveData();

                showAlert(Alert.AlertType.INFORMATION, "Cancellation Complete",
                        String.format("Your reservation (#%d) has been cancelled.\n\n" +
                                "We're sorry to see you go!\n" +
                                "Hotel del Luna looks forward to welcoming you in the future.",
                                bookingID));
                return true;
            }

            return false;

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Invalid booking ID. Please enter a number.");
            return false;
        }
    }

    private void handleExit() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Exit");
        alert.setHeaderText("Save and Exit");
        alert.setContentText("Do you want to save all changes and exit?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            saveData();
            primaryStage.close();
        }
    }

    private void saveData() {
        FileHandler.saveBookings(bookings, bookingsFile);
        FileHandler.saveRooms(rooms, roomsFile);
    }

    private void showAlert(Alert.AlertType alertType, String title, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
