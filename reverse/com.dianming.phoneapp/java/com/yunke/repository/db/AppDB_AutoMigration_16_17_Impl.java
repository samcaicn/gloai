package com.yunke.repository.db;
 class AppDB_AutoMigration_16_17_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_16_17_Impl()
    {
        super(16, 17);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `task_queue_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `taskKey` TEXT NOT NULL, `taskType` TEXT NOT NULL, `taskEntity` TEXT NOT NULL, `sendPeople` TEXT)");
        return;
    }
}
