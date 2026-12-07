package com.yunke.repository.db;
 class AppDB_AutoMigration_22_23_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_22_23_Impl()
    {
        super(22, 23);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `toker_tiktok_send_private_history_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uid` TEXT NOT NULL, `key` TEXT NOT NULL, `name` TEXT NOT NULL)");
        return;
    }
}
