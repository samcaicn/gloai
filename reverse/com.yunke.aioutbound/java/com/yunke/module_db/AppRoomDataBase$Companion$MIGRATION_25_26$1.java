package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_25_26$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_25_26$1()
    {
        super(25, 26);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_config ADD COLUMN end_time Integer NOT NULL DEFAULT 0");
        return;
    }
}
