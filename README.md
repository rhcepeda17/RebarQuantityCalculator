# Rebar Quantity Calculator

A comprehensive Android application for calculating various rebar quantities and specifications used in civil engineering and construction projects. Features a **beautiful, modern Material Design interface** with **custom icons** for each calculator section.

## ✨ Features

The app provides seven main calculation modules, each with its own **distinctive icon and color scheme**:

### 🔵 1. Longitudinal Calculations
- **Purpose**: Calculate the number of longitudinal reinforcement bars needed
- **Inputs**: Area (mm²) and Diameter (mm)
- **Output**: Number of bars in format "XT" where X is the quantity and T represents the diameter
- **Icon**: Star pattern representing longitudinal reinforcement

### 🟠 2. Shear Calculations
- **Purpose**: Calculate shear reinforcement spacing
- **Inputs**: Area (mm²), Diameter (mm), and Leg (mm)
- **Output**: Spacing in format "XL-TY/Z" where X is leg, Y is diameter, and Z is spacing
- **Icon**: Double star pattern representing shear reinforcement

### 🟢 3. Unit Weight Calculations
- **Purpose**: Calculate the unit weight of reinforcement bars
- **Inputs**: Diameter (mm)
- **Output**: Unit weight in kg/m
- **Icon**: Concentric circles representing weight distribution

### 🟣 4. Combined Shear Calculations
- **Purpose**: Calculate combined shear reinforcement for complex scenarios
- **Inputs**: Multiple spacing, diameter, and leg values
- **Output**: Combined shear reinforcement specification
- **Icon**: Triple star pattern representing combined calculations

### 🟢 5. Rebar Area Calculations
- **Purpose**: Calculate total rebar area based on diameter and quantity
- **Inputs**: Diameter (mm) and Quantity
- **Output**: Total area in mm²
- **Icon**: Table/grid representing area calculations

### 🔵 6. Area Per Length Calculations
- **Purpose**: Calculate rebar area per unit length
- **Inputs**: Total Area (mm²) and Length (m)
- **Output**: Area per length in mm²/m
- **Icon**: Multiple star pattern representing length distribution

### 🟠 7. Wall Spacing Calculations
- **Purpose**: Calculate reinforcement spacing for walls
- **Inputs**: Diameter (mm) and Area (mm²)
- **Output**: Spacing in mm
- **Icon**: Horizontal lines representing wall structure

## 🎨 UI Design Features

- **Card-based Layout**: Each calculator section is displayed in an elegant card with rounded corners and shadows
- **Color-coded Sections**: Each calculator type has its own distinctive color theme
- **Custom Icons**: Unique, meaningful icons for each calculation type
- **Gradient Header**: Beautiful gradient header with app icon and title
- **Modern Typography**: Clean, readable fonts with proper hierarchy
- **Responsive Design**: Optimized for all screen sizes with proper spacing
- **Material Design**: Follows Google's Material Design guidelines

## 🛠️ Technical Details

- **Language**: Kotlin
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 36 (Android 14)
- **Architecture**: Single Activity with real-time calculations
- **UI**: Material Design components with custom drawables and vector icons
- **Dependencies**: AndroidX Core KTX, AppCompat, Material Design Components

## 📱 How to Use

1. **Launch the app** - The main screen displays all calculation sections in beautiful cards
2. **Navigate sections** - Each calculator has its own card with a distinctive icon and color
3. **Enter values** - Input the required parameters in the styled input fields
4. **View results** - Results are calculated and displayed in real-time as you type
5. **Scroll through sections** - Use the smooth, scrollable interface to access all calculation types

## 🚀 Installation

1. Clone or download the project
2. Open in Android Studio
3. Sync Gradle files
4. Build and run on an Android device or emulator

## 📦 Dependencies

- AndroidX Core KTX
- AndroidX AppCompat
- Material Design Components (includes CardView)
- Kotlin Standard Library

## 🎯 Screenshots

The app features:
- **Beautiful gradient header** with calculator icon
- **Card-based layout** for each calculator section
- **Custom icons** representing each calculation type
- **Color-coded sections** for easy identification
- **Modern input fields** with rounded corners
- **Highlighted result displays** with proper styling

## 📄 License

This project is open source and available under the MIT License.

## 🤝 Contributing

Feel free to submit issues, feature requests, or pull requests to improve the application.

## 💬 Support

For technical support or questions, please open an issue in the project repository.

---

**Built with ❤️ for civil engineers and construction professionals**
