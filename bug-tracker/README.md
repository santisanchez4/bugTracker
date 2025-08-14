# 🐞 Bug Tracker - Java/Maven/JUnit Final Project

This project is a simple console-based application that enables bug management in a simulated development environment. It was developed as the final project for the course "Programming for Testers" taught at BIOS academy, using Java, Maven, and JUnit 5.

---

## 📁 Project Structure

```
bug-tracker/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── tracker/
│   │               ├── Bug.java
│   │               ├── BugSeverity.java
│   │               ├── BugStatus.java
│   │               ├── BugTracker.java
│   │               └── BugTrackerApp.java
│   └── test/
│       └── java/
│           └── com/
│               └── tracker/
│                   ├── BugTest.java
│                   ├── BugTrackerTest.java
│                   └── suite/
│                       ├── AllTestsSuite.java
│                       ├── RegressionSuite.java
│                       └── SmokeSuite.java
├── attachments/
├── bugs.csv
├── pom.xml
└── README.md
```

---

## 🚀 Technologies

- **Java 23**
- **Maven 3.9.10**
- **JUnit 5** (including Jupiter API, Parametrized Tests, Method Sources, CSV Sources, Null Sources, and Tags)

---

## ✅ Features

- Create, update, search, and delete bugs.
- Attach files to specific bugs.
- Bug attachments are stored in the `/attachments/bug_{id}` directory.
- Input validation (title and reporter cannot be null or empty).
- JUnit 5 test suite with:
  - Tag-based filtering (smoke/regression)
  - CSV/MethodSource/NullSource support
  - Test lifecycle methods and ordering

---

## 🧪 Run Tests

From your terminal, inside the project root (`bug-tracker/`):

**Run all tests:**
```bash
mvn test

Run tests by tag (e.g., regression):
mvn test -Dgroups=regression

Or execute a suite manually from your IDE (like VS Code or IntelliJ) by clicking the green play icon next to the class:

```java
@Suite
@SelectClasses({
    BugTest.class,
    BugTrackerTest.class
})
public class AllTestsSuite {}
```

---

## 👤 Author

**Santiago Sánchez**  
🔗 [GitHub Repository](https://github.com/santisanchez4)

---

## 📌 Notes

- Ensure you have **Java 23.0.1** and **Maven 3.9.10** correctly installed.
- To check your versions:

```
java -version
mvn -version

```