package com.yunke.repository.db;
 class AppDB_AutoMigration_17_18_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_17_18_Impl()
    {
        super(17, 18);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `auto_reply_group_table` ADD COLUMN `largeLanguageModel` INTEGER DEFAULT NULL");
        p2.execSQL("ALTER TABLE `auto_reply_group_table` ADD COLUMN `pid` TEXT DEFAULT NULL");
        p2.execSQL("ALTER TABLE `auto_reply_group_table` ADD COLUMN `library` INTEGER DEFAULT NULL");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_reply_keys_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` INTEGER NOT NULL, `matchModel` INTEGER NOT NULL, `key` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_auto_reply_keys_table_userId_key_matchModel` ON `auto_reply_keys_table` (`userId`, `key`, `matchModel`)");
        return;
    }
}
