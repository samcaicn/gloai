package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_10_11$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_10_11$1()
    {
        super(10, 11);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN action_id TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN upload_status  Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN call_start_time  Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN call_seconds  Integer NOT NULL DEFAULT 0");
        return;
    }
}
