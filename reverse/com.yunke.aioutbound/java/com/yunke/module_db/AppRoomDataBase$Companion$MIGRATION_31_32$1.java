package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_31_32$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_31_32$1()
    {
        super(31, 32);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE script_record ADD COLUMN clone_path TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE script_record ADD COLUMN clone_duration  INTEGER NOT NULL DEFAULT 0");
        return;
    }
}
