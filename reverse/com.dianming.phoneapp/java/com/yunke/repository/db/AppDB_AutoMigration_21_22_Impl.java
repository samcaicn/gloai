package com.yunke.repository.db;
 class AppDB_AutoMigration_21_22_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_21_22_Impl()
    {
        super(21, 22);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `toker_tiktok_locality_look_history_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uid` TEXT NOT NULL, `key` TEXT NOT NULL, `name` TEXT NOT NULL, `comment` TEXT NOT NULL, `time` TEXT NOT NULL, `likeNumber` TEXT NOT NULL, `collectNumber` TEXT NOT NULL, `commentNumber` TEXT NOT NULL, `shareNumber` TEXT NOT NULL)");
        return;
    }
}
