package com.yunke.repository.db;
 class AppDB_AutoMigration_14_15_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_14_15_Impl()
    {
        super(14, 15);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wxz_config_table` (`config` TEXT NOT NULL, PRIMARY KEY(`config`))");
        return;
    }
}
