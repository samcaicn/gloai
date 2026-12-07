package com.yunke.repository.db;
 class AppDB_AutoMigration_18_19_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_18_19_Impl()
    {
        super(18, 19);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `ai_sns_interaction_model` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `md5` TEXT NOT NULL, `wxNickName` TEXT NOT NULL, `content` TEXT NOT NULL, `createTime` INTEGER, `reply` TEXT NOT NULL, `like` TEXT NOT NULL, `replyTime` INTEGER, `status` TEXT NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_ai_sns_interaction_model_userId_md5` ON `ai_sns_interaction_model` (`userId`, `md5`)");
        return;
    }
}
