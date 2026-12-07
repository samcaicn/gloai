package com.yunke.repository.db;
 class AppDB_AutoMigration_39_40_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_39_40_Impl()
    {
        super(39, 40);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `notification_message_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `senderName` TEXT NOT NULL, `messageContent` TEXT NOT NULL, `notificationUserId` INTEGER NOT NULL, `wechatInstanceNumber` INTEGER NOT NULL, `compositeKey` TEXT, `packageName` TEXT, `originalNotificationKey` TEXT, `messageType` INTEGER NOT NULL, `exceptionType` INTEGER NOT NULL, `groupName` TEXT, `receiveTime` INTEGER NOT NULL, `notificationPostTime` INTEGER NOT NULL, `isCloneApp` INTEGER NOT NULL, `userHandle` TEXT, `notificationId` INTEGER NOT NULL, `remark` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, `failCount` INTEGER NOT NULL, `saveState` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_compositeKey` ON `notification_message_table` (`compositeKey`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_notificationUserId` ON `notification_message_table` (`notificationUserId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_wechatInstanceNumber` ON `notification_message_table` (`wechatInstanceNumber`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_senderName` ON `notification_message_table` (`senderName`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_messageType` ON `notification_message_table` (`messageType`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_exceptionType` ON `notification_message_table` (`exceptionType`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_isCloneApp` ON `notification_message_table` (`isCloneApp`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_receiveTime` ON `notification_message_table` (`receiveTime`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_failCount` ON `notification_message_table` (`failCount`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_saveState` ON `notification_message_table` (`saveState`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `notification_message_pending_reply_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `senderName` TEXT NOT NULL, `isCloneApp` INTEGER NOT NULL, `isMatchKeyword` INTEGER NOT NULL, `fuzzyKeywords` TEXT NOT NULL, `exactKeywords` TEXT NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, `msgCount` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_pending_reply_table_userId_senderName_isCloneApp_createTime` ON `notification_message_pending_reply_table` (`userId`, `senderName`, `isCloneApp`, `createTime`)");
        p2.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_notification_message_pending_reply_table_userId_senderName_isCloneApp` ON `notification_message_pending_reply_table` (`userId`, `senderName`, `isCloneApp`)");
        return;
    }
}
