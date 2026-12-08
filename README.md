# SOS Intervention

**Mini-Projet DS 2 — Développement Mobile**

An Android application designed to serve as a directory of professionals specializing in domestic emergencies, allowing users to find, contact, and locate available experts.

---

## Academic Information

| Information | Details |
|---|---|
| Institution | FSEGT |
| Academic Level | 3ème Année BI |
| Module | Développement Mobile |
| Academic Year | 2026–2027 |
| Project | Mini-Projet DS 2 |
| Project Name | SOS Intervention |

## Team Members

- **Hazem Ben Brahim**
- **Mohamed Naceur Gnichi**
- **Issef Ferjani**

---

## Project Overview

SOS Intervention is a native Android application that provides a directory of professionals specialized in domestic emergency services.

The application allows users to browse different specialists, check their availability, compare hourly rates, and access their contact information.

Examples of supported specialties include:

- Plumbers
- Locksmiths
- Coffee Machine Repair Technicians
- Telecommunications Technicians
- Electrical Technicians
- Other domestic service professionals

The application provides two main interfaces: an expert directory and an individual expert details page.

## Features

### 1. Expert Directory — MainActivity

- Display a list of experts using a customized `ListView`.
- Filter experts based on their availability.
- Display each expert's:
  - Specialty icon.
  - Full name.
  - Specialty.
  - Hourly rate in Tunisian Dinars (DT).
  - Availability status.
- Dynamically update the existing adapter when the availability filter changes.
- Apply conditional styling to unavailable experts charging more than 50 DT/hour:
  - Light gray background.
  - Red, strikethrough hourly rate.

### 2. Expert Details — DetailActivity

Display complete information about the selected expert, including:

- Full name.
- Specialty.
- Hourly rate.
- Telephone number.
- Email address.
- GPS coordinates.
- Availability status.
- Position in the displayed expert list.

### 3. Quick Actions

The details interface provides three actions through implicit Android Intents:

| Action | Functionality |
|---|---|
| Call | Open the phone dialer with the expert's number. |
| Locate | Open a mapping application using the expert's GPS coordinates. |
| Request a Quote | Open an email or messaging application with a pre-filled request. |

All implicit Intents are checked using `resolveActivity()` before execution. If no compatible application is available, an explanatory Toast message is displayed.

## Technical Requirements

The project follows the mandatory requirements specified in the DS 2 assignment.

| Requirement | Implementation |
|---|---|
| Programming Language | Java |
| Platform | Native Android |
| Expert Model | `Expert` class |
| Data Storage | `ArrayList<Expert>` |
| Minimum Dataset | 12 experts |
| List Component | `ListView` |
| Custom Adapter | `ExpertAdapter` extending `ArrayAdapter<Expert>` |
| List Item Layout | `item_expert.xml` |
| Main Interface | `MainActivity` |
| Details Interface | `DetailActivity` |
| Navigation | Explicit Intent |
| Quick Actions | Implicit Intents |
| Intent Safety | `resolveActivity()` |
| Filtering | Existing adapter refresh |
| Data Transfer | `putExtra()` with prefixed keys |

## Project Structure

The application is organized using the standard Android project structure.

```text
SOS-Intervention/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── fsegt/
│           │       └── ing1x/
│           │           └── sosintervention/
│           │               ├── MainActivity.java
│           │               ├── DetailActivity.java
│           │               ├── Expert.java
│           │               └── ExpertAdapter.java
│           │
│           ├── res/
│           │   ├── drawable/
│           │   ├── layout/
│           │   │   ├── activity_main.xml
│           │   │   ├── activity_detail.xml
│           │   │   └── item_expert.xml
│           │   │
│           │   └── values/
│           │
│           └── AndroidManifest.xml
│
├── gradle/
├── build.gradle
├── settings.gradle
└── README.md
```

## Technologies

- **Java** — Application logic and data management.
- **Android SDK** — Native Android development.
- **Android Studio** — Development environment.
- **XML** — User interface design.
- **Gradle** — Project build system.

## Getting Started

### Prerequisites

- Android Studio.
- Android SDK.
- Android emulator or physical Android device.

## Git Workflow

The project is developed collaboratively using Git and GitHub.

Each team member works on an individual branch. Changes are committed progressively and integrated into the main branch through merges.

## License

This project was developed for academic purposes as part of the Développement Mobile module at FSEGT, during the 2026–2027 academic year.
