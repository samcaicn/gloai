package com.yunke.repository.db;
 class AppDB_AutoMigration_42_43_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_42_43_Impl()
    {
        super(42, 43);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `function_click_statistics_table` (`recordDate` TEXT NOT NULL, `clickType` INTEGER NOT NULL, `userId` TEXT NOT NULL, `functionKey` TEXT NOT NULL, `clickCount` INTEGER NOT NULL, `taskOnSuccess` INTEGER NOT NULL, `taskOnError` INTEGER NOT NULL, `taskOnCancel` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`clickType`, `functionKey`, `recordDate`, `userId`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `task_windows_table` (`userId` TEXT NOT NULL, `taskKey` TEXT NOT NULL, `taskEntityJson` TEXT, `createTime` INTEGER NOT NULL, PRIMARY KEY(`taskKey`, `userId`))");
        return;
    }
}
