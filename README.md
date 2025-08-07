 Food Savier - Food Waste Management Android App

  Food Savier is an Android application designed to tackle the problem of food waste by connecting those
  with surplus food to those in need. This app provides a platform for individuals and restaurants to donate
   food, which can then be collected by NGOs and other organizations for distribution.

  Features

   * User Authentication: Secure user registration and login system using Firebase Authentication.
   * Food Donation: A simple and intuitive interface for users to donate surplus food.
   * View Donations: Browse a list of available food donations in real-time.
   * Donation Details: View detailed information about each food donation, including the donor's contact
     information.
   * User Profile: Users can view and edit their profile information.

  Tech Stack

   * Frontend: Android (Java)
   * Backend: Firebase
       * Authentication: Firebase Authentication for user management.
       * Database: Firebase Firestore for storing data.
       * Storage: Firebase Storage for storing user-generated content (e.g., profile pictures).
   * Image Loading: Picasso for efficient image loading and caching.

  Getting Started

  To get a local copy up and running, follow these simple steps.

  Prerequisites

   * Android Studio
   * Firebase Account

  Installation

   1. Clone the repo

   1     git clone https://github.com/your_username_/Project-Name.git
   2. Open the project in Android Studio
   3. Connect to Firebase
       * Go to Tools > Firebase in Android Studio.
       * Connect your app to Firebase and add the necessary services (Authentication, Firestore, Storage).
       * Download the google-services.json file from your Firebase project and place it in the app directory.
   4. Build and run the app

  Usage

   1. Sign up or log in to the app.
   2. Donate food by filling out the donation form.
   3. Browse the list of available food donations.
   4. View the details of a donation to get the donor's contact information.
