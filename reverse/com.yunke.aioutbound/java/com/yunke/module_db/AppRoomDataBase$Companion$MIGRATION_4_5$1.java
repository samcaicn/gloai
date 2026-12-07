package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_4_5$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_4_5$1()
    {
        super(4, 5);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE script_group ADD COLUMN data_source Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE script_record ADD COLUMN data_source Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE script_tag ADD COLUMN data_source Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE script_list ADD COLUMN data_source Integer NOT NULL DEFAULT 0");
        return;
    }
}
