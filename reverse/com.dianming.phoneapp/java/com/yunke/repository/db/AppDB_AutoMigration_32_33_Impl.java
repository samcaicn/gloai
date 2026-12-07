package com.yunke.repository.db;
 class AppDB_AutoMigration_32_33_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_32_33_Impl()
    {
        super(32, 33);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `daily_execution_frequency_table` ADD COLUMN `searchHourCount` INTEGER NOT NULL DEFAULT 0");
        p2.execSQL("ALTER TABLE `daily_execution_frequency_table` ADD COLUMN `searchBatchCount` INTEGER NOT NULL DEFAULT 0");
        p2.execSQL("ALTER TABLE `functional_frequency_table` ADD COLUMN `addFriendBatchSearchCount` INTEGER NOT NULL DEFAULT 0");
        return;
    }
}
