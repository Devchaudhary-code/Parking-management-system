# Parking Management System (Spring Boot + Java Swing)

A Parking Management System built with a **Spring Boot REST backend** and a **Java Swing desktop client**. The current client focuses on the **History/Dashboard** module with **plate search, filtering, and sorting**, and includes a **login screen** before accessing the dashboard.

---

## Features

### Swing Client
- Login screen (Admin access)
- History table view (ID, Plate, Type, Status, Entry Time, Exit Time, Amount)
- Plate search (contains)
- Filter by Status (OPEN/CLOSED) and Vehicle Type
- Sort by Exit Time / Entry Time / Plate (A–Z, Z–A)
- Non-blocking UI using background requests (SwingWorker)

### Backend (Spring Boot)
- REST API for ticket history retrieval with query parameters:
  - `plate` (contains)
  - `status` (OPEN/CLOSED)
  - `vehicleType` (CAR/BIKE/TRUCK/OTHER)
  - `sort` (e.g., `exitTime,desc`)

---

## Tech Stack
- Java (Swing)
- Spring Boot
- Spring Data JPA
- MySQL
- Git/GitHub

---

## Project Structure
Parking_final/
pom.xml
parking-backend/
parking-swing-client/
historic.sql


---

## Prerequisites
- Java JDK (project currently uses **JDK 25**)
- MySQL Server
- (Optional) IntelliJ IDEA

> Maven is not required if you use the Maven Wrapper (`mvnw` / `mvnw.cmd`).

---

## Database Setup (MySQL)

Run `historic.sql` in MySQL Workbench. It creates `parking_db` and the empty `tickets` table if needed. Existing rows are preserved.

The backend connects to `parking_db` on localhost port 3306. Use the MySQL credentials that work in Workbench. The Swing login is separate.

## Run on Windows

From the project root with JDK 25, build both modules. The startup test uses an in-memory H2 database.

```powershell
.\parking-backend\mvnw.cmd clean package
```

Start MySQL and run these commands in the same PowerShell window. Enter your MySQL username and password at the prompt. The environment variables last for this session.

```powershell
$dbLogin = Get-Credential -UserName root -Message "MySQL login for parking_db"
$env:SPRING_DATASOURCE_USERNAME = $dbLogin.UserName
$env:SPRING_DATASOURCE_PASSWORD = $dbLogin.GetNetworkCredential().Password
.\parking-backend\mvnw.cmd -pl parking-backend spring-boot:run
```

Run `ParkingHistoryUI.main` in your IDE. Sign in with the existing demo account (`admin` / `admin123`). The history view starts with closed tickets. Select **ALL** under Status to include open tickets.
