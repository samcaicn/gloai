package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_26_27$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_26_27$1()
    {
        super(26, 27);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("\n                    CREATE TABLE IF NOT EXISTS no_ai_call (\n                        _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                        phone TEXT NOT NULL DEFAULT \'\',\n                        start_time INTEGER NOT NULL DEFAULT 0,\n                        end_time INTEGER NOT NULL DEFAULT 0\n                    )\n                ");
        return;
    }
}
