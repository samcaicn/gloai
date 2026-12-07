package com.yunke.repository.db;
 class AppDB_AutoMigration_34_35_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_34_35_Impl()
    {
        super(34, 35);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `message_reply_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `status` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_message_reply_table_status` ON `message_reply_table` (`status`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_message_reply_table_userId` ON `message_reply_table` (`userId`)");
        return;
    }
}
