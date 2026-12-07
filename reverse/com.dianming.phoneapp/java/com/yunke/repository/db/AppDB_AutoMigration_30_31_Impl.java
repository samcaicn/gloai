package com.yunke.repository.db;
 class AppDB_AutoMigration_30_31_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_30_31_Impl()
    {
        super(30, 31);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `gpt_chat_history_table` (`id` TEXT NOT NULL, `userId` TEXT, `chat` TEXT, `updateDate` INTEGER, PRIMARY KEY(`id`))");
        return;
    }
}
