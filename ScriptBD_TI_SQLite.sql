-- ScriptBD_TI_SQLite.sql
-- Proyecto Tiyu - Grupo 03
-- Esquema equivalente a la base de datos Room (SQLite local)

PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    username TEXT NOT NULL,
    password TEXT NOT NULL,
    email TEXT NOT NULL DEFAULT '',
    firebaseUid TEXT NOT NULL DEFAULT ''
);

CREATE UNIQUE INDEX IF NOT EXISTS index_users_username ON users (username);

CREATE TABLE IF NOT EXISTS training_sessions (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    userId INTEGER NOT NULL,
    title TEXT NOT NULL,
    durationMinutes INTEGER NOT NULL,
    distanceKm REAL NOT NULL,
    repetitions INTEGER NOT NULL,
    activityDate TEXT NOT NULL,
    icon TEXT NOT NULL,
    startTimeEpochMs INTEGER NOT NULL DEFAULT 0,
    motionAverage REAL NOT NULL DEFAULT 0,
    FOREIGN KEY(userId) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS daily_metrics (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    userId INTEGER NOT NULL,
    metricDate TEXT NOT NULL,
    distanceKm REAL NOT NULL,
    pushUps INTEGER NOT NULL,
    minutesActive INTEGER NOT NULL,
    FOREIGN KEY(userId) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS index_training_sessions_user_date
    ON training_sessions (userId, activityDate);

CREATE INDEX IF NOT EXISTS index_daily_metrics_user_date
    ON daily_metrics (userId, metricDate);

-- Datos de ejemplo opcionales
-- INSERT INTO users (username, password, email) VALUES ('atleta_demo', '1234', 'atleta@correo.com');
