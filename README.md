# MediaLab Battleship

A desktop implementation of the classic Battleship game developed in **Java** and **JavaFX** as part of a university **Multimedia Technology** course. The project demonstrates object-oriented software design, graphical user interface development, custom exception handling, and game state management through a complete Battleship game experience.

---

## Features

- Classic Battleship gameplay on a fixed **10×10 board**
- JavaFX graphical user interface
- Human vs computer gameplay
- Strategy-based computer opponent
- File-based ship placement and game configuration
- Custom exception handling and input validation
- Real-time game statistics and score tracking
- Interactive board controls and shot selection
- JavaDoc documentation for core classes
- Object-Oriented Programming (OOP) architecture

---

## Project Structure

### Core Classes

| Class | Description |
|---------|-------------|
| `Main` | Application entry point and game flow controller |
| `GuiController` | Manages the graphical user interface |
| `Player` | Stores player statistics, shots, score, and board information |
| `Board` | Represents a player's game board and ship placement |
| `Cell` | Represents an individual board cell |
| `Ship` | Represents a ship and its current state |

### Custom Exceptions

The project includes custom exceptions for validating game scenarios:

- `OversizeException`
- `OverlapTilesException`
- `AdjacentTilesException`
- `InvalidCountException`
- `InvalidShipIDException`
- `InvalidAlignmentException`

---

## Gameplay

Before the game starts, the user loads scenario files describing the ship placement for both players.

The application validates the input files and checks for:

- Invalid ship identifiers
- Invalid ship alignments
- Ship overlap
- Adjacent ships
- Incorrect ship counts
- Ships placed outside board boundaries

If validation succeeds, the game begins and alternates turns between the player and the computer until all ships of one side have been sunk.

---

## User Interface

The graphical interface includes:

- Two game boards (player and opponent)
- Current game status information
- Active ships remaining
- Total score for each player
- Shot accuracy percentage
- Remaining shots for both players
- Menu bar and popup notifications
- Direct cell selection for firing shots

Additional usability features include:

- Click-to-shoot functionality directly on the opponent board
- Popup notifications for successful hits and sunk ships
- Delayed computer turns for a smoother gameplay experience
- Informative error and status messages
- Support for separate scenario files for the player and the opponent

---

## Computer Opponent Strategy

The computer player uses a heuristic targeting strategy:

1. Searches for ships by selecting cells.
2. After a successful hit, examines neighboring cells.
3. Determines the ship orientation.
4. Continues attacking in the correct direction until the ship is sunk.

This approach makes the opponent significantly more effective than purely random shooting.

---

## Requirements

To run the application you need:

- Java
- JavaFX libraries

---

## Project Layout

```text
src/application/      Java source code
bin/application/      Compiled class files
medialab/             Sample scenario and input files
```

The project uses the package:

```text
application
```

Example input files are provided inside the `medialab` directory.

If you want to add new scenarios, place the corresponding input files inside the same directory.

---

## Design Principles

The implementation follows fundamental Object-Oriented Programming principles:

- Single Responsibility Principle (SRP)
- Open/Closed Principle (OCP)
- Encapsulation
- Modular architecture
- Extensibility and maintainability

Public methods in the core game classes are documented using **JavaDoc**.

---

## Assumptions

- Each player always owns **5 ships**
- Boards have fixed dimensions of **10×10**
- The application window is intentionally **non-resizable**
- Scenario files must be located inside the `medialab` directory

---

## Educational Purpose

This project was developed as an academic assignment for a **Multimedia Technology** course and demonstrates:

- Object-Oriented Software Design
- JavaFX GUI Development
- Event-Driven Programming
- Exception Handling
- Game State Management
- Software Documentation with JavaDoc