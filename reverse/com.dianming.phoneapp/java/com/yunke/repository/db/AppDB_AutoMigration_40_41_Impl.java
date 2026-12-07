package com.yunke.repository.db;
 class AppDB_AutoMigration_40_41_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_40_41_Impl()
    {
        super(40, 41);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `tiktok_video_comment_aggregate_chat_table` ADD COLUMN `taskKey` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `xhs_video_comment_aggregate_chat_table` ADD COLUMN `taskKey` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `pending_tasks_table` ADD COLUMN `isGetComment` INTEGER NOT NULL DEFAULT 0");
        p2.execSQL("ALTER TABLE `pending_tasks_table` ADD COLUMN `wechatId` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `notification_message_pending_reply_table` ADD COLUMN `replyId` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `notification_message_pending_reply_table` ADD COLUMN `defReplyId` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `wechat_video_comment_aggregate_chat_table` ADD COLUMN `taskKey` TEXT NOT NULL DEFAULT \'\'");
        return;
    }
}
