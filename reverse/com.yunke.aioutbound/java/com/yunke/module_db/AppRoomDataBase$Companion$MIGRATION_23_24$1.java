package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_23_24$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_23_24$1()
    {
        super(23, 24);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("\n                    CREATE TABLE IF NOT EXISTS wx_queue_item (\n                        _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                        task_id TEXT NOT NULL DEFAULT \'\',\n                        task_sub_id TEXT NOT NULL DEFAULT \'\',\n                        phone TEXT NOT NULL DEFAULT \'\',\n                        customer_name TEXT NOT NULL DEFAULT \'\',\n                        wechat_number TEXT NOT NULL DEFAULT \'\',\n                        action_type TEXT NOT NULL DEFAULT \'\',\n                        group_id TEXT NOT NULL DEFAULT \'\',\n                        script_id_list_json TEXT NOT NULL DEFAULT \'\',\n                        call_action_id TEXT NOT NULL DEFAULT \'\',\n                        create_time INTEGER NOT NULL,\n                        status INTEGER NOT NULL DEFAULT 0,\n                        execute_type INTEGER NOT NULL DEFAULT 0,\n                        remark TEXT NOT NULL DEFAULT \'\'\n                    )\n                ");
        return;
    }
}
