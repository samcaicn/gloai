package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_7_8$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_7_8$1()
    {
        super(7, 8);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN phone_call_id TEXT NOT NULL DEFAULT \'\'");
        return;
    }
}
