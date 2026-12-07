package com.yunke.rpa.model.db;
final class LiveDatabase_AutoMigration_5_6_Impl extends androidx.room.migration.Migration {

    public LiveDatabase_AutoMigration_5_6_Impl()
    {
        super(5, 6);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("ALTER TABLE `live_barrage_table` ADD COLUMN `msgKey` TEXT DEFAULT NULL");
        p1.execSQL("ALTER TABLE `live_barrage_table` ADD COLUMN `msgType` INTEGER DEFAULT NULL");
        return;
    }
}
