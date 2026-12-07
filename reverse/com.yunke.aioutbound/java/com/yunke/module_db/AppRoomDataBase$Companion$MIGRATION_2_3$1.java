package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_2_3$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_2_3$1()
    {
        super(2, 3);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE script ADD COLUMN position Integer NOT NULL DEFAULT 0");
        return;
    }
}
