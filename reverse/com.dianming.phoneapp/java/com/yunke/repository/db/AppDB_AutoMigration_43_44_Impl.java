package com.yunke.repository.db;
 class AppDB_AutoMigration_43_44_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_43_44_Impl()
    {
        super(43, 44);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `pending_tasks_table` ADD COLUMN `taskName` TEXT NOT NULL DEFAULT \'\'");
        return;
    }
}
