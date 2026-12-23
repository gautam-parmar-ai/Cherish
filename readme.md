# Cherish v1.0

A Java-based console memory journal that lets you save, organize, search, and revisit your favourite memories.

## Features

- Add memories with a title, date, place, mood, and favourite status.
- View all saved memories.
- Search memories by keyword.
- Display a random favourite memory.
- Track the total number of memories.
- Persistent storage using SQLite.
- File-based repository implementation.
- Input validation and custom exception handling.
- Application logging using SLF4J and Logback.
- Automated tests using JUnit 5.

## Technologies Used

- Java 25
- Maven
- JDBC
- SQLite
- JUnit 5
- SLF4J
- Logback
- Git and GitHub

## Project Structure

```text
Cherish/
├── src/
│   ├── main/
│   │   ├── java/com/gautam/cherish/
│   │   │   ├── database/
│   │   │   ├── exception/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── Main.java
│   │   │   └── Prompts.java
│   │   └── resources/
│   └── test/
│       └── java/com/gautam/cherish/
├── pom.xml
└── README.md
```

## Requirements

- Java 25 or later
- Maven 3.10 or later

## Build the Project

Clone the repository:

```bash
git clone https://github.com/gautam-parmar-ai/Cherish.git
cd Cherish
```

Build the application and run tests:

```bash
mvn clean package
```

## Run Cherish

Run using Maven:

```bash
mvn exec:java -Dexec.mainClass="com.gautam.cherish.Main"
```

Or run the executable JAR:

```bash
java -jar target/cherish-1.0.0.jar
```

## Database and Logs

Cherish uses SQLite to store memories persistently.

The database file `cherish.db` and application logs in `logs/cherish.log` are created in the working directory when the application runs.

## Testing

Run the automated test suite:

```bash
mvn test
```

## Version

**Cherish v1.0.0**

Built as a Java learning and software engineering project.
