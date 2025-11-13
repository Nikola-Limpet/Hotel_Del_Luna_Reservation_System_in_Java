# Hotel Reservation System

A modern, full-featured hotel reservation management system built with Java and JavaFX, featuring a beautiful graphical user interface with the Geist font family.

## Features

- **Modern JavaFX GUI**: Beautiful interface with professional green color palette
- **Geist Typography**: Using the Geist variable font for clean, modern text rendering
- **Room Management**: Manage multiple room types (Standard, Deluxe, Luxury)
- **Booking System**: Create, view, search, and cancel reservations with ease
- **Real-time Availability**: Track room availability dynamically
- **Data Persistence**: Automatic save/load functionality with file-based storage
- **Input Validation**: Comprehensive validation for dates, guest information, and booking data
- **Search Functionality**: Find bookings by guest name or room number
- **Professional Design**: Clean, modern interface with custom green color palette

## Screenshots

### Main Dashboard
The dashboard provides an overview of hotel statistics and quick access to all features with a beautiful green theme.

### Booking Form
Easy-to-use form with date pickers, dropdown menus, and real-time price calculation - properly sized at 650x750 pixels.

## Tech Stack

- **Language**: Java 11+
- **GUI Framework**: JavaFX 21
- **Typography**: Geist Variable Font
- **Architecture**: Object-Oriented Design with MVC pattern
- **Data Storage**: File-based (CSV format)

## Color Palette

The application features a professional nature-inspired green color scheme:
- **Primary**: `#658c58` (Medium Green) - Header, primary buttons
- **Secondary**: `#bbc863` (Light Green) - Accents, borders
- **Accent**: `#f0e491` (Cream) - Highlights, subtitle text
- **Dark**: `#31694e` (Dark Green) - Text, dark elements
- **Background**: `#f5f5f0` (Light Cream) - Page background

## Prerequisites

- **Java Development Kit (JDK)**: Version 11 or higher
- **JavaFX SDK**: Version 21 or higher
- **Geist Font**: Included in the `Geist/` directory

## Quick Start

### Setup JavaFX

1. **Download JavaFX SDK**

   Visit [Gluon JavaFX Downloads](https://gluonhq.com/products/javafx/) and download JavaFX SDK 21 for your platform.

2. **Extract JavaFX**

   ```bash
   # Linux/Mac
   unzip openjfx-*-sdk.zip
   mv javafx-sdk-21* ~/javafx-sdk-21

   # Or extract to your preferred location
   ```

### Run the Application

```bash
# Using the provided script (recommended)
./run-gui.sh

# Or manually
javac --module-path /path/to/javafx-sdk-21/lib --add-modules javafx.controls *.java
java --module-path /path/to/javafx-sdk-21/lib --add-modules javafx.controls HotelReservationGUI
```

For detailed setup instructions, see [JavaFX Setup Guide](docs/JAVAFX_SETUP.md).

## Project Structure

```
hotel-reservation-system/
├── HotelReservationGUI.java       # Main application (JavaFX)
├── Room.java                      # Room entity
├── Booking.java                   # Booking entity
├── FileHandler.java               # File I/O operations
├── ValidationHelper.java          # Input validation
├── Geist/                         # Geist font family
│   ├── Geist-VariableFont_wght.ttf
│   └── OFL.txt
├── docs/                          # Documentation
│   ├── uml.md                     # UML class diagram
│   ├── flowchart.md               # System flowcharts
│   ├── JAVAFX_SETUP.md           # Detailed JavaFX setup
│   └── GUI_FEATURES.md           # GUI features documentation
├── run-gui.sh                     # Application launcher script
├── .gitignore                     # Git ignore rules
├── LICENSE                        # MIT License
├── IMPROVEMENTS.md                # Change log
└── README.md                      # This file
```

## Usage

### Main Dashboard

The dashboard provides:
- **Real-time statistics**: Available rooms, occupied rooms, total bookings
- **Quick access buttons**: All features accessible from the main screen
- **Professional design**: Green-themed interface with hover effects

### Features

1. **Book a Room**
   - Visual date pickers for easy date selection
   - Dropdown menu for room type selection
   - Real-time price calculation as you select dates
   - Form validation with helpful error messages
   - Properly sized form (650x750 pixels)

2. **Room Availability**
   - Table view with color-coded status
   - Shows all rooms with availability status
   - Green for available, darker green for occupied

3. **View Bookings**
   - Comprehensive table of all reservations
   - Shows booking ID, guest, room details, dates, and prices

4. **Search Booking**
   - Search by guest name or room number
   - Interactive search with live results

5. **Cancel Reservation**
   - Cancel bookings by ID
   - Confirmation dialog before cancellation
   - Automatic room availability update

6. **Save & Exit**
   - Automatic data persistence
   - Confirmation before exit

## Room Types & Pricing

| Room Type | Price per Night | Rooms Available |
|-----------|----------------|----------------|
| Standard  | $100           | 3 rooms (101-103) |
| Deluxe    | $150           | 3 rooms (201-203) |
| Luxury    | $250           | 3 rooms (301-303) |

## Data Management

The system automatically manages data persistence:

- **bookings.txt**: Stores all booking information
- **rooms.txt**: Tracks room availability status
- Data is saved automatically on exit
- Data is loaded automatically on startup

### File Formats

**bookings.txt**:
```
bookingID,guestName,roomType,checkInDate,checkOutDate,roomNumber,totalPrice
```

**rooms.txt**:
```
roomNumber,roomType,pricePerNight,isAvailable
```

## Development

### Building from Source

```bash
# Clone the repository
git clone https://github.com/yourusername/hotel-reservation-system.git
cd hotel-reservation-system

# Compile with JavaFX
javac --module-path /path/to/javafx-sdk-21/lib --add-modules javafx.controls *.java

# Run the application
./run-gui.sh
```

## Typography

This project uses the **Geist** font family, a modern variable font designed for excellent readability. The font is included in the `Geist/` directory and is automatically loaded by the application.

- **Font**: Geist Variable Font
- **License**: SIL Open Font License (OFL)
- **Features**: Variable weight, excellent screen rendering

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request. For major changes:

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- Built as a Java learning project demonstrating OOP principles
- JavaFX for modern GUI capabilities
- Geist font by Vercel for beautiful typography
- Color palette inspired by nature-themed designs

## Support

For issues, questions, or contributions:

- **Issues**: [GitHub Issues](https://github.com/yourusername/hotel-reservation-system/issues)
- **Documentation**: See the [docs](docs/) folder
- **JavaFX Setup**: See [JAVAFX_SETUP.md](docs/JAVAFX_SETUP.md)

## Roadmap

Future enhancements planned:

- [ ] User authentication system
- [ ] Multi-hotel support
- [ ] Payment processing integration
- [ ] Email confirmation system
- [ ] Booking history and analytics
- [ ] Room images and virtual tours
- [ ] Mobile app version
- [ ] PDF receipt generation

---

**Note**: This is an educational project demonstrating Java programming concepts including OOP, file I/O, exception handling, and modern GUI development with JavaFX.
# Hotel_Del_Luna_Reservation_System_in_Java
