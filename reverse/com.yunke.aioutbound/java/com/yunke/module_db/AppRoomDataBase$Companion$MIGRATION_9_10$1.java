package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_9_10$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_9_10$1()
    {
        super(9, 10);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN path TEXT NOT NULL DEFAULT \'\'");
        return;
    }
}
