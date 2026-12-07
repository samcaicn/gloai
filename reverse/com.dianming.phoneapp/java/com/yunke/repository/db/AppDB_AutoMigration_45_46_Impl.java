package com.yunke.repository.db;
 class AppDB_AutoMigration_45_46_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_45_46_Impl()
    {
        super(45, 46);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `task_windows_table` ADD COLUMN `taskTypeQ` TEXT NOT NULL DEFAULT \'1\'");
        return;
    }
}
