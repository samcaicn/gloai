package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_17_18$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_17_18$1()
    {
        super(17, 18);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_task_customer ADD COLUMN initiate_remark TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE call_task_customer ADD COLUMN receive_remark  TEXT NOT NULL DEFAULT \'\'");
        return;
    }
}
