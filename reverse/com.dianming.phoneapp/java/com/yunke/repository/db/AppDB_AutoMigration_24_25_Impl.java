package com.yunke.repository.db;
 class AppDB_AutoMigration_24_25_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_24_25_Impl()
    {
        super(24, 25);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `xiao_hong_shu_avatar_table` (`tiktokId` TEXT NOT NULL, `imgPath` TEXT NOT NULL, `url` TEXT NOT NULL, `createTime` INTEGER, `uploadTime` INTEGER, PRIMARY KEY(`tiktokId`))");
        return;
    }
}
