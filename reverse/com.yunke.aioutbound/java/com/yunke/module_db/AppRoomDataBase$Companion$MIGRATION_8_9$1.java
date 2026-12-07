package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_8_9$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_8_9$1()
    {
        super(8, 9);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN call_type  Integer NOT NULL DEFAULT 0");
        return;
    }
}
