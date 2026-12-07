package com.yunke.repository.db;
 class AppDB_AutoMigration_26_27_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_26_27_Impl()
    {
        super(26, 27);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `auto_reply_group_table` ADD COLUMN `source` TEXT DEFAULT NULL");
        return;
    }
}
