package com.yunke.repository.db;
 class AppDB_AutoMigration_15_16_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_15_16_Impl()
    {
        super(15, 16);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_reply_keywords_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` INTEGER NOT NULL, `accurateWords` TEXT NOT NULL, `fuzzyWords` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_reply_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupName` TEXT NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `wechatLabel` TEXT NOT NULL, `suffix` TEXT NOT NULL, `count` INTEGER NOT NULL, `messageSwitch` INTEGER, `createTime` INTEGER, `updateTime` INTEGER, `sendTime` INTEGER)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_send_friends_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `friendName` TEXT NOT NULL, `sendDate` INTEGER)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_reply_message_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` INTEGER NOT NULL, `message` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        return;
    }
}
