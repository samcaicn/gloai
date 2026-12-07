package com.yunke.repository.db;
 class AppDB_AutoMigration_47_48_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_47_48_Impl()
    {
        super(47, 48);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `xhs_video_comment_aggregate_chat_table` ADD COLUMN `replyCommentPmContent` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `xhs_video_comment_aggregate_chat_table` ADD COLUMN `replyCommentPmEnabled` INTEGER NOT NULL DEFAULT 0");
        p2.execSQL("ALTER TABLE `xhs_video_comment_aggregate_chat_table` ADD COLUMN `replyCommentPmType` INTEGER NOT NULL DEFAULT 0");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `new_phrasery_hit_log_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `materialId` TEXT NOT NULL, `fieldType` INTEGER NOT NULL, `matchedText` TEXT NOT NULL, `messageDigest` TEXT NOT NULL, `hitTime` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_hit_log_table_userId` ON `new_phrasery_hit_log_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `new_phrasery_material_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `title` TEXT NOT NULL, `groupId` INTEGER, `groupName` TEXT, `phraseryType` INTEGER, `supportMoments` INTEGER, `materialTimeEnabled` INTEGER NOT NULL, `materialStartTime` TEXT, `materialEndTime` TEXT, `payload` TEXT NOT NULL, `updateTime` TEXT, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_material_table_userId` ON `new_phrasery_material_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `new_phrasery_match_text_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `materialId` TEXT NOT NULL, `fieldType` INTEGER NOT NULL, `text` TEXT NOT NULL, FOREIGN KEY(`materialId`) REFERENCES `new_phrasery_material_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_match_text_table_userId` ON `new_phrasery_match_text_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_match_text_table_materialId` ON `new_phrasery_match_text_table` (`materialId`)");
        return;
    }
}
