package com.yunke.repository.db;
 class AppDB_AutoMigration_37_38_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_37_38_Impl()
    {
        super(37, 38);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `wechat_video_comment_aggregate_chat_table` ADD COLUMN `msgId` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `tiktok_video_comment_aggregate_chat_table` (`chatId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `id` TEXT NOT NULL, `msgId` TEXT NOT NULL DEFAULT \'\', `index` INTEGER NOT NULL, `isSend` INTEGER NOT NULL, `sendStatus` INTEGER NOT NULL, `updateTime` INTEGER, `videoName` TEXT NOT NULL, `thirdUserId` TEXT NOT NULL, `thirdUserNickName` TEXT NOT NULL, `thirdFriendId` TEXT NOT NULL, `thirdFriendNickName` TEXT NOT NULL, `comment` TEXT NOT NULL, `privateReply` TEXT, `commentReply` TEXT, `isLike` INTEGER NOT NULL, `isFollow` INTEGER NOT NULL, `oneClickLeadStatus` INTEGER NOT NULL, `businessToolStatus` INTEGER NOT NULL, `businessToolName` TEXT NOT NULL, `failuresNumber` INTEGER NOT NULL, `likeFrequency` INTEGER NOT NULL, `replyFrequency` INTEGER NOT NULL, `followFrequency` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_aggregate_chat_table_userId` ON `tiktok_video_comment_aggregate_chat_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_aggregate_chat_table_id` ON `tiktok_video_comment_aggregate_chat_table` (`id`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_aggregate_chat_table_isSend` ON `tiktok_video_comment_aggregate_chat_table` (`isSend`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_aggregate_chat_table_failuresNumber` ON `tiktok_video_comment_aggregate_chat_table` (`failuresNumber`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wechat_room_msg_all` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `msgId` TEXT NOT NULL, `roomId` TEXT NOT NULL, `roomName` TEXT NOT NULL, `sendId` TEXT NOT NULL, `sendName` TEXT NOT NULL, `content` TEXT NOT NULL, `contentReply` TEXT NOT NULL, `isSend` INTEGER NOT NULL, `time` INTEGER NOT NULL)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `tiktok_video_comment_message_reply_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `status` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_message_reply_table_status` ON `tiktok_video_comment_message_reply_table` (`status`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_message_reply_table_userId` ON `tiktok_video_comment_message_reply_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `_new_aggregate_chat_table` (`chatId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT, `id` TEXT, `pushType` TEXT NOT NULL, `friendType` INTEGER, `wechatType` INTEGER, `logId` TEXT NOT NULL, `msgId` TEXT NOT NULL DEFAULT \'\', `isSend` INTEGER NOT NULL, `sendStatus` INTEGER NOT NULL, `updateTime` INTEGER, `failuresNumber` INTEGER NOT NULL, `isOnlyAuto` INTEGER NOT NULL, `cusWxId` TEXT, `cusWxAlias` TEXT, `cusPhone` TEXT, `cusRemark` TEXT, `cusNickName` TEXT, `userWxId` TEXT, `userWxAlias` TEXT, `userWxName` TEXT, `msgContentList` TEXT, `index` INTEGER NOT NULL)");
        p2.execSQL("INSERT INTO `_new_aggregate_chat_table` (`chatId`,`index`,`updateTime`,`userId`,`cusNickName`,`cusPhone`,`msgContentList`,`pushType`,`wechatType`,`cusWxId`,`cusWxAlias`,`friendType`,`failuresNumber`,`userWxName`,`userWxAlias`,`userWxId`,`logId`,`isSend`,`sendStatus`,`id`,`cusRemark`,`isOnlyAuto`) SELECT `chatId`,`index`,`updateTime`,`userId`,`cusNickName`,`cusPhone`,`msgContentList`,`pushType`,`wechatType`,`cusWxId`,`cusWxAlias`,`friendType`,`failuresNumber`,`userWxName`,`userWxAlias`,`userWxId`,`logId`,`isSend`,`sendStatus`,`id`,`cusRemark`,`isOnlyAuto` FROM `aggregate_chat_table`");
        p2.execSQL("DROP TABLE `aggregate_chat_table`");
        p2.execSQL("ALTER TABLE `_new_aggregate_chat_table` RENAME TO `aggregate_chat_table`");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_isSend` ON `aggregate_chat_table` (`isSend`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_userId` ON `aggregate_chat_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_id` ON `aggregate_chat_table` (`id`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_pushType` ON `aggregate_chat_table` (`pushType`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_failuresNumber` ON `aggregate_chat_table` (`failuresNumber`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_isOnlyAuto` ON `aggregate_chat_table` (`isOnlyAuto`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_msgId` ON `aggregate_chat_table` (`msgId`)");
        return;
    }
}
