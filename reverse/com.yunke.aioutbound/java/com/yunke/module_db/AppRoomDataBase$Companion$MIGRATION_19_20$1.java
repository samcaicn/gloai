package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_19_20$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_19_20$1()
    {
        super(19, 20);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN hang_up_type  Integer NOT NULL DEFAULT 0");
        return;
    }
}
