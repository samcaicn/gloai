package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_27_28$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_27_28$1()
    {
        super(27, 28);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("UPDATE call_record SET call_type = CASE call_type WHEN 1 THEN 2 WHEN 0 THEN 1 ELSE call_type END");
        return;
    }
}
