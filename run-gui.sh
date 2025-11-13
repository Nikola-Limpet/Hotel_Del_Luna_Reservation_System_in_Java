#!/bin/bash

# Hotel Reservation System - JavaFX Launcher Script

echo "=================================="
echo "Hotel Reservation System - JavaFX"
echo "=================================="
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Error: Java is not installed!"
    echo "Please install Java 11 or higher."
    echo ""
    echo "On Ubuntu/Debian:"
    echo "  sudo apt update && sudo apt install openjdk-17-jdk"
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
echo "✓ Java version: $(java -version 2>&1 | head -n 1)"

# Common JavaFX locations
POSSIBLE_PATHS=(
    "$HOME/javafx-sdk-21/lib"
    "$HOME/javafx-sdk-21.0.1/lib"
    "$HOME/javafx-sdk/lib"
    "/usr/share/openjfx/lib"
    "/usr/lib/jvm/javafx-sdk/lib"
    "$PATH_TO_FX"
)

# Try to find JavaFX
PATH_TO_FX=""
for path in "${POSSIBLE_PATHS[@]}"; do
    if [ -d "$path" ] && [ -f "$path/javafx.controls.jar" ]; then
        PATH_TO_FX="$path"
        echo "✓ Found JavaFX at: $path"
        break
    fi
done

# If JavaFX not found, provide instructions
if [ -z "$PATH_TO_FX" ]; then
    echo ""
    echo "❌ JavaFX SDK not found!"
    echo ""
    echo "Please download JavaFX SDK:"
    echo "  1. Go to: https://gluonhq.com/products/javafx/"
    echo "  2. Download JavaFX SDK for your OS"
    echo "  3. Extract to your home directory"
    echo ""
    echo "Quick install (Linux):"
    echo "  cd ~"
    echo "  wget https://download2.gluonhq.com/openjfx/21.0.1/openjfx-21.0.1_linux-x64_bin-sdk.zip"
    echo "  unzip openjfx-21.0.1_linux-x64_bin-sdk.zip"
    echo "  mv javafx-sdk-21.0.1 javafx-sdk-21"
    echo ""
    echo "Then run this script again."
    exit 1
fi

echo ""
echo "Compiling Java files..."
javac --module-path "$PATH_TO_FX" --add-modules javafx.controls *.java

if [ $? -ne 0 ]; then
    echo ""
    echo "❌ Compilation failed!"
    echo "Please check the error messages above."
    exit 1
fi

echo "✓ Compilation successful!"
echo ""
echo "Launching Hotel Reservation System GUI..."
echo ""

java --module-path "$PATH_TO_FX" --add-modules javafx.controls HotelReservationGUI

echo ""
echo "Application closed. Thank you!"
