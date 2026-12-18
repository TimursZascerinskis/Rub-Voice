# Rubi Voice

**Rubi Voice** is a desktop voice assistant developed as a qualification project at Ventspils Technical School.

The application allows users to control their computer using voice commands. Users can create, edit, delete, and execute their own commands through a graphical interface.

## Features

- **User Authentication** – registration and login.
- **Voice Recognition** – recognizes spoken commands using the Vosk speech recognition engine.
- **Microphone Control** – start and stop voice recognition.
- **Command Management** – add, edit, delete, and view personal commands.
- **Command Execution** – open websites or launch desktop applications.
- **Multilingual Interface** – English and Latvian interface options.
- **Database Integration** – stores user accounts and commands in MySQL.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Main programming language |
| JavaFX | Graphical user interface |
| Vosk | Speech recognition |
| MySQL | Database |
| JDBC | Database connectivity |
| Maven | Project and dependency management |
| Git | Version control |
| GitHub | Source code hosting |

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/voiceapp/
│   │       ├── auth/       # Login and registration
│   │       ├── commands/   # Command management and execution
│   │       ├── database/   # Database connection
│   │       ├── events/     # Event handlers
│   │       ├── sql/        # Authentication database operations
│   │       ├── ui/         # Application interface
│   │       ├── voice/      # Microphone and speech recognition
│   │       └── App.java    # Application entry point
│   │
│   └── resources/
│       ├── css/
│       │   └── style.css
│       └── images/
│           └── logo.png
│
├── models/
│   └── vosk-model-small-en-us-0.15/
│
└── pom.xml
```

## Requirements

Before running the application, make sure you have:

- Java JDK 21 or later
- Apache Maven
- MySQL Server
- A Vosk speech recognition model

## Installation and Setup

### 1. Clone the repository

```bash
git clone https://github.com/TimursZascerinskis/Rub-Voice.git
```

### 2. Open the project

Navigate to the project directory:

```bash
cd Rub-Voice
```

### 3. Configure the database

Create a MySQL database named `rubi_voice`.

Configure the database connection in `DatabaseConnection.java` with your MySQL username and password.

Make sure the required database tables are created.

### 4. Set up the Vosk model

Download the Vosk English speech recognition model:

`vosk-model-small-en-us-0.15`

Extract the model into the project's `models` directory.

The expected path is:

```text
models/vosk-model-small-en-us-0.15
```

### 5. Run the application

Execute the following Maven command from the project directory:

```bash
mvn javafx:run
```

## How to Use

1. Launch the application.
2. Register a new account or log in.
3. Open **Manage Commands** to add your own commands.
4. Enter a command name and its corresponding action.
5. Press the microphone button to start voice recognition.
6. Speak a command that you have added.
7. Rubi Voice recognizes the command and performs the associated action.

---

*Rubi Voice – A simple way to control your computer using your voice.*