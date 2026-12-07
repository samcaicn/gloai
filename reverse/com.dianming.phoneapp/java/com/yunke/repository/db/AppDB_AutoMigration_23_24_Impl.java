package com.yunke.repository.db;
 class AppDB_AutoMigration_23_24_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_23_24_Impl()
    {
        super(23, 24);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `toker_tiktok_label_history_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `isAuth` INTEGER NOT NULL, `isDefault` INTEGER NOT NULL, `type` INTEGER NOT NULL, `isDelete` INTEGER NOT NULL, `isSort` INTEGER NOT NULL, `materialCount` INTEGER NOT NULL, `isChoose` INTEGER NOT NULL, `chooseType` TEXT NOT NULL)");
        return;
    }
}
