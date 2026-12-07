package com.yunke.repository.db;
 class AppDB_AutoMigration_41_42_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_41_42_Impl()
    {
        super(41, 42);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `crash_log_upload_tab` (`dayKey` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `crashCount` INTEGER NOT NULL, `scriptErrorCount` INTEGER NOT NULL, `errorCount` INTEGER NOT NULL, `uploadStatus` INTEGER NOT NULL, `uploadTrigger` INTEGER NOT NULL, `uploadTryCount` INTEGER NOT NULL, `lastUploadTime` INTEGER, `appVersionCode` INTEGER, `appVersionName` TEXT, `deviceModel` TEXT, PRIMARY KEY(`dayKey`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_crash_log_upload_tab_uploadStatus` ON `crash_log_upload_tab` (`uploadStatus`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_crash_log_upload_tab_updatedAt` ON `crash_log_upload_tab` (`updatedAt`)");
        return;
    }
}
