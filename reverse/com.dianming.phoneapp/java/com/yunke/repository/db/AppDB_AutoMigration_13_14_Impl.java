package com.yunke.repository.db;
 class AppDB_AutoMigration_13_14_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_13_14_Impl()
    {
        super(13, 14);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `phone_address_book_table` (`phone` TEXT NOT NULL, `name` TEXT, `state` INTEGER NOT NULL, `createTime` INTEGER, PRIMARY KEY(`phone`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `chat_gpt_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `message` TEXT NOT NULL, `userId` TEXT, `type` INTEGER NOT NULL, `createTime` INTEGER, `key` TEXT NOT NULL)");
        return;
    }
}
