 Java Console Music Player

A console-based music player application built with Java that allows users to manage and play audio files.

## Features

- **Add Songs**: Add new songs to your playlist
- **Remove Songs**: Delete songs from your playlist
- **Display Songs**: View all available songs in your collection
- **Update Songs**: Modify song information
- **Play Songs**: Play audio files directly from the console
- **Multiple Pre-loaded Songs**: Quick access to 5 different songs

## Technologies Used

- Java Programming Language
- Java Sound API for audio playback
- File I/O operations
- ArrayList for song management
- Scanner for user input

## Project Structure

```
src/
│
├── MoviePlayer.java          # Main class with user interface and menu system
└── SongOperation.java        # Core logic for song management and audio playback
```

## How to Run

1.  **Compile the Java files:**
    ```bash
    javac MoviePlayer.java SongOperation.java
    ```

2.  **Run the application:**
    ```bash
    java MoviePlayer
    ```

3.  **Use the menu:** Follow the on-screen prompts to manage and play your music.
    - Option `1-4`: Manage your song collection (Add, Remove, Display, Update)
    - Option `5`: Play a song from your collection
    - Options `6-10`: Play one of the five pre-loaded demo songs
    - Option `11`: Exit the application

## Important Setup Note

The pre-loaded songs (Options 6-10) use **hardcoded file paths** that point to a specific folder on the original developer's machine:

`C:\Users\ASUS\OneDrive\Desktop\Songs\`

**To use these features, you must:**
1.  Save your own `.wav` audio files in a directory on your computer.
2.  Update the file paths in the `MoviePlayer.java` source code (in the `case 6-10` statements) to point to your audio files.

## Example

To play your own song, replace the path in the code:
```java
// Before:
String audioFilePath = "C:\\Users\\ASUS\\OneDrive\\Desktop\\Songs\\teri-ye-adaa-romantic-song-206526.wav";

// After (on your machine):
String audioFilePath = "C:\\Users\\YourName\\Music\\my-audio-file.wav";
```

## Requirements

- **Java JDK 8 or higher**
- Audio files in **WAV format** (required by the Java Sound API)

## Limitations

- Currently only supports **WAV** audio format due to Java Sound API limitations.
- Playlist data is stored in memory and is not persisted between application restarts.

## Future Enhancements

- Add support for MP3 and other audio formats
- Implement persistent storage for the playlist (e.g., using a text file)
- Add volume control functionality
- Create a graphical user interface (GUI) version

## Author

Afsin Jahan Khanam
