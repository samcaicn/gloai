package com.yunke.rpa.model.db;
final class LiveDatabase_AutoMigration_7_8_Impl extends androidx.room.migration.Migration {

    public LiveDatabase_AutoMigration_7_8_Impl()
    {
        super(7, 8);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_single_data_table` (`taskId` INTEGER NOT NULL, `anchorName` TEXT, `startTime` TEXT, `liveDuration` TEXT, `virtualGifts` TEXT, `giftGivers` TEXT, `estimatedIncome` TEXT, `exposureCount` TEXT, `audienceCount` TEXT, `enterRoomRate` TEXT, `commentCount` TEXT, `commentRate` TEXT, `likeCount` TEXT, `likeRate` TEXT, `averageStayTime` TEXT, `followCount` TEXT, `isUpload` INTEGER NOT NULL, `recordTime` INTEGER NOT NULL, PRIMARY KEY(`taskId`))");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_single_data_table_taskId` ON `live_single_data_table` (`taskId`)");
        return;
    }
}
