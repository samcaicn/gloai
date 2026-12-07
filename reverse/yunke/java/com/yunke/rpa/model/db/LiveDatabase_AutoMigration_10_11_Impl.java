package com.yunke.rpa.model.db;
final class LiveDatabase_AutoMigration_10_11_Impl extends androidx.room.migration.Migration {

    public LiveDatabase_AutoMigration_10_11_Impl()
    {
        super(10, 11);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("ALTER TABLE `live_barrage_table` ADD COLUMN `cloudUuid` TEXT DEFAULT NULL");
        return;
    }
}
