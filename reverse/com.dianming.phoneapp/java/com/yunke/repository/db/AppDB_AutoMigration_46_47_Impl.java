package com.yunke.repository.db;
 class AppDB_AutoMigration_46_47_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_46_47_Impl()
    {
        super(46, 47);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `tiktok_reply_comment_history_table` (`key` TEXT NOT NULL, `userId` TEXT NOT NULL, `authorName` TEXT NOT NULL, `videoDesc` TEXT NOT NULL, `commentNick` TEXT NOT NULL, `commentContent` TEXT NOT NULL, `replyContent` TEXT NOT NULL, `createTime` INTEGER NOT NULL, PRIMARY KEY(`key`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_reply_comment_history_table_userId` ON `tiktok_reply_comment_history_table` (`userId`)");
        return;
    }
}
