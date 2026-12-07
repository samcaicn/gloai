package com.yunke.rpa.model.db;
final class LiveDatabase_AutoMigration_8_9_Impl extends androidx.room.migration.Migration {

    public LiveDatabase_AutoMigration_8_9_Impl()
    {
        super(8, 9);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("ALTER TABLE `live_end_table` ADD COLUMN `liveTaskId` TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE `live_end_table` ADD COLUMN `transactionAmount` TEXT DEFAULT NULL");
        p1.execSQL("ALTER TABLE `live_end_table` ADD COLUMN `productExposure` TEXT DEFAULT NULL");
        p1.execSQL("ALTER TABLE `live_end_table` ADD COLUMN `conversionRate` TEXT DEFAULT NULL");
        return;
    }
}
