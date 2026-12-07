package com.yunke.repository.db;
 class AppDB_AutoMigration_20_21_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_20_21_Impl()
    {
        super(20, 21);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `toker_tiktok_avatar_table` (`tiktokId` TEXT NOT NULL, `imgPath` TEXT NOT NULL, `url` TEXT NOT NULL, `createTime` INTEGER, `uploadTime` INTEGER, PRIMARY KEY(`tiktokId`))");
        return;
    }
}
