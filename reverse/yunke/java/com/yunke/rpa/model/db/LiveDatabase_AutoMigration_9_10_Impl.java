package com.yunke.rpa.model.db;
final class LiveDatabase_AutoMigration_9_10_Impl extends androidx.room.migration.Migration {

    public LiveDatabase_AutoMigration_9_10_Impl()
    {
        super(9, 10);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("ALTER TABLE `live_end_table` ADD COLUMN `dealOrderCount` TEXT DEFAULT NULL");
        return;
    }
}
