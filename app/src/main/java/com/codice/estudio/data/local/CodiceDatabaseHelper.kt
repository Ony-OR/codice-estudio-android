package com.codice.estudio.data.local

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class CodiceDatabaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    DATABASE_NAME,
    null,
    DATABASE_VERSION
) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE flashcard_progress (
                card_id TEXT PRIMARY KEY,
                unit_id TEXT NOT NULL,
                subject_id TEXT NOT NULL,
                repetitions INTEGER NOT NULL,
                interval_days REAL NOT NULL,
                ease_factor REAL NOT NULL,
                lapses INTEGER NOT NULL,
                next_review_at INTEGER NOT NULL,
                last_reviewed_at INTEGER NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE question_attempts (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                question_id TEXT NOT NULL,
                unit_id TEXT NOT NULL,
                subject_id TEXT NOT NULL,
                is_correct INTEGER NOT NULL,
                confidence TEXT NOT NULL,
                hints_used INTEGER NOT NULL,
                error_category TEXT NOT NULL,
                timestamp_millis INTEGER NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE error_notebook (
                question_id TEXT PRIMARY KEY,
                unit_id TEXT NOT NULL,
                subject_id TEXT NOT NULL,
                error_category TEXT NOT NULL,
                mistake_count INTEGER NOT NULL,
                illusion_count INTEGER NOT NULL,
                last_mistake_at INTEGER NOT NULL,
                user_note TEXT NOT NULL,
                resolved INTEGER NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE feynman_notes (
                unit_id TEXT PRIMARY KEY,
                explanation_text TEXT NOT NULL,
                matched_keywords INTEGER NOT NULL,
                total_keywords INTEGER NOT NULL,
                self_rating INTEGER NOT NULL,
                updated_at INTEGER NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE unit_reads (
                unit_id TEXT PRIMARY KEY,
                read_at INTEGER NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE study_sessions (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                subject_id TEXT,
                minutes INTEGER NOT NULL,
                mode TEXT NOT NULL,
                date_key TEXT NOT NULL,
                timestamp_millis INTEGER NOT NULL
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE app_prefs (
                pref_key TEXT PRIMARY KEY,
                pref_value TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Migraciones futuras incrementales preservando el progreso del estudiante.
    }

    companion object {
        private const val DATABASE_NAME = "codice_estudio.db"
        private const val DATABASE_VERSION = 1
    }
}
