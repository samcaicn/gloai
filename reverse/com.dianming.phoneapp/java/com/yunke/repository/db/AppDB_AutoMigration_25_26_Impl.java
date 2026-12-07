package com.yunke.repository.db;
 class AppDB_AutoMigration_25_26_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_25_26_Impl()
    {
        super(25, 26);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `pending_tasks_table` (`taskKey` TEXT NOT NULL, `userId` TEXT NOT NULL, `taskType` TEXT NOT NULL, `taskEntity` TEXT NOT NULL, `sendPeople` TEXT, `updateTime` INTEGER, `taskStatus` TEXT, `failCount` INTEGER NOT NULL, PRIMARY KEY(`taskKey`))");
        return;
    }
}
