package com.yunke.repository.db;
 class AppDB_AutoMigration_31_32_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_31_32_Impl()
    {
        super(31, 32);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `pending_tasks_table` ADD COLUMN `superiorLimitTime` INTEGER DEFAULT NULL");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `daily_execution_frequency_table` (`wechatId` TEXT NOT NULL, `type` TEXT NOT NULL, `dayCount` INTEGER NOT NULL, `hourCount` INTEGER NOT NULL, `batchCount` INTEGER NOT NULL, `lastHourTime` INTEGER, `lastDayTime` INTEGER, `lastBatchTime` INTEGER, `updateTime` INTEGER, PRIMARY KEY(`wechatId`, `type`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `rpa_function_table` (`id` INTEGER NOT NULL, `value` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `functional_frequency_table` (`key` TEXT NOT NULL, `addFriendSwitch` INTEGER NOT NULL, `addFriendCountDay` INTEGER NOT NULL, `addFriendCountBatch` INTEGER NOT NULL, `addFriendBatchIntervalLeft` INTEGER NOT NULL, `addFriendBatchIntervalRight` INTEGER NOT NULL, `autoVerifySwitch` INTEGER NOT NULL, `autoVerifyCountDay` INTEGER NOT NULL, `batchMsgSwitch` INTEGER NOT NULL, `batchMsgCountDay` INTEGER NOT NULL, `batchMsgCountHour` INTEGER NOT NULL, `batchMsgIntervalLeft` INTEGER NOT NULL, `batchMsgIntervalRight` INTEGER NOT NULL, `batchMsgReceiverIntervalLeft` INTEGER NOT NULL, `batchMsgReceiverIntervalRight` INTEGER NOT NULL, `assFriendCountDay` INTEGER NOT NULL, `assFriendCountHour` INTEGER NOT NULL, `assFriendIntervalLeft` INTEGER NOT NULL, `assFriendIntervalRight` INTEGER NOT NULL, `friendCircleLikeMaxDay` INTEGER NOT NULL, PRIMARY KEY(`key`))");
        return;
    }
}
