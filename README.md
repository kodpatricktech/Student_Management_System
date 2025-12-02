Student Grade Management System

A Java-based console application for managing students, subjects, and grades. This system allows you to add students, record grades, view student details, and generate performance reports. It demonstrates **Object-Oriented Programming (OOP)** principles such as **inheritance, abstraction, polymorphism, and encapsulation**.

Features

* Add new students (Regular or Honors)  
* View all students with details and averages  
* Record grades for core and elective subjects  
* Generate detailed grade reports with performance summary  
* Honors eligibility check for high-performing students  
* Preloaded sample data for quick testing

Technologies Used

Language:Java (JDK 8+)
Paradigm:Object-Oriented Programming

Core Concepts:
   Abstract Classes (`Student`, `Subject`)
    Interfaces (`Gradable`)
      Inheritance (`RegularStudent`, `HonorsStudent`, `CoreSubject`, `ElectiveSubject`)
        Encapsulation (`Grade`, `StudentManager`, `GradeManager`)


Project Structure

    src/
    ├── Main.java                # Entry point with menu-driven UI
    ├── Student.java             # Abstract base class for students
    ├── RegularStudent.java      # Regular student implementation
    ├── HonorsStudent.java       # Honors student implementation
    ├── StudentManager.java      # Handles student operations
    ├── Subject.java             # Abstract base class for subjects
    ├── CoreSubject.java         # Core subject implementation
    ├── ElectiveSubject.java     # Elective subject implementation
    ├── Grade.java               # Represents a grade record
    ├── GradeManager.java        # Handles grade operations
    └── Gradable.java            # Interface for grade-related actions



How It Works

1.  Run the program:
  bash
    javac Main.java
    java Main
   

2.  Menu Options:
    *   `1` → Add Student
    *   `2` → View Students
    *   `3` → Record Grade
    *   `4` → View Grade Report
    *   `5` → Exit

3.  Subjects:
    *   Core: Mathematics, English, Science
    *   Elective: Music, Art, Physical Education

4.  Passing Grades:
   Regular Student: 50%
     Honors Student:  60%
      Honors Eligibility: Average ≥ 85%



Sample Output

    ==============================
     STUDENT GRADE MANAGEMENT MENU
    ==============================
    1. Add Student
    2. View Students
    3. Record Grade
    4. View Grade Report
    5. Exit
    Enter choice:



OOP Highlights

 Abstraction:`Student` and `Subject` define common behaviors.
 Polymorphism: Different student and subject types handled via base classes.
 Encapsulation: Managers (`StudentManager`, `GradeManager`) control data access.
 Interface Usage:`Gradable` for grade-related operations.


Future Enhancements

Replace arrays with `ArrayList` for dynamic storage.
Add  file/database persistence for saving data.
Implement GUI using JavaFX or Swing.
Add unit tests for core functionalities.
Support CSV/JSON export for reports.



License

This project is a personal assessment project.  
Feel free to use, modify, and distribute.



