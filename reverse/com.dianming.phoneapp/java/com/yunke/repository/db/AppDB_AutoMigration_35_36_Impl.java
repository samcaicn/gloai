package com.yunke.repository.db;
 class AppDB_AutoMigration_35_36_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_35_36_Impl()
    {
        super(35, 36);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wechat_video_comment_message_reply_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `status` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_message_reply_table_status` ON `wechat_video_comment_message_reply_table` (`status`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_message_reply_table_userId` ON `wechat_video_comment_message_reply_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wechat_video_comment_aggregate_chat_table` (`chatId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `id` TEXT NOT NULL, `index` INTEGER NOT NULL, `isSend` INTEGER NOT NULL, `sendStatus` INTEGER NOT NULL, `updateTime` INTEGER, `videoName` TEXT NOT NULL, `thirdUserId` TEXT NOT NULL, `thirdUserNickName` TEXT NOT NULL, `thirdFriendId` TEXT NOT NULL, `thirdFriendNickName` TEXT NOT NULL, `comment` TEXT NOT NULL, `privateReply` TEXT, `commentReply` TEXT, `isLike` INTEGER NOT NULL, `isFollow` INTEGER NOT NULL, `failuresNumber` INTEGER NOT NULL, `likeFrequency` INTEGER NOT NULL, `replyFrequency` INTEGER NOT NULL, `followFrequency` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_aggregate_chat_table_userId` ON `wechat_video_comment_aggregate_chat_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_aggregate_chat_table_id` ON `wechat_video_comment_aggregate_chat_table` (`id`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_aggregate_chat_table_isSend` ON `wechat_video_comment_aggregate_chat_table` (`isSend`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_aggregate_chat_table_failuresNumber` ON `wechat_video_comment_aggregate_chat_table` (`failuresNumber`)");
        return;
    }
}
