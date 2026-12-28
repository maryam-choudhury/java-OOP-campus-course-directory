# Campus Course Directory | CS 330 Midterm

A Java console application that models students, faculty, courses, and optional campus locations. The program constructs objects from CSV records and generates reports connecting faculty course assignments with student enrollments.

Developed as a CS 330 midterm project in Fall 2024, this repository is a retrospective portfolio upload of my original coursework. It demonstrates object-oriented design, the Decorator pattern, factory-based object creation, and data-driven reporting with Java's standard library.

## Table of Contents

- [Project Overview](#project-overview)
- [Technical Skills](#technical-skills)
- [Architecture and Design Patterns](#architecture-and-design-patterns)
- [Repository Structure](#repository-structure)
- [Getting Started](#getting-started)
- [Data Format](#data-format)
- [Known Limitations and Future Improvements](#known-limitations-and-future-improvements)
- [Academic Context](#academic-context)

## Project Overview

The purpose of this project was to model relationships between people, courses, and locations in an academic setting using reusable Java classes rather than a single procedural implementation.

The application:

- Reads student and faculty records from two CSV files.
- Represents students and faculty through a shared abstract `Person` type.
- Associates each person with one or more `Course` objects.
- Adds optional dorm or office information through decorators.
- Displays student and faculty records, including course lists and available locations.
- Implements reporting logic to identify faculty teaching computer science courses and match students to faculty course assignments. See [known limitations](#known-limitations-and-future-improvements) for the behavior of these reports in the original implementation.

## Technical Skills

| Skill | How I applied it |
| --- | --- |
| **Java and object-oriented programming (OOP)** | Used abstract classes, inheritance, method overriding, constructors, and polymorphism to represent students and faculty. |
| **Decorator design pattern** | Implemented `LocationDecoration`, `DormDecoration`, and `OfficeDecoration` to extend person objects with location-specific behavior using composition and delegation. |
| **Factory-based object creation** | Used separate student and faculty factory classes to encapsulate CSV parsing, object construction, course assignment, and conditional decoration. |
| **File I/O and data parsing** | Loaded text records with `Files.readAllLines()` and parsed comma-delimited fields and location prefixes. |
| **Java Collections and generics** | Used `ArrayList<Person>` and `ArrayList<Course>` to model collections of people and their course relationships. |
| **Regular expressions** | Used `Pattern.compile("^CS")` to identify course codes beginning with the computer science prefix. |
| **Data matching and control flow** | Used nested iteration, string equality, boolean flags, and early loop termination to implement course-to-student matching and faculty filtering. |
| **Modular program design** | Separated domain models, location behavior, data loading, and reporting into distinct classes. |

## Architecture and Design Patterns

| Component | Responsibility |
| --- | --- |
| [`Person`](src/Person.java) | Abstract base class defining shared identifiers, names, course collections, and location behavior. |
| [`Student`](src/Student.java), [`Faculty`](src/Faculty.java) | Concrete person types with role-specific representations. |
| [`Course`](src/Course.java) | Encapsulates a course code/name. |
| [`LocationDecoration`](src/LocationDecoration.java) | Abstract decorator that wraps a `Person` and delegates selected behavior to it. |
| [`DormDecoration`](src/DormDecoration.java), [`OfficeDecoration`](src/OfficeDecoration.java) | Add dorm or office information without placing those fields in the base person model. |
| [`StudentFactory`](src/StudentFactory.java), [`FacultyFactory`](src/FacultyFactory.java) | Static factory methods for reading records and constructing populated, optionally decorated objects. |
| [`Main`](src/Main.java) | Application entry point; coordinates loading, display, filtering, and enrollment matching. |

**Data flow:**

```text
CSV files
    |
    v
StudentFactory / FacultyFactory
    |
    v
Student / Faculty + Course objects
    |
    v
Optional DormDecoration / OfficeDecoration
    |
    v
Main: record display and course reports
```

The factories keep construction logic separate from reporting, while the shared `Person` type allows student and faculty objects, including decorated instances, to be handled through a common abstraction.

## Repository Structure

```text
cs330-campus-course-directory/
├── src/
│   ├── Course.java
│   ├── DormDecoration.java
│   ├── Faculty.java
│   ├── FacultyFactory.java
│   ├── LocationDecoration.java
│   ├── Main.java
│   ├── OfficeDecoration.java
│   ├── Person.java
│   ├── Student.java
│   └── StudentFactory.java
├── FacultyData.csv
├── StudentData.csv
├── .gitignore
└── README.md
```

The CSV files remain in the repository root because the original program reads them using relative paths. Compiled `.class` files and the generated `build/` directory are excluded from version control.

## Getting Started

### Prerequisites

- Java Development Kit (JDK); Java 21 is recommended and was used to verify the archived source.
- No external libraries, Maven, Gradle, or database required.

### Compile and run

Clone or download this repository, open a terminal in its root directory, and run:

```bash
javac -encoding UTF-8 -d build src/*.java
java -cp build Main
```

If your Windows shell does not expand the source-file wildcard, run the commands in PowerShell:

```powershell
javac -encoding UTF-8 -d build (Get-ChildItem src -Filter *.java).FullName
java -cp build Main
```

Run the program from the repository root so that it can find both CSV files. The console displays four sections: student records, faculty records, faculty teaching CS courses, and student enrollments by faculty and course.

## Data Format

Both input files contain headerless, comma-separated records with an identifier, a name, one or more course codes, and an optional location. Illustrative records:

```text
StudentData.csv: S001,ExampleStudent,CS112,CS330,DORM1
FacultyData.csv: F001,ExampleFaculty,CS112,CS330,ROOM22
```

The student factory recognizes location values starting with `DORM`; the faculty factory recognizes those starting with `ROOM`. The original supplied input files contain 14 student records and six faculty records.

## Known Limitations and Future Improvements

This repository intentionally preserves the original midterm implementation, including an issue identified during retrospective build verification:

- **Decorator delegation:** `LocationDecoration` delegates location and display behavior, but does not override `getCourses()`. A decorated person therefore exposes an empty course list to the reporting loops, even though the wrapped object's courses appear in its printed record. This results in incomplete faculty-filtering and enrollment reports. A future correction would delegate `getCourses()` to the wrapped person.
- **CSV parsing:** The original implementation uses simple comma splitting and does not consistently normalize whitespace, strip a UTF-8 byte-order mark, validate malformed rows, or handle quoted CSV fields.
- **Testing and extensibility:** Potential next steps include automated tests for decorated and undecorated records, enrollment matching, and CSV edge cases, along with separating reporting into its own class.

## Academic Context

- **Course:** CS 330
- **Project:** Midterm programming project
- **Semester:** Fall 2024
- **Language:** Java

This repository was created retrospectively for my technical portfolio. The source implementation is preserved from the coursework, and input data is included to make the project reproducible. The repository layout, README, and version-control configuration were added for publication.
