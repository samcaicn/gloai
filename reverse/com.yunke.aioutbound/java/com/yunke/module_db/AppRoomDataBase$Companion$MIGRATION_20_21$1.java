package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_20_21$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_20_21$1()
    {
        super(20, 21);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN next_contact_time TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN tip_type Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN progress Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN submit_status Integer NOT NULL DEFAULT 0");
        return;
    }
}
