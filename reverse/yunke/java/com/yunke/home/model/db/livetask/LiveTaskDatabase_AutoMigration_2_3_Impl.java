package com.yunke.home.model.db.livetask;
final class LiveTaskDatabase_AutoMigration_2_3_Impl extends androidx.room.migration.Migration {
    private final androidx.room.migration.AutoMigrationSpec callback;

    public LiveTaskDatabase_AutoMigration_2_3_Impl()
    {
        super(2, 3);
        super.callback = new com.yunke.home.model.db.livetask.LiveTaskDatabase$MyExampleAutoMigration();
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `live_task` ADD COLUMN `livePlatform` INTEGER NOT NULL DEFAULT 1");
        p2.execSQL("ALTER TABLE `live_task` ADD COLUMN `liveTitle` TEXT DEFAULT NULL");
        p2.execSQL("ALTER TABLE `live_task` ADD COLUMN `liveUrl` TEXT DEFAULT NULL");
        p2.execSQL("ALTER TABLE `live_task` ADD COLUMN `type` INTEGER NOT NULL DEFAULT 1");
        p2.execSQL("ALTER TABLE `live_task_detail` ADD COLUMN `transcodeUrl` TEXT DEFAULT NULL");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `_new_live_task` (`taskId` INTEGER NOT NULL, `name` TEXT, `roomCode` TEXT NOT NULL, `roomNumber` TEXT NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `liveRadio` INTEGER NOT NULL, `autoStart` INTEGER NOT NULL, `date` TEXT NOT NULL, `isCreateByUser` INTEGER NOT NULL, `stopByUser` INTEGER NOT NULL, `livePlatform` INTEGER NOT NULL DEFAULT 1, `liveTitle` TEXT, `liveUrl` TEXT, `type` INTEGER NOT NULL DEFAULT 1, PRIMARY KEY(`taskId`))");
        p2.execSQL("INSERT INTO `_new_live_task` (`taskId`,`name`,`roomCode`,`roomNumber`,`startTime`,`endTime`,`duration`,`liveRadio`,`autoStart`,`date`,`isCreateByUser`,`stopByUser`) SELECT `taskId`,`name`,`roomCode`,`roomNumber`,`startTime`,`endTime`,`duration`,`liveRadio`,`autoStart`,`date`,`isCreateByUser`,`stopByUser` FROM `live_task`");
        p2.execSQL("DROP TABLE `live_task`");
        p2.execSQL("ALTER TABLE `_new_live_task` RENAME TO `live_task`");
        this.callback.onPostMigrate(p2);
        return;
    }
}
