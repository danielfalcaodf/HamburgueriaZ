# HamburgueriaZ

A simple Android app to build burger orders, calculate the total price, and send an order summary by email.

## Academic notice

This project was developed as a **college assignment** to practice Android mobile development concepts using Java and XML.

## Project overview

The app allows users to:
- Enter the customer name
- Select extras (cheese, bacon, and onion rings)
- Increase or decrease order quantity
- See the total price updated in real time
- Generate an order summary and open an email app to send it

## Tech stack

- Java (Android)
- XML layouts
- Android SDK (compileSdk 34)
- Gradle (Kotlin DSL)

## Main structure

- `app/src/main/java/com/example/hamburgueriaz/MainActivity.java`: screen logic and order calculation
- `app/src/main/res/layout/activity_main.xml`: main UI layout
- `app/src/main/res/values/strings.xml`: app text resources

## How to run

1. Open the project in Android Studio.
2. Wait for Gradle sync to complete.
3. Run the app on an Android emulator or physical device.

## GitHub-ready setup

This project is prepared for a public repository with:
- `.gitignore` configured for Android/Gradle/IDE files
- `.gitattributes` for line ending normalization and binary file handling
- README with clear academic context
