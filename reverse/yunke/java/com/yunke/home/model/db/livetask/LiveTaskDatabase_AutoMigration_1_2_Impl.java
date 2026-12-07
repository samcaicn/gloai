package com.yunke.home.model.db.livetask;
final class LiveTaskDatabase_AutoMigration_1_2_Impl extends androidx.room.migration.Migration {

    public LiveTaskDatabase_AutoMigration_1_2_Impl()
    {
        super(1, 2);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("ALTER TABLE `live_task` ADD COLUMN `isLiveAction` INTEGER NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE `live_task_detail` ADD COLUMN `isAudio` INTEGER NOT NULL DEFAULT 0");
        return;
    }
}
