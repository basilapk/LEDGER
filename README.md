## Namma-Santhe Ledger

Digital Khata for Smart Vendors

A modern Android finance and credit-management application designed for small vendors, tea shops, vegetable sellers, bakeries, and local market businesses to manage customer credit (“Udari”) digitally.

📱 App Overview

Namma-Santhe Ledger replaces traditional paper khata books with a fast, simple, and offline digital ledger system.

The app helps vendors to:

Manage customers
Record credit sales
Track repayments
Monitor pending dues
Generate daily summaries
Send WhatsApp payment reminders
Export reports to PDF
Backup & restore data
✨ Features
🏠 Dashboard
Total outstanding amount
Daily income summary
Recent transactions
Quick add transaction
Analytics overview
👥 Customer Management
Add/Edit/Delete customers
Search customers instantly
View customer profiles
Track pending dues
Call or WhatsApp customers directly
💰 Transaction Management

Supports:

Credit Given
Payment Received

Features:

Fast 2-step entry
Auto balance calculation
Transaction history
Timestamp support
Notes support
📊 Daily Summary & Analytics
Total credit today
Total collection today
Net income
Charts and analytics
Most active customers
📲 WhatsApp Reminder Integration

Send payment reminders instantly through WhatsApp with pre-filled messages.

Example:

Hello Suresh Kumar,
Kindly pay your pending due amount of ₹5650.
Thank you.
📄 PDF Export

Export:

Customer ledger
Daily reports
Monthly summaries
💾 Backup & Restore
JSON backup support
Restore saved data
Offline-safe storage
🌙 Additional Features
Dark Mode
Material Design 3
Offline-first architecture
Smooth animations
Responsive UI
Multi-language ready
🛠️ Tech Stack
Technology	Usage
Kotlin	Main programming language
MVVM	Architecture pattern
Room Database	Offline local storage
LiveData / StateFlow	Reactive UI
Coroutines	Background operations
Navigation Component	Screen navigation
RecyclerView	Lists
Material Design 3	UI Design
ViewBinding	Safer view access
SharedPreferences/DataStore	Settings storage
📂 Project Structure
com.nammasanthe.ledger
│
├── data
│   ├── database
│   ├── dao
│   ├── entity
│   └── repository
│
├── ui
│   ├── splash
│   ├── dashboard
│   ├── customers
│   ├── transactions
│   ├── analytics
│   ├── settings
│   └── adapters
│
├── viewmodel
│
├── utils
│
├── navigation
│
└── MainActivity.kt
🗄️ Database Schema
Customer Table
Field	Type
id	Int
name	String
phone	String
address	String
totalDue	Double
createdAt	Long
Transaction Table
Field	Type
id	Int
customerId	Int
amount	Double
type	String
note	String
timestamp	Long
📸 App Screens
Splash Screen
Dashboard
Customers List
Add Customer
Add Transaction
Customer Details
Transaction History
Daily Summary
Analytics
Send Reminder
Backup & Restore
Export to PDF
Settings
⚙️ Installation
Requirements
Android Studio Hedgehog or newer
Minimum SDK 24
Kotlin support enabled
Steps
1. Clone Repository
git clone https://github.com/yourusername/namma-santhe-ledger.git
2. Open in Android Studio
Open Android Studio
Click “Open”
Select project folder
3. Sync Gradle

Allow Gradle dependencies to download.

4. Run App

Connect emulator/device and run the project.

📦 Gradle Dependencies
implementation "androidx.core:core-ktx:1.12.0"
implementation "androidx.appcompat:appcompat:1.6.1"
implementation "com.google.android.material:material:1.11.0"

implementation "androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0"
implementation "androidx.lifecycle:lifecycle-livedata-ktx:2.7.0"

implementation "androidx.room:room-runtime:2.6.1"
kapt "androidx.room:room-compiler:2.6.1"

implementation "androidx.navigation:navigation-fragment-ktx:2.7.6"
implementation "androidx.navigation:navigation-ui-ktx:2.7.6"

implementation "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3"
📱 WhatsApp Integration

Uses Android Intent API to launch WhatsApp with pre-filled payment reminders.

🧠 AI Feature (Bonus)

The app includes a simple local AI logic system to identify:

High-risk customers
Frequent overdue customers
Delayed payment behavior

No online APIs are used.

🔐 Permissions
<uses-permission android:name="android.permission.INTERNET"/>
<uses-permission android:name="android.permission.CALL_PHONE"/>
🚀 Future Improvements
Cloud Sync
Multi-user support
UPI payment integration
Voice-based transaction entry
OCR bill scanning
Firebase authentication
👨‍💻 Developed For

MindMatrix VTU Internship Program

Project:
Android App Development using GenAI – Namma-Santhe Ledger (Finance)

📄 License

This project is for educational and internship purposes.

❤️ Made for Small Vendors

Helping local businesses move from paper khata to digital finance management.
