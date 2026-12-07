package com.yunke.repository.db;
 class AppDB_AutoMigration_29_30_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_29_30_Impl()
    {
        super(29, 30);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `aggregate_chat_table` (`chatId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT, `id` TEXT, `pushType` TEXT NOT NULL, `friendType` INTEGER, `wechatType` INTEGER, `logId` TEXT NOT NULL, `isSend` INTEGER NOT NULL, `sendStatus` INTEGER NOT NULL, `updateTime` INTEGER, `failuresNumber` INTEGER NOT NULL, `isOnlyAuto` INTEGER NOT NULL, `cusWxId` TEXT, `cusWxAlias` TEXT, `cusPhone` TEXT, `cusRemark` TEXT, `cusNickName` TEXT, `userWxId` TEXT, `userWxAlias` TEXT, `userWxName` TEXT, `msgContentList` TEXT, `index` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_isSend` ON `aggregate_chat_table` (`isSend`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_userId` ON `aggregate_chat_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_id` ON `aggregate_chat_table` (`id`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_pushType` ON `aggregate_chat_table` (`pushType`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_failuresNumber` ON `aggregate_chat_table` (`failuresNumber`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_isOnlyAuto` ON `aggregate_chat_table` (`isOnlyAuto`)");
        return;
    }
}
