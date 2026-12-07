package com.yunke.repository.db;
 class AppDB_AutoMigration_11_12_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_11_12_Impl()
    {
        super(11, 12);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `task_timeout_retry_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `userId` TEXT NOT NULL, `taskType` TEXT, `taskCompleteBodyJson` TEXT, `retryCount` INTEGER, `taskKey` TEXT, `taskFriendKey` TEXT)");
        return;
    }
}
