package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_28_29$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_28_29$1()
    {
        super(28, 29);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_config ADD COLUMN setting_config_new TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE call_config ADD COLUMN type INTEGER DEFAULT 0");
        return;
    }
}
