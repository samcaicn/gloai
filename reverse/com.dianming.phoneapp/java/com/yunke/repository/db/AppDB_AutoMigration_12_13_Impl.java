package com.yunke.repository.db;
 class AppDB_AutoMigration_12_13_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_12_13_Impl()
    {
        super(12, 13);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `input_add_person_tab` (`userId` TEXT NOT NULL, `friendKey` TEXT NOT NULL, `createTime` INTEGER, `state` INTEGER NOT NULL, PRIMARY KEY(`userId`, `friendKey`))");
        return;
    }
}
