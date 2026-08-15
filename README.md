# 🏏 Cricket Tournament Management System

A full-stack Cricket Tournament Management System built using **Spring Boot**, **Spring JDBC**, **MySQL**, and a responsive frontend using **HTML5, CSS3, and JavaScript**.

This application allows administrators and users to manage tournaments, venues, teams, players, matches, squads, scorecards, points tables, and awards with a clean sidebar-based dashboard interface.

---

## 🚀 Features

- **🏆 Tournament Management**: Create, view, update, and delete tournaments (upcoming, ongoing, completed).
- **🏟️ Venue Management**: Maintain stadium/venue details including capacity, city, and country.
- **👥 Team & Player Management**: Add and manage teams, register players, assign jersey numbers, and specify batting/bowling styles.
- **📅 Match Scheduling**: Schedule group, qualifier, semi-final, or final matches between teams at registered venues. Update toss choices and match status (Scheduled, Live, Completed, Abandoned).
- **📊 Scorecard Integration**: Record total runs, wickets, overs, and extras for matches.
- **🏅 Points Table & NRR**: Automated calculations for points, wins, losses, ties, and Net Run Rate (NRR) per tournament.
- **📋 Squad Builder**: Define which players represent which teams in specific tournaments.
- **⭐ Awards**: Track match achievements (e.g., Man of the Match, Player of the Tournament).

---

## 🛠️ Technology Stack

### Backend
- **Framework**: Spring Boot (v3.2.4)
- **Language**: Java 17
- **Database Access**: Spring JDBC (`JdbcTemplate`) & Raw JDBC
- **JSON Parser**: Jackson DataBind
- **Build Tool**: Maven

### Frontend
- **Structure & Layout**: Semantic HTML5 with a sidebar dashboard design
- **Styling**: Modern CSS3 (featuring variables, grid, flexbox, custom scrollbars, and status badges)
- **Interactions**: Vanilla JavaScript for API communication (fetch, async/await), dynamic DOM population, validation toasts, and modal helpers

### Database
- **Engine**: MySQL

---

## 📂 Project Structure

```
dbms_jdbc/
├── Database/
│   └── schema.sql                # MySQL Schema, tables, and sample seed data
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/cricket/
│   │   │   │   ├── CricketApplication.java   # Main entry point
│   │   │   │   ├── controller/               # Spring Web RestControllers
│   │   │   │   ├── dao/                      # Data Access Objects (JDBC logic)
│   │   │   │   ├── model/                    # Entity models
│   │   │   │   ├── service/                  # Business logic services
│   │   │   │   └── util/                     # DBConnection utilities
│   │   │   └── resources/
│   │   │       └── application.properties    # Server & Datasource configurations
│   └── pom.xml                   # Maven dependencies and build plugins
└── frontend/
    ├── app.js                    # Core API requests, toast, & modal scripts
    ├── index.html                # Dashboard / main page
    ├── tournaments.html          # Tournament CRUD panel
    ├── venues.html               # Venues CRUD panel
    ├── teams.html                # Teams CRUD panel
    ├── players.html              # Players CRUD panel
    ├── matches.html              # Match scheduling panel
    ├── squads.html               # Tournament squads setup
    ├── scorecards.html           # Scorecard entry panel
    ├── points.html               # Points table views
    ├── awards.html               # Awards dashboard
    └── style.css                 # Sidebar styling & components UI
```

---

## 🗄️ Database Schema

The database consists of 9 interrelated tables managed under the schema `cricket_tournament`.

```mermaid
erDiagram
    TOURNAMENT ||--o{ MATCH : contains
    TOURNAMENT ||--o{ POINTS-TABLE : updates
    TOURNAMENT ||--o{ SQUAD : assigns
    VENUE ||--o{ MATCH : hosts
    TEAM ||--o{ PLAYER : employs
    TEAM ||--o{ MATCH : competes
    TEAM ||--o{ SCORECARD : records
    PLAYER ||--o{ SQUAD : plays-in
    PLAYER ||--o{ AWARD : receives
    MATCH ||--|| SCORECARD : details
    MATCH ||--o{ AWARD : logs
```

### Main Tables:
1. **`tournament`**: Tracks tournament names, dates, locations, and statuses.
2. **`venue`**: Stores location and capacity info of stadiums.
3. **`team`**: Contains team details (names, coaches, home grounds).
4. **`player`**: Stores player information (age, jersey, role, styles) linked to a team.
5. **`match`**: Schedules matches and links teams, venues, toss details, and the winner.
6. **`scorecard`**: Records match-specific runs, wickets, overs, and extras.
7. **`points_table`**: Dynamically calculates team standing within a tournament.
8. **`squad`**: Intersects tournaments, teams, and players to build squads.
9. **`award`**: Stores honors awarded to players for specific matches.

---

## ⚡ Setup & Installation

### Prerequites
- **Java JDK 17** or higher
- **Maven** (build automation)
- **MySQL Server** (running locally or in a container)

### Step 1: Database Setup
1. Open your MySQL client and run the SQL file:
   ```sql
   SOURCE Database/schema.sql;
   ```
2. By default, the schema will configure the database as `cricket_tournament`.

### Step 2: Configure Backend
1. Open [application.properties](file:///c:/Users/abhan/OneDrive/Desktop/dbms_jdbc/backend/src/main/resources/application.properties) and customize the connection settings:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/cricket_tournament
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```
2. Navigate to the `backend` directory and build the project:
   ```bash
   mvn clean install
   ```
3. Start the Spring Boot application:
   ```bash
   mvn spring-boot:run
   ```
   *The server will start on port `8080` (or the port specified in `application.properties`).*

### Step 3: Run Frontend
1. The frontend communication URL is pre-configured to `http://localhost:8080` in [app.js](file:///c:/Users/abhan/OneDrive/Desktop/dbms_jdbc/frontend/app.js).
2. Simply double-click and open [index.html](file:///c:/Users/abhan/OneDrive/Desktop/dbms_jdbc/frontend/index.html) in any modern web browser or serve it using an extension like VS Code's "Live Server".

---

## 🔌 API Endpoints Reference

| HTTP Method | Endpoint | Description |
|---|---|---|
| **GET** | `/tournaments` | Fetch all tournaments |
| **POST** | `/tournaments` | Create a new tournament |
| **PUT** | `/tournaments/{id}` | Update an existing tournament |
| **DELETE** | `/tournaments/{id}` | Delete a tournament |
| **GET** | `/teams` | Get list of teams |
| **GET** | `/players/team/{teamId}`| Get players registered under a team |
| **GET** | `/matches` | Retrieve all scheduled matches |
| **POST** | `/scorecards` | Create/update match scorecards |
| **GET** | `/points-table/{tournamentId}` | Retrieve current standings of a tournament |
