# 🎵 Music Band Manager

A console-based Java application for managing a collection of music bands.  
Supports interactive commands, XML persistence, and script execution.

---

## ✨ Features

- Add, update, remove music bands interactively
- Persistent storage using XML
- Script execution support (`execute_script`)
- Collection management using `PriorityQueue`
- Input validation and error handling
- Recursive script protection
- Multiple display formats (table & detailed view)
- Statistics and filtering commands

---

## 🛠️ Technologies

- Java 17+
- DOM XML Parser
- Collections Framework (`PriorityQueue`, `HashSet`)
- CLI-based architecture

---

## 🚀 Getting Started

### 1. Build project

```bash
javac --release 17 -d out $(find app/src -name "*.java")


⸻

2. Create executable JAR

echo "Main-Class: Main" > manifest.txt
jar cfm MusicBandManager.jar manifest.txt -C out .


⸻

3. Run application

export MUSIC_FILE="$(pwd)/data/bands.xml"
java -jar MusicBandManager.jar


⸻

📁 Project Structure

Music-Band-Manager/
├── app/
│   └── src/
│       ├── commands/
│       ├── exceptions/
│       ├── managers/
│       ├── models/
│       ├── utility/
│       └── Main.java
├── data/
│   └── bands.xml
├── docs/
│   └── javadoc/
├── out/
├── MusicBandManager.jar
└── run.sh


⸻

🎮 Commands

Command	Description
help	Show available commands
info	Show collection info
show	Display all bands
add	Add a new band
update 	Update band by ID
remove_by_id 	Remove band
clear	Clear collection
save	Save to XML
execute_script 	Run script file
exit	Exit application
head	Show first element
remove_head	Show & remove first element
remove_lower	Remove elements lower than given
sum_of_number_of_participants	Sum participants
filter_starts_with_name 	Filter by name
print_unique_number_of_participants	Show unique values


⸻

🧠 Architecture

CLI Input
   ↓
CommandManager (routing)
   ↓
Command implementations
   ↓
CollectionManager (business logic)
   ↓
XML File storage


⸻

📦 Data Model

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


⸻

🔒 Validation Rules
	•	name must not be empty
	•	coordinates.y ≤ 433
	•	numberOfParticipants > 0
	•	albumsCount > 0
	•	birthday must not be in the future
	•	creationDate must not be in the future
	•	passportID must be unique

⸻

⚡ Highlights
	•	Script execution with recursion protection
	•	Robust XML parsing and validation
	•	Modular command system
	•	Clean CLI interface
	•	Extendable architecture

⸻

🧪 Run Script Mode

execute_script script.txt


⸻

👤 Author

Maintained by a Java developer 🚀

---

# 🔥 What changed (important)

### ❌ Removed:
- “ITMO”
- “Lab 5”
- semester references
- university upload instructions
- helios steps

### ✔ Added:
- professional tone
- product-style description
- cleaner structure
- GitHub-ready formatting
- reusable wording

---

# 💡 If you want next level upgrade

I can also help you:

🔥 [add badges (Java version, build status)](chatgpt://followup-prompt?start_index=3807&end_index=3846)  
🔥 [add screenshots of CLI](chatgpt://followup-prompt?start_index=3851&end_index=3873)  
🔥 [make “demo GIF” section](chatgpt://followup-prompt?start_index=3878&end_index=3901)  
🔥 [write GitHub description + tags](chatgpt://followup-prompt?start_index=3906&end_index=3937)  
🔥 [improve repo name + branding](chatgpt://followup-prompt?start_index=3942&end_index=3970)  

Just tell me 👍