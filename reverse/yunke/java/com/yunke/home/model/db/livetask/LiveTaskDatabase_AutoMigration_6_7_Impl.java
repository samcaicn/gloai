package com.yunke.home.model.db.livetask;
final class LiveTaskDatabase_AutoMigration_6_7_Impl extends androidx.room.migration.Migration {

    public LiveTaskDatabase_AutoMigration_6_7_Impl()
    {
        super(6, 7);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("ALTER TABLE `live_info` ADD COLUMN `liveTaskId` TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("ALTER TABLE `task_content` ADD COLUMN `liveTaskId` TEXT NOT NULL DEFAULT \'\'");
        return;
    }
}
