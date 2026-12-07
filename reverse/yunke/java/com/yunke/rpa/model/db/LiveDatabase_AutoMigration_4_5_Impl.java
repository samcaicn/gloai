package com.yunke.rpa.model.db;
final class LiveDatabase_AutoMigration_4_5_Impl extends androidx.room.migration.Migration {

    public LiveDatabase_AutoMigration_4_5_Impl()
    {
        super(4, 5);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("ALTER TABLE `live_matching_rules_table` ADD COLUMN `replayContent` TEXT DEFAULT NULL");
        return;
    }
}
