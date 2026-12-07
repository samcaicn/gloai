package com.yunke.repository.db;
 class AppDB_AutoMigration_28_29_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_28_29_Impl()
    {
        super(28, 29);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `open_more_hosting_setting_model` (`key` TEXT NOT NULL, `taskKey` TEXT NOT NULL, `userId` TEXT NOT NULL, `taskType` TEXT NOT NULL, `taskEntity` TEXT NOT NULL, `sendPeople` TEXT, `updateTime` INTEGER, `eachExecutionInterval` INTEGER, `performRestrictionsEachTime` INTEGER NOT NULL, `maximumDailyLimit` INTEGER NOT NULL, `totalExecutionsTodayNumber` INTEGER NOT NULL, `nowDate` INTEGER, `taskExpirationTime` INTEGER, `chooseAppIndex` INTEGER NOT NULL, `toDayStartNumber` INTEGER NOT NULL, `appId` TEXT NOT NULL, `taskStartType` INTEGER NOT NULL, PRIMARY KEY(`key`))");
        return;
    }
}
