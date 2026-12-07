package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_11_12$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_11_12$1()
    {
        super(11, 12);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN summary TEXT NOT NULL DEFAULT \'\'");
        return;
    }
}
