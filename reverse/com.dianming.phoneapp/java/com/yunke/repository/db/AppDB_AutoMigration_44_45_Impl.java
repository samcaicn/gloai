package com.yunke.repository.db;
 class AppDB_AutoMigration_44_45_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_44_45_Impl()
    {
        super(44, 45);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `aggregate_chat_table` ADD COLUMN `sendCompanyName` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `aggregate_chat_table` ADD COLUMN `quoteInfo` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `aggregate_chat_table` ADD COLUMN `sendName` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `aggregate_chat_table` ADD COLUMN `quoteMessageNickName` TEXT NOT NULL DEFAULT \'\'");
        p2.execSQL("ALTER TABLE `aggregate_chat_table` ADD COLUMN `quoteMessageCompanyNickName` TEXT NOT NULL DEFAULT \'\'");
        return;
    }
}
