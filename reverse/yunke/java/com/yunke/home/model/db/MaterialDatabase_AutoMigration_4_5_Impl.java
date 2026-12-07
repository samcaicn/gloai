package com.yunke.home.model.db;
final class MaterialDatabase_AutoMigration_4_5_Impl extends androidx.room.migration.Migration {

    public MaterialDatabase_AutoMigration_4_5_Impl()
    {
        super(4, 5);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `keyword_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `createTime` INTEGER)");
        return;
    }
}
