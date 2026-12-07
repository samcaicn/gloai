package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_15_16$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_15_16$1()
    {
        super(15, 16);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("\n                    CREATE TABLE IF NOT EXISTS prompt (\n                        _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                        name  TEXT NOT NULL DEFAULT \'\',\n                        content  TEXT NOT NULL DEFAULT \'\',\n                          create_time INTEGER NOT NULL,\n                        remark TEXT NOT NULL DEFAULT \'\'\n                    )\n                ");
        return;
    }
}
