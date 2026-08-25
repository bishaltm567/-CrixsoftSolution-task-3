# Movie Database

## Browser Version

Open [index.html](index.html) in a browser. No installation or server is required.

The browser version supports adding movies and searching the collection by title, genre, or director. Data is kept in memory for the current page session.

A Java 17 console program for managing a small in-memory movie database.

## Features

- Add movies with title, genre, release year, rating, and director
- Search by title, genre, or director
- Display full details by movie ID
- Display all stored movies
- Validate text, year, and rating input

## Run

From the project folder:

```powershell
New-Item -ItemType Directory -Force out
javac -d out src\*.java
java -cp out Main
```

The application starts with three sample movies. Data is stored in memory and is cleared when the program exits.
