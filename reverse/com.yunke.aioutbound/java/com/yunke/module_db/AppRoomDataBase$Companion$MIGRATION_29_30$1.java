package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_29_30$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_29_30$1()
    {
        super(29, 30);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE script_group ADD COLUMN call_type INTEGER NOT NULL DEFAULT 1");
        p1.execSQL("ALTER TABLE script_list ADD COLUMN call_type INTEGER NOT NULL DEFAULT 1");
        p1.execSQL("ALTER TABLE script_record ADD COLUMN call_type INTEGER NOT NULL DEFAULT 1");
        p1.execSQL("ALTER TABLE script_tag ADD COLUMN call_type INTEGER NOT NULL DEFAULT 1");
        p1.execSQL("DROP INDEX IF EXISTS `index_script_group_name`");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_script_group_name_call_type` ON script_group (`name`, `call_type`)");
        p1.execSQL("DROP INDEX IF EXISTS `index_script_tag_name`");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_script_tag_name_call_type` ON script_tag (`name`, `call_type`)");
        return;
    }
}
