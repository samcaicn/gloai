package com.yunke.home.model.db.livetask;
final class LiveTaskDatabase_AutoMigration_4_5_Impl extends androidx.room.migration.Migration {

    public LiveTaskDatabase_AutoMigration_4_5_Impl()
    {
        super(4, 5);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_info` (`taskId` INTEGER NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `status` INTEGER NOT NULL, `livePlatform` INTEGER NOT NULL, `content` TEXT NOT NULL, PRIMARY KEY(`taskId`))");
        return;
    }
}
