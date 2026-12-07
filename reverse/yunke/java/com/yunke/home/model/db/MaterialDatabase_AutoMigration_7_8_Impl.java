package com.yunke.home.model.db;
final class MaterialDatabase_AutoMigration_7_8_Impl extends androidx.room.migration.Migration {

    public MaterialDatabase_AutoMigration_7_8_Impl()
    {
        super(7, 8);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `paster_layer_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `paster_layer_config_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pasterName` TEXT NOT NULL, `groupId` INTEGER NOT NULL, `configJson` TEXT NOT NULL, `layerCount` INTEGER NOT NULL, `canvasWidth` INTEGER NOT NULL, `canvasHeight` INTEGER NOT NULL, `ratioType` INTEGER NOT NULL, `thumbnailPath` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        return;
    }
}
