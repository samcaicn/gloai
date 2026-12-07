package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_14_15$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_14_15$1()
    {
        super(14, 15);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("DROP TABLE IF EXISTS call_task_customer");
        p1.execSQL("\n                    CREATE TABLE IF NOT EXISTS call_task_customer (\n                        _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                        customer_id  TEXT NOT NULL DEFAULT \'\',\n                        customer_name  TEXT NOT NULL DEFAULT \'\',\n                        company TEXT NOT NULL DEFAULT \'\',\n                        position TEXT NOT NULL DEFAULT \'\',\n                        cell_phone TEXT NOT NULL DEFAULT \'\',\n                        remark TEXT NOT NULL DEFAULT \'\'\n                    )\n                ");
        return;
    }
}
