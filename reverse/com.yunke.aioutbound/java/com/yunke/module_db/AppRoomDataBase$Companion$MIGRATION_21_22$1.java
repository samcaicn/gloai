package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_21_22$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_21_22$1()
    {
        super(21, 22);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN normal_tag TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN ordinary_telephone Integer NOT NULL DEFAULT 0");
        return;
    }
}
