# Student Grade Tracker

A robust, console-based Java application built to manage student grades. It allows users to add students along with their subject marks, and it automatically calculates vital statistics such as total marks, average, highest, and lowest scores in the class.

## Key Features

- **Add Students:** Register students with an ID, name, and grades for multiple subjects.
- **Dynamic Grading:** Automatically assigns an alphabetical grade based on the average mark.
- **Class Summary:** Generates a comprehensive summary showing total students, class average, the highest achiever, and the lowest achiever.
- **Data Persistence:** Uses Java Object Serialization (`students.dat`) to automatically save and load student data so records aren't lost between sessions.
- **Search & Update:** Easily search for a student by ID or name and update their grades.
- **Sort & Rank:** Automatically sorts and ranks students descending by their total marks.

## Folder Structure

- `src/com/grade/tracker/`: Contains the `.java` source code files.
  - `Student.java`: Entity class representing a student's attributes and calculations.
  - `GradeManager.java`: Manages the class list (`ArrayList<Student>`) and performs statistical calculations.
  - `Main.java`: The interactive console-based menu.
- `bin/`: Contains the compiled `.class` files.

## How to Compile & Run

### Prerequisites
Make sure you have the Java Development Kit (JDK) installed and configured in your system's PATH.

### Step 1: Compilation
Open your terminal (Command Prompt or PowerShell), navigate to this project's root folder, and compile the source files into the `bin/` directory:

```bash
mkdir -p bin
javac -d bin src/com/grade/tracker/*.java
```

### Step 2: Execution
Run the compiled `Main` class from the `bin/` directory:

```bash
java -cp bin com.grade.tracker.Main
```

## Technologies Used
- Java (Core concepts: Collections Framework, OOP Principles, File I/O Serialization)
