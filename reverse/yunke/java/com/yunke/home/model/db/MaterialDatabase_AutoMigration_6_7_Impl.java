package com.yunke.home.model.db;
final class MaterialDatabase_AutoMigration_6_7_Impl extends androidx.room.migration.Migration {

    public MaterialDatabase_AutoMigration_6_7_Impl()
    {
        super(6, 7);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `interaction_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL DEFAULT 0, `type` INTEGER NOT NULL, `name` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `keyword` TEXT, `order` INTEGER NOT NULL DEFAULT 0, `reply` TEXT, `livePlatform` INTEGER NOT NULL DEFAULT 1)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `interaction_material_voice_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL DEFAULT 0, `interactionMid` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `url` TEXT NOT NULL, `size` INTEGER NOT NULL DEFAULT 0, `fileName` TEXT, `createTime` INTEGER, `type` INTEGER NOT NULL)");
        return;
    }
}
