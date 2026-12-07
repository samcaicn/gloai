package com.yunke.repository.db;
 class AppDB_AutoMigration_19_20_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_19_20_Impl()
    {
        super(19, 20);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `msg_keyword_model` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `combinationMsg` TEXT NOT NULL, `screenshotTime` INTEGER, `roomid` TEXT, `toNickName` TEXT, `userWxNickName` TEXT, `customerWxNickName` TEXT, `message` TEXT NOT NULL, `type` INTEGER NOT NULL, `packageName` TEXT NOT NULL, `keyword` TEXT NOT NULL, `scriptLibraryId` TEXT NOT NULL)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `script_library_content` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` TEXT NOT NULL, `content` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, FOREIGN KEY(`groupId`) REFERENCES `script_library_group`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_script_library_content_groupId` ON `script_library_content` (`groupId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_script_library_content_content` ON `script_library_content` (`content`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `script_library_group` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `name` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `script_library_keys` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` TEXT NOT NULL, `key` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, FOREIGN KEY(`groupId`) REFERENCES `script_library_group`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_script_library_keys_groupId` ON `script_library_keys` (`groupId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_script_library_keys_key` ON `script_library_keys` (`key`)");
        return;
    }
}
