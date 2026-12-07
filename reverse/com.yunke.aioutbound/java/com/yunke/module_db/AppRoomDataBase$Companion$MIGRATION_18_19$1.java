package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_18_19$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_18_19$1()
    {
        super(18, 19);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_task_customer ADD COLUMN additional_notes TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE call_task_customer ADD COLUMN task_id TEXT NOT NULL DEFAULT \'\'");
        return;
    }
}
