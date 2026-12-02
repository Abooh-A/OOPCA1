# Learn Section: SDG 12 Responsible Consumption and Production

**Author:** Obaapanin Abooh Agyekum
**Module:** Object Oriented Programming, National College of Ireland (2026/27)
**Group app:** Goal12 (Learn · Track · Act)

The Learn section helps users understand UN Sustainable Development Goal 12 and turn that knowledge into action. Users test themselves with a quiz, review their scores, and make pledges to change everyday habits.

## How to run

1. Open the `Goal12` project in Apache NetBeans (the version from the Moodle installer link).
2. Press **Run** (the green Play button). The group home page opens.
3. Click **LEARN**, type your name and press **Submit**.
4. The **Quiz**, **Pledges** and **View Scores** buttons unlock once a player has been entered.

**Requirements**
- Java 26 (the project's source/target setting)
- JCalendar 1.4 (`lib/jcalendar-1.4.jar`, included in this folder and linked in the project's libraries) for the date picker

## Features

### Quiz
- Questions are read from `SDG_12_Quiz_Questions.txt` (30 questions).
- Each attempt picks **10 random questions**, so no two attempts are the same.
- Two question types: **multiple choice** (2 points) and **true/false** (1 point).
- A progress bar shows how far through the quiz you are.
- Your score is shown at the end and saved as a new attempt.

### Scores
- A table of every attempt: attempt number, score and percentage.
- Your **best score** is shown beside the table.
- **Search** by attempt number to highlight that attempt in the table.

### Pledges
- **Create** a pledge with a description and a category (Waste, Food, Energy, Transport or Shopping).
  - **One-time pledge:** has a target date, picked from a calendar.
  - **Ongoing pledge:** has a frequency (Daily, Weekly or Monthly) and counts how long it has been kept.
- **Display** all pledges in a table.
- **Search** pledges by description; the first match is highlighted.
- **Edit** a pledge's description, category, target date or frequency. When the frequency changes, you are asked whether to reset the progress count.
- **Update progress:** marks a one-time pledge as done, or adds one day/week/month to an ongoing pledge.
- **Delete** a pledge, with a confirmation message.

### Saving
- Pledges and scores are saved automatically after every change and loaded again when you enter the same name.
- Each player has their own save files, named after them: `NAME_pledges.dat` and `NAME_scores.dat` (created in the `Goal12` project folder).
- These files are listed in `.gitignore`, so test data is never committed.

## Classes

| Class | Purpose |
|---|---|
| `LearnMenuGUI` | Learn landing page: enter a player and open the other screens |
| `QuizGUI` | Runs the quiz and records a `Score` at the end |
| `ScoresGUI` | Displays, searches and shows the best of the player's scores |
| `PledgeGUI` | Create, display, search, edit, update and delete pledges |
| `learnNavbar` | Navigation bar shared by the Learn screens |
| `Player` | Holds the player's `Details`, an `ArrayList` of scores and an `ArrayList` of pledges |
| `Details` | Player name, generated user ID and save file names |
| `Quiz` | `ArrayList` of questions, random selection and total points |
| `Question` (abstract) | Shared question text and points |
| `MultipleChoiceQuestion` | Four options and a correct index |
| `TrueFalseQuestion` | True or false answer |
| `Score` | One quiz attempt: points, total points and attempt number |
| `Pledge` (abstract) | Shared description and category |
| `OneTimePledge` | Target date and completed status |
| `OngoingPledge` | Frequency and how long the pledge has been kept |
| `FileManager` | Reads the question file; saves and loads pledges and scores |
| `TableHelper` | One method that fills any table from a list of `Displayable` objects |
| `Displayable` (interface) | `getDetails()` and `toTableRow()` |
| `Searchable` (interface) | `matches(keyword)` |

## OOP concepts demonstrated

- **Instantiable classes:** `Player`, `Details`, `Quiz`, `Score`, `MultipleChoiceQuestion`, `TrueFalseQuestion`, `OneTimePledge`, `OngoingPledge` and others.
- **ArrayLists of objects:** questions in `Quiz`; scores and pledges in `Player`, with add, display, search, edit and delete.
- **Inheritance:**
  - `Question` → `MultipleChoiceQuestion`, `TrueFalseQuestion`
  - `Pledge` → `OneTimePledge`, `OngoingPledge`
- **Abstract classes and polymorphism:** the quiz calls `checkAnswer()` and `getOptions()` without knowing the question type; the pledge screen calls `updateProgress()`, `getType()` and `getDetails()` without knowing the pledge type.
- **Interfaces:**
  - `Searchable` is an optional ability: `Pledge` and `Score` can be searched, while `Question` and `Details` cannot. Each class decides for itself what a match means.
  - `Displayable` is implemented by `Pledge` and `Score`, which share no superclass. `TableHelper.fillTable()` uses the interface type to fill both the pledges table and the scores table with one method.
- **Static members:** `Details.playerCounter` generates user IDs; `LearnMenuGUI.savedPlayer` keeps the player when the menu is reopened.
- **File input/output:**
  - Text file reading with `BufferedReader` (quiz questions).
  - Object streams with `ObjectOutputStream` / `ObjectInputStream` (pledges and scores in `.dat` files).
  - `serialVersionUID` is declared so saved files stay compatible when the classes change.
- **Exception handling:** invalid input, missing files, badly formatted question lines and save files from an older version all show a message instead of crashing.

## Known limitations

- Players are identified by name, so two people who enter the same name share the same save files.
- Pledge search highlights the first matching pledge only.

## Sources and credits

Sources for specific techniques are credited in comments beside the code they relate to, including:
- W3Schools: `String.format`, the ternary operator, string methods
- Stack Overflow: text field placeholder behaviour, date picker in a dialog, HTML in labels
- ateraimemo.com: clearing and refilling a `JTable`
- Java documentation (`java.io.Serializable`): `serialVersionUID`
- JCalendar 1.4 by Kai Toedter: `JDateChooser` date picker
