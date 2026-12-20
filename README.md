# AppointmentApp

Android application for managing appointments, built with Java and a local SQLite database.

Academic project: **TP4, Développement Mobile**
Faculté des Sciences Juridiques, Economiques et de Gestion de Jendouba (FSJEG), academic year 2026-2027

- Course instructor: Amal Hammami
- Lab instructor: Khalil Tarkhani
- Author: Fadi, 3rd year LNBIS

## Description

AppointmentApp lets a user record and manage client appointments from a simple graphical interface. All data is stored locally on the device with SQLite, so it persists after the app is closed.

## Features

- **Add** an appointment (client name, phone, date, time, reason)
- **Display** all appointments, sorted from the soonest to the latest
- **Update** an existing appointment
- **Delete** an appointment
- Date and time chosen with native pickers (no typing errors)
- Input validation (required fields, selection check before update or delete)


## Screenshots

| Add | List | Update | Delete |
|---|---|---|---|
| ![Add](Screenshots/add.png) | ![List](Screenshots/list.png) | ![Update](Screenshots/update.png) | ![Delete](Screenshots/delete.png) |


## Technologies

| Component | Technology |
|---|---|
| Language | Java |
| Platform | Android (min SDK 24) |
| IDE | Android Studio |
| Database | SQLite (via `SQLiteOpenHelper`) |
| UI | XML layouts, `ListView`, `DatePickerDialog`, `TimePickerDialog` |

## Project structure

```
app/src/main/java/com/example/appointmentapp/
├── Appointment.java      # Model: one appointment = one object
├── DatabaseHelper.java   # Extends SQLiteOpenHelper: creates the DB + CRUD methods
└── MainActivity.java     # UI logic: connects the screen to the database

app/src/main/res/layout/
└── activity_main.xml     # Screen layout
```

Flow of the app: `MainActivity` → `DatabaseHelper` → `SQLite`

## Database

Database name: `appointments.db`, table `appointments`

| Column | Type | Constraint |
|---|---|---|
| id | INTEGER | Primary key, auto-increment |
| client_name | TEXT | Not null |
| phone | TEXT | Not null |
| date | TEXT | Not null (format `yyyy-MM-dd`) |
| time | TEXT | Not null (format `HH:mm`) |
| reason | TEXT | Optional |

Dates are stored as `yyyy-MM-dd` text so that `ORDER BY date, time` sorts chronologically.

## CRUD methods (`DatabaseHelper`)

| Operation | Method | SQLite call |
|---|---|---|
| Create | `addAppointment(...)` | `db.insert()` |
| Read | `getAllAppointments()` | `db.rawQuery()` + `Cursor` |
| Update | `updateAppointment(...)` | `db.update()` |
| Delete | `deleteAppointment(id)` | `db.delete()` |

## How to run

1. Clone the repository:
   ```bash
   git clone https://github.com/[YOUR_USERNAME]/AppointmentApp.git
   ```
2. Open the folder in **Android Studio**.
3. Wait for the Gradle sync to finish.
4. Select an emulator or a connected phone, then press **Run ▶**.

## How to use

1. Fill in the client name, phone, date and time (tap the fields to open the pickers).
2. Press **Add** to save the appointment.
3. Tap an item in the list to load it into the form.
4. Edit the fields and press **Update**, or press **Delete** to remove it.



## Author

**Fedi Mekni**, 3rd year LNBIS, FSJEG Jendouba
GitHub: [@FediMekni](https://github.com/FediMekni)
