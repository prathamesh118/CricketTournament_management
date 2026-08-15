-- ============================================================
--  Cricket Tournament Management System - Database Schema
-- ============================================================

CREATE DATABASE IF NOT EXISTS cricket_tournament;
USE cricket_tournament;

-- ----------------------------
-- 1. TOURNAMENT
-- ----------------------------
CREATE TABLE IF NOT EXISTS tournament (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(150) NOT NULL,
    start_date  DATE,
    end_date    DATE,
    location    VARCHAR(200),
    status      ENUM('UPCOMING','ONGOING','COMPLETED') DEFAULT 'UPCOMING',
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ----------------------------
-- 2. VENUE
-- ----------------------------
CREATE TABLE IF NOT EXISTS venue (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(150) NOT NULL,
    city        VARCHAR(100),
    country     VARCHAR(100),
    capacity    INT,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ----------------------------
-- 3. TEAM
-- ----------------------------
CREATE TABLE IF NOT EXISTS team (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(150) NOT NULL,
    short_name  VARCHAR(10),
    coach       VARCHAR(100),
    home_ground VARCHAR(150),
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ----------------------------
-- 4. PLAYER
-- ----------------------------
CREATE TABLE IF NOT EXISTS player (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(150) NOT NULL,
    team_id         INT,
    role            ENUM('BATSMAN','BOWLER','ALL_ROUNDER','WICKET_KEEPER') NOT NULL,
    batting_style   VARCHAR(50),
    bowling_style   VARCHAR(50),
    nationality     VARCHAR(100),
    age             INT,
    jersey_number   INT,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (team_id) REFERENCES team(id) ON DELETE SET NULL
);

-- ----------------------------
-- 5. MATCH
-- ----------------------------
CREATE TABLE IF NOT EXISTS `match` (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    tournament_id   INT,
    team1_id        INT NOT NULL,
    team2_id        INT NOT NULL,
    venue_id        INT,
    match_date      DATETIME,
    match_type      ENUM('GROUP','QUALIFIER','SEMI_FINAL','FINAL') DEFAULT 'GROUP',
    status          ENUM('SCHEDULED','LIVE','COMPLETED','ABANDONED') DEFAULT 'SCHEDULED',
    winner_id       INT,
    toss_winner_id  INT,
    toss_decision   ENUM('BAT','BOWL'),
    result_summary  VARCHAR(300),
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (tournament_id) REFERENCES tournament(id) ON DELETE SET NULL,
    FOREIGN KEY (team1_id)      REFERENCES team(id),
    FOREIGN KEY (team2_id)      REFERENCES team(id),
    FOREIGN KEY (venue_id)      REFERENCES venue(id) ON DELETE SET NULL,
    FOREIGN KEY (winner_id)     REFERENCES team(id) ON DELETE SET NULL,
    FOREIGN KEY (toss_winner_id)REFERENCES team(id) ON DELETE SET NULL
);

-- ----------------------------
-- 6. SCORECARD
-- ----------------------------
CREATE TABLE IF NOT EXISTS scorecard (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    match_id        INT NOT NULL,
    team_id         INT NOT NULL,
    total_runs      INT DEFAULT 0,
    total_wickets   INT DEFAULT 0,
    total_overs     DECIMAL(4,1) DEFAULT 0.0,
    extras          INT DEFAULT 0,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (match_id) REFERENCES `match`(id) ON DELETE CASCADE,
    FOREIGN KEY (team_id)  REFERENCES team(id)
);

-- ----------------------------
-- 7. POINTS TABLE
-- ----------------------------
CREATE TABLE IF NOT EXISTS points_table (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    tournament_id   INT NOT NULL,
    team_id         INT NOT NULL,
    matches_played  INT DEFAULT 0,
    wins            INT DEFAULT 0,
    losses          INT DEFAULT 0,
    ties            INT DEFAULT 0,
    no_result       INT DEFAULT 0,
    points          INT DEFAULT 0,
    nrr             DECIMAL(6,3) DEFAULT 0.000,
    UNIQUE KEY uq_tourn_team (tournament_id, team_id),
    FOREIGN KEY (tournament_id) REFERENCES tournament(id) ON DELETE CASCADE,
    FOREIGN KEY (team_id)       REFERENCES team(id)
);

-- ----------------------------
-- 8. SQUAD
-- ----------------------------
CREATE TABLE IF NOT EXISTS squad (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    tournament_id   INT NOT NULL,
    team_id         INT NOT NULL,
    player_id       INT NOT NULL,
    squad_role      VARCHAR(50),
    UNIQUE KEY uq_squad (tournament_id, team_id, player_id),
    FOREIGN KEY (tournament_id) REFERENCES tournament(id) ON DELETE CASCADE,
    FOREIGN KEY (team_id)       REFERENCES team(id),
    FOREIGN KEY (player_id)     REFERENCES player(id)
);

-- ----------------------------
-- 9. AWARD
-- ----------------------------
CREATE TABLE IF NOT EXISTS award (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    match_id    INT,
    player_id   INT NOT NULL,
    award_type  VARCHAR(100) NOT NULL,
    description VARCHAR(300),
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (match_id)  REFERENCES `match`(id) ON DELETE SET NULL,
    FOREIGN KEY (player_id) REFERENCES player(id)
);

-- ----------------------------
-- SAMPLE DATA
-- ----------------------------
INSERT INTO tournament (name, start_date, end_date, location, status) VALUES
('IPL 2025',  '2025-03-20', '2025-05-25', 'India',     'UPCOMING'),
('World Cup 2025', '2025-06-01', '2025-07-15', 'England', 'UPCOMING');

INSERT INTO venue (name, city, country, capacity) VALUES
('Wankhede Stadium',   'Mumbai',    'India',   33000),
('Eden Gardens',       'Kolkata',   'India',   66000),
('M. Chinnaswamy',     'Bangalore', 'India',   40000),
('Lords Cricket Ground','London',   'England', 30000);

INSERT INTO team (name, short_name, coach, home_ground) VALUES
('Mumbai Indians',    'MI',  'Mark Boucher', 'Wankhede Stadium'),
('Chennai Super Kings','CSK','Stephen Fleming','M.A. Chidambaram'),
('Royal Challengers', 'RCB', 'Andy Flower',  'M. Chinnaswamy'),
('Kolkata Knight Riders','KKR','Chandrakant Pandit','Eden Gardens');

INSERT INTO player (name, team_id, role, batting_style, bowling_style, nationality, age, jersey_number) VALUES
('Rohit Sharma',    1, 'BATSMAN',       'Right Handed', NULL,            'Indian',      37, 45),
('Hardik Pandya',   1, 'ALL_ROUNDER',   'Right Handed', 'Right Arm Fast','Indian',      30, 33),
('MS Dhoni',        2, 'WICKET_KEEPER', 'Right Handed', NULL,            'Indian',      43,  7),
('Ravindra Jadeja', 2, 'ALL_ROUNDER',   'Left Handed',  'Left Arm Spin', 'Indian',      35,  8),
('Virat Kohli',     3, 'BATSMAN',       'Right Handed', NULL,            'Indian',      36, 18),
('Glenn Maxwell',   3, 'ALL_ROUNDER',   'Right Handed', 'Right Arm Off', 'Australian',  36, 32),
('Andre Russell',   4, 'ALL_ROUNDER',   'Right Handed', 'Right Arm Fast','Jamaican',    36, 12),
('Sunil Narine',    4, 'ALL_ROUNDER',   'Left Handed',  'Right Arm Off', 'Trinidadian', 36, 74);
