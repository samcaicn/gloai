package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_22_23$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_22_23$1()
    {
        super(22, 23);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN task_sub_id TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN received_status Integer NOT NULL DEFAULT 0");
        return;
    }
}
