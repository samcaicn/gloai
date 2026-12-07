package com.yunke.home.model.db.livetask;
final class LiveTaskDatabase_AutoMigration_5_6_Impl extends androidx.room.migration.Migration {

    public LiveTaskDatabase_AutoMigration_5_6_Impl()
    {
        super(5, 6);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `task_content` (`taskId` INTEGER NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `status` INTEGER NOT NULL, `livePlatform` INTEGER NOT NULL, `content` TEXT NOT NULL, PRIMARY KEY(`taskId`))");
        return;
    }
}
