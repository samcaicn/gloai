package com.yunke.home.model.db;
final class MaterialDatabase_AutoMigration_5_6_Impl extends androidx.room.migration.Migration {

    public MaterialDatabase_AutoMigration_5_6_Impl()
    {
        super(5, 6);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `bgmusic_material_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `materialCount` INTEGER NOT NULL, `voiceDuration` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `bgmusic_material_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `voiceDuration` INTEGER NOT NULL, `order` INTEGER NOT NULL, FOREIGN KEY(`groupId`) REFERENCES `bgmusic_material_group_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_bgmusic_material_table_groupId` ON `bgmusic_material_table` (`groupId`)");
        return;
    }
}
