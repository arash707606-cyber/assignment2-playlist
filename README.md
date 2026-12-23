# Assignment 2 - Playlist

## Overview

This program simulates a simple music app. Artists store information about their names genres and debut years. Songs count plays and likes. Playlists store songs in an array and can share the same song object. The song Arash is a fictional demo entry required by the assignment.

![Class diagram](docs/classes.png)

## How to run

Java 17 or newer is required.

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

The output images below are rendered from actual program runs. Replace them with screenshots of your own IDE or terminal if required for submission.

![Main output](docs/screenshots/main_output.png)

![Test output](docs/screenshots/tests_output.png)

## Object relationships

getArtist() can return the same artist object because Artist is immutable. All its fields are final and there are no setters.

getSongs() returns a new array so changing an element of that array cannot change the playlist. The Song objects are still shared.

Playlist and Song have an aggregation relationship because a song can exist without a playlist and can be added to several playlists.

A possible bug is leaving a gap after removing a song. Shifting the next elements one position left and clearing the last used cell prevents this.

## AI use

While working on this assignment I used the AI assistant Claude to better understand what was required of me. It helped me make sense of the task and explained what a README is for and what it should include. This made it easier for me to plan my work and document the project