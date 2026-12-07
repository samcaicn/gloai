package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_3_4$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_3_4$1()
    {
        super(3, 4);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("\n                    CREATE TABLE IF NOT EXISTS script_group (\n                        _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                        name TEXT NOT NULL,\n                        create_time INTEGER NOT NULL,\n                        server_id INTEGER NOT NULL DEFAULT 0,\n                        status INTEGER NOT NULL DEFAULT 0,\n                        remark TEXT NOT NULL DEFAULT \'\',\n                        position INTEGER NOT NULL DEFAULT 0\n                    )\n                ");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_script_group_name` ON script_group (`name`)");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_script_group_server_id` ON script_group (`server_id`)");
        p1.execSQL("\n                    CREATE TABLE IF NOT EXISTS script_record (\n                        _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                        script_id INTEGER NOT NULL,\n                        server_id INTEGER NOT NULL,\n                        type INTEGER NOT NULL,\n                        path TEXT NOT NULL,\n                        text_content TEXT NOT NULL DEFAULT \'\',\n                        create_time INTEGER NOT NULL,\n                        status INTEGER NOT NULL DEFAULT 0,\n                        remark TEXT NOT NULL DEFAULT \'\',\n                        position INTEGER NOT NULL DEFAULT 0\n                    )\n                ");
        p1.execSQL("\n                    CREATE TABLE IF NOT EXISTS script_list (\n                        _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                        group_id INTEGER NOT NULL,\n                        create_time INTEGER NOT NULL,\n                        server_id INTEGER NOT NULL DEFAULT 0,\n                        status INTEGER NOT NULL DEFAULT 0,\n                        remark TEXT NOT NULL DEFAULT \'\',\n                        position INTEGER NOT NULL DEFAULT 0\n                    )\n                ");
        return;
    }
}
