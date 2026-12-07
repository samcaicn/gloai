package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_16_17$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_16_17$1()
    {
        super(16, 17);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE prompt ADD COLUMN data_source Integer NOT NULL DEFAULT 0");
        return;
    }
}
