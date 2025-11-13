# JavaFX Hotel Reservation System - Setup Guide

## What You Need

1. **JDK 11 or higher** (JavaFX is included in some distributions)
2. **JavaFX SDK** (if not included with your JDK)

## How to Check Your Java Version

```bash
java -version
```

## Setting Up JavaFX

### Option 1: Using OpenJDK with JavaFX Module

If you're using OpenJDK 11+, you'll need to download JavaFX separately:

1. **Download JavaFX SDK**
   - Go to: https://gluonhq.com/products/javafx/
   - Download the appropriate version for your OS (Linux, Windows, Mac)
   - Extract it to a location (e.g., `/home/yuujin/javafx-sdk-21`)

### Option 2: Using a JDK with Built-in JavaFX

- Oracle JDK 8 includes JavaFX (but it's old)
- Some distributions like Liberica JDK include JavaFX

## How to Compile and Run

### Method 1: Command Line (Recommended for Learning)

```bash
# Navigate to your project directory
cd /home/yuujin/school/java

# Compile all files (replace PATH_TO_FX with your JavaFX lib path)
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls *.java

# Run the JavaFX application
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls HotelReservationGUI
```

**Example for Linux:**
```bash
# If you extracted JavaFX to /home/yuujin/javafx-sdk-21
javac --module-path /home/yuujin/javafx-sdk-21/lib --add-modules javafx.controls *.java
java --module-path /home/yuujin/javafx-sdk-21/lib --add-modules javafx.controls HotelReservationGUI
```

### Method 2: Using IDE (IntelliJ IDEA)

1. **Open IntelliJ IDEA**
2. **Create New Project** or **Open** existing folder
3. **Add JavaFX Library:**
   - Go to `File` → `Project Structure` → `Libraries`
   - Click `+` → `Java`
   - Navigate to `javafx-sdk/lib` folder
   - Select all JAR files and click OK

4. **Configure VM Options:**
   - Go to `Run` → `Edit Configurations`
   - Add to VM options:
     ```
     --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls
     ```

5. **Run** `HotelReservationGUI.java`

### Method 3: Using Eclipse

1. **Open Eclipse**
2. **Import Project** or create new Java project
3. **Add JavaFX Library:**
   - Right-click project → `Build Path` → `Configure Build Path`
   - Click `Add External JARs`
   - Navigate to `javafx-sdk/lib`
   - Select all JAR files

4. **Configure Run Configuration:**
   - Right-click `HotelReservationGUI.java` → `Run As` → `Run Configurations`
   - Go to `Arguments` tab
   - Add to VM arguments:
     ```
     --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls
     ```

5. **Run** the application

### Method 4: Using VS Code

1. **Install Extensions:**
   - Extension Pack for Java
   - JavaFX Support

2. **Create `launch.json`:**
   ```json
   {
     "version": "0.2.0",
     "configurations": [
       {
         "type": "java",
         "name": "HotelReservationGUI",
         "request": "launch",
         "mainClass": "HotelReservationGUI",
         "vmArgs": "--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls"
       }
     ]
   }
   ```

3. **Run** the application

## Quick Install Script for Linux (Ubuntu/Debian)

```bash
# Install OpenJDK
sudo apt update
sudo apt install openjdk-17-jdk

# Download and setup JavaFX
cd ~
wget https://download2.gluonhq.com/openjfx/21.0.1/openjfx-21.0.1_linux-x64_bin-sdk.zip
unzip openjfx-21.0.1_linux-x64_bin-sdk.zip
mv javafx-sdk-21.0.1 javafx-sdk-21

# Add to your .bashrc for easy access
echo 'export PATH_TO_FX=~/javafx-sdk-21/lib' >> ~/.bashrc
source ~/.bashrc

# Now compile and run
cd /home/yuujin/school/java
javac --module-path $PATH_TO_FX --add-modules javafx.controls *.java
java --module-path $PATH_TO_FX --add-modules javafx.controls HotelReservationGUI
```

## Features of the JavaFX Application

### 1. **Beautiful Dashboard**
   - Statistics panel showing available/occupied rooms
   - Total bookings count
   - Gradient header design
   - Interactive buttons with hover effects

### 2. **Book a Room**
   - Guest name input
   - Dropdown menu for room types
   - DatePicker for check-in/check-out dates
   - Real-time price calculation
   - Form validation

### 3. **View Room Availability**
   - Table view of all rooms
   - Color-coded status (green = available, red = occupied)
   - Shows room number, type, price, and status

### 4. **View All Bookings**
   - Comprehensive table of all reservations
   - Shows booking ID, guest name, room details, dates, and total price

### 5. **Search Functionality**
   - Search by guest name
   - Search by room number
   - Displays results in formatted text area

### 6. **Cancel Reservation**
   - Cancel by booking ID
   - Confirmation dialog before cancellation
   - Automatic room availability update

### 7. **Data Persistence**
   - Automatic save on exit
   - Loads previous bookings and room status on startup

## Troubleshooting

### Error: "javafx.application.Application not found"
- JavaFX is not in your classpath
- Make sure you've added `--module-path` and `--add-modules` flags

### Error: "Graphics Device initialization failed"
- You might be in a headless environment
- Try running with `export DISPLAY=:0` on Linux

### Error: "Module javafx.controls not found"
- Check your JavaFX SDK path
- Make sure the path in `--module-path` is correct

### Black/White screen on startup
- Update your graphics drivers
- Try running with `java -Dprism.order=sw ...` (software rendering)

## Comparison: Console vs GUI

| Feature | Console Version | JavaFX GUI Version |
|---------|----------------|-------------------|
| Interface | Text-based menu | Beautiful graphical interface |
| Date Input | Manual typing (yyyy-MM-dd) | DatePicker with calendar |
| Room Selection | Number selection | Dropdown menu |
| Viewing Data | Text output | Color-coded tables |
| User Experience | Basic | Modern & intuitive |
| Visual Appeal | ⭐ | ⭐⭐⭐⭐⭐ |

## Next Steps

1. **Customize Colors**: Modify the style strings in the code to change colors
2. **Add Images**: You can add hotel/room images to make it even more beautiful
3. **Add Charts**: JavaFX supports charts - you could add booking statistics
4. **Add Animations**: JavaFX supports transitions and animations

## File Structure

```
java/
├── HotelReservationSystem.java  (Console version)
├── HotelReservationGUI.java     (JavaFX version)
├── Room.java
├── Booking.java
├── ValidationHelper.java
├── FileHandler.java
├── bookings.txt                 (Auto-generated)
├── rooms.txt                    (Auto-generated)
└── README.md
```

Both versions use the same backend classes (Room, Booking, FileHandler, ValidationHelper), so you can switch between console and GUI versions while maintaining the same data!
