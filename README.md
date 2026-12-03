# Music Band Manager

A console-based Java application for managing a collection of music bands.

Supports interactive commands, XML persistence, and script execution.

---

## Features

- Add, update, and remove music bands interactively
- Persistent storage using XML
- Script execution support (`execute_script`)
- Collection management using `PriorityQueue`
- Input validation and error handling
- Recursive script protection
- Multiple display formats (table and detailed view)
- Statistics and filtering commands

---

## Technologies

- Java 17+
- DOM XML Parser
- Collections Framework (`PriorityQueue`, `HashSet`)
- Command-line interface (CLI)

---

## Getting Started

### 1. Build the project

```bash
javac --release 17 -d out $(find app/src -name "*.java")
```

### 2. Create an executable JAR

```bash
echo "Main-Class: Main" > manifest.txt
jar cfm MusicBandManager.jar manifest.txt -C out .
```

### 3. Run the application

```bash
export MUSIC_FILE="$(pwd)/data/bands.xml"
java -jar MusicBandManager.jar
```

---

## Available Commands

| Command | Description |
|---|---|
| `help` | Show available commands |
| `info` | Show collection information |
| `show` | Display all bands |
| `add` | Add a new band |
| `update` | Update a band by ID |
| `remove_by_id` | Remove a band by ID |
| `clear` | Clear the collection |
| `save` | Save the collection to XML |
| `execute_script` | Execute commands from a script file |
| `exit` | Exit the application |
| `head` | Show the first element |
| `remove_head` | Show and remove the first element |
| `remove_lower` | Remove elements lower than the given one |
| `sum_of_number_of_participants` | Calculate total participants |
| `filter_starts_with_name` | Filter bands by name prefix |
| `print_unique_number_of_participants` | Display unique participant counts |

---

## Architecture

```text
CLI Input
    |
    v
CommandManager (Routing)
    |
    v
Command Implementations
    |
    v
CollectionManager (Business Logic)
    |
    v
XML File Storage
```

---

## Data Model

```java
MusicBand {
    id: Integer
    name: String
    coordinates: Coordinates
    creationDate: ZonedDateTime
    numberOfParticipants: long
    albumsCount: long
    genre: MusicGenre
    frontMan: Person
}
```

---

## Validation Rules

- Name must not be empty.
- Coordinates Y must be less than or equal to 433.
- Number of participants must be greater than zero.
- Albums count must be greater than zero.
- Birthday must not be in the future.
- Creation date must not be in the future.
- Passport ID must be unique.

---

## Highlights

- Script execution with recursion protection
- Robust XML parsing and validation
- Modular command system
- Clean command-line interface
- Extensible architecture

---

## Script Execution

Execute commands from a script file:

```bash
execute_script script.txt
```