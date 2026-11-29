# PlantTalk

## CIS 4330 - Mobile Application Development

PlantTalk is an Android application that allows users to
discover plant information using voice recognition.

## Features
- Microphone sensor integration
- Speech-to-text recognition
- 45 searchable plants
- Scientific names, climates and fun facts
- Programmatically generated plant illustrations
- Unsupported input handling

## Technologies
- Java
- XML
- Android Studio
- Android Speech Recognition
- Android Canvas, Paint and Bitmap

## How to Run
1. Clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle to sync.
4. Connect a compatible Android device.
5. Build and run the application.
6. Select Search by Voice and say a plant name.

## Testing
Tested on a Samsung Galaxy S7 running Android 7.0.

## Project Structure

| File | Description |
|---|---|
| `MainActivity.java` | Handles microphone input, speech recognition and navigation to the results screen. |
| `PlantData.java` | Contains the local dataset of 45 plants, including scientific names, climates and fun facts. |
| `PlantImage.java` | Generates plant illustrations using Android Canvas, Paint and Bitmap without external image sources. |
| `ResultActivity.java` | Retrieves matching plant information and displays the results and generated illustrations. |
| `activity_main.xml` | Defines the home screen layout and voice search button. |
| `activity_result.xml` | Defines the plant results screen layout. |
| `AndroidManifest.xml` | Defines application configuration, permissions and registered activities. |
| `strings.xml` | Stores the application display name. |
| `SupportedPlants.txt` | Provides a complete reference list of all 45 supported plants and alternative search terms. |

The application uses a local plant dataset rather than an external plant API, allowing plant information and illustrations to be retrieved and generated directly on the device.

## Limitations
Plant information and illustrations are generated locally.
Speech recognition may require an internet connection.
The application supports 45 predefined plants.

See SupportedPlants.txt for all supported search terms.
