package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_5_6$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_5_6$1()
    {
        super(5, 6);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE script_record ADD COLUMN duration Integer NOT NULL DEFAULT 0");
        return;
    }
}
