package com.example.mobileapp.data

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

//Migrates the database from version 1 to version 2
val MIGRATION_1_2 = object : Migration(1, 2) {
    //runs the database changes during migration
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "ALTER TABLE Listing ADD COLUMN isSaved INTEGER NOT NULL DEFAULT 0"
        )
    }
}