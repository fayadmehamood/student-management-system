# 🎓 Student Management System (Java - OOP)

## 📌 Project Overview

This is a simple **Student Management System** developed using **Java**.
The project demonstrates core **Object-Oriented Programming (OOP)** concepts such as:

* Inheritance
* Encapsulation
* Exception Handling
* Class and Object usage

The system allows users to **add, view, and delete student records** using a console-based interface.

---

## 🏗️ Features

* ✅ Add Student
* ✅ View All Students
* ✅ Delete Student
* ✅ Handles Invalid Inputs (Negative Cases)
* ✅ Duplicate ID Check
* ✅ Custom Exception Handling

---

## 🧠 OOP Concepts Used

### 🔹 Inheritance

* `Student` class extends `Person` class

### 🔹 Encapsulation

* Private variables with getter methods

### 🔹 Abstraction

* Logic separated in `StudentService`

### 🔹 Exception Handling

* Custom exception: `InvalidDataException`

---

## 📂 Classes Used

| Class Name           | Description                        |
| -------------------- | ---------------------------------- |
| Person               | Base class with common attributes  |
| Student              | Derived class representing student |
| StudentService       | Handles business logic             |
| InvalidDataException | Custom exception handling          |
| MainApp              | Main driver class                  |

---

## ⚠️ Negative Cases Handled

* ❌ ID cannot be zero or negative
* ❌ Age must be positive
* ❌ Name cannot be empty
* ❌ Duplicate student ID not allowed
* ❌ Deleting non-existing student
* ❌ Invalid menu input

---

## ▶️ How to Run

### Step 1: Compile

```bash
javac MainApp.java
```

### Step 2: Run

```bash
java MainApp
```

---

## 💻 Sample Menu

```
===== Student Management System =====
1. Add Student
2. View Students
3. Delete Student
4. Exit
```

---

## 🎯 Purpose

This project is designed for:

* Academic submission
* Understanding basic OOP concepts
* Practicing Java programming

---

## 🚀 Future Improvements

* Add Update Student feature
* Search Student by ID
* GUI version using Java Swing
* Web-based version (HTML + Backend)
* Database integration (Firebase/MySQL)

---

Done by
K Tejovanth
Hithesh P
Fayad Mehamood 
Manjith V Naidu




## ⭐ If you like this project

Give it a star on GitHub ⭐
