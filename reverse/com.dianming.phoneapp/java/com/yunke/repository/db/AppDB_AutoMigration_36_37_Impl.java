package com.yunke.repository.db;
 class AppDB_AutoMigration_36_37_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_36_37_Impl()
    {
        super(36, 37);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `ai_analysis_history_chats_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `type` TEXT NOT NULL, `thirdUserId` TEXT NOT NULL, `thirdUserNickName` TEXT NOT NULL, `thirdFriendId` TEXT NOT NULL, `thirdFriendNickName` TEXT NOT NULL, `msgType` TEXT NOT NULL, `content` TEXT NOT NULL, `time` INTEGER NOT NULL, `role` TEXT NOT NULL, `uploadStatus` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `idx_user_type_time` ON `ai_analysis_history_chats_table` (`userId`, `type`, `time`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `idx_user_friend_time` ON `ai_analysis_history_chats_table` (`userId`, `thirdFriendId`, `time`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `idx_user_id` ON `ai_analysis_history_chats_table` (`userId`)");
        return;
    }
}
