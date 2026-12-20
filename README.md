#Campus Swap
###Furniture & Textbook Exchange Marketplace App

##Project Overview
Campus Swap is an Android marketplace project is designed for college students to buy,
sell and exchange second hand items such as textbooks, furniture and other students essentials

Students often throw away useful items when moving out because they cannot find buyers nearby. 
Existing marketplaces can be difficult to navigate and may raise concerns about safety and transport.

##Technologies Used
-Kotlin
-Jetpack Compose
-Material 3
-Room Database
-Navigation Compose
-View Model
-Android Studio
-CameraX (partially implemented)

##Features Implemented in Code
-Home Screen with listing search
-Add Listing form
-Item Details screen
-My Listing Screen
-Edit and Delete listing
-Saved listings and favourites
-Bottom navigation bar
-light and dark colour themes
-Room database with CRUD operations
-Room migration for the saved listing field

These features have been developed in code. Not all have been fully tested on a running Android device

##Project Structure
-screens/- Compose screens for the application
-navigation/ - screen routes and navigation
-data/ - Room entity, DAO and database
-repository/ - Listing data and actions
-viewmodel/ - Listing data and actions
-ui.theme/ - App colours and theme

##How to build and run
1.Clone or download the repository
2.Open the project in Andriod Studio
3.Allow Gradle to sync
4.Install the Andriod SDK required by the project
5.Build the app
6. Select a compatible Android emulator or physical device.
7.Run the app

##Testing
Gradle builds were used during development to identify compilation and dependency errors

Durning development, I used Gradle Sync and project builds to check for errors in my Kotlin code.
The project built successfully, but I experienced problems with Andriod Studio freezing when trying to run the 
emulator. Because of this, features such as editing, deleting and saving listing still need to be 
fully tested on a device.


##Known Issues and Limitations
-Andriod Studio and the emulator became unresponsive during development
-CameraX photo display is incomplete
-Accelerometer and light sensor functionality remains incomplete
-The WorkManager background task has not yet been implemented
-Full device tetsing and rotation testing are outstanding

##Design and Prototype
Campus Swap was planned using wireframes, an information architecture diagram and a clickable Penpot prototype

https://design.penpot.app/?screen=viewer&file-id=abd6e11f-0a53-80b6-8009-1e4be09dca89&page-id=abd6e11f-0a53-80b6-8009-1e4be09dca8a&section=interactions&index=0&share-id=cfb3f3fb-217a-4701-9e44-af49a414059c

##Future Improvements
-Complete and test camera photo display
-Implement two andriod sensors
-Add a WorkManager background task
-Improve Settings functionality

##Developer
Lily Hinde
Game Development
Atlantic Technological University, Sligo
