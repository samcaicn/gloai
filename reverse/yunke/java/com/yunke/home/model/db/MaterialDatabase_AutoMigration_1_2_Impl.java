package com.yunke.home.model.db;
final class MaterialDatabase_AutoMigration_1_2_Impl extends androidx.room.migration.Migration {

    public MaterialDatabase_AutoMigration_1_2_Impl()
    {
        super(1, 2);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `paster_material_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `materialSceneCount` INTEGER NOT NULL, `materialPasterCount` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `paster_material_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL, `pasterName` TEXT NOT NULL, `endShowFilePath` TEXT NOT NULL, `endShowFileName` TEXT NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `fileContentName` TEXT NOT NULL, `fileContentPath` TEXT NOT NULL, `fileContentJson` TEXT NOT NULL, `fileBgName` TEXT NOT NULL, `fileBgPath` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `materialPasterCount` INTEGER NOT NULL, `materialJson` TEXT NOT NULL, `order` INTEGER NOT NULL, `changeId` INTEGER NOT NULL, FOREIGN KEY(`groupId`) REFERENCES `paster_material_group_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_paster_material_table_groupId` ON `paster_material_table` (`groupId`)");
        return;
    }
}
