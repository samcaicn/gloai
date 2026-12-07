package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_6_7$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_6_7$1()
    {
        super(6, 7);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("\n                    CREATE TABLE IF NOT EXISTS call_record (\n                        _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                        call_id TEXT NOT NULL,\n                        task_id TEXT NOT NULL,\n                        phone TEXT NOT NULL,\n                        customer_id TEXT NOT NULL,\n                        customer_name TEXT NOT NULL,\n                        company TEXT NOT NULL,\n                        content TEXT NOT NULL,\n                        create_time INTEGER NOT NULL,\n                        remark TEXT NOT NULL DEFAULT \'\',\n                        intention TEXT NOT NULL DEFAULT \'\'\n                    )\n                ");
        return;
    }
}
