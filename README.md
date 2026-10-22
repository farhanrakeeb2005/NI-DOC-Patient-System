# NI Doc-Patient System

A Java console application for managing patient records, built as an Object-Oriented Programming assignment. Doctors can register patients, update records, and track health data through a menu-driven interface.

## Features

- **Patient records** — forename, surname, address, age, last visit date, auto-generated hospital number
- **BMI calculation** — computed automatically from weight and height on patient creation, with an update option
- **Vaccination tracking** — flu and COVID jab status per patient
- **Age-group classification** — patients are automatically grouped (e.g. child/adult/senior) based on age
- **Stats menu** — query patient groups by category
- **Input validation** — handles invalid menu input and malformed dates without crashing

## Menu Options

```
1. Display All Patient Details       5. Record patient jabs
2. Display Single Patient Details    6. Update BMI
3. Add New Patient                   7. Update age
4. Find patient group (Stats)        8. Exit
```

## Tech

Plain Java (no external dependencies) — `Scanner` for console I/O, `java.time` for date handling, and a fixed-size in-memory array of `Patient` objects (seeded with sample records on startup).

## Project Structure

- `main.java` — menu loop and all patient-management operations
- `Patient.java` — the `Patient` class: fields, constructor (including BMI calculation), getters/setters

## Running it

```bash
javac main.java Patient.java
java oop_assignment.main
```
