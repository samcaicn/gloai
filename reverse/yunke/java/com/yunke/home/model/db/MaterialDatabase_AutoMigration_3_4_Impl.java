package com.yunke.home.model.db;
final class MaterialDatabase_AutoMigration_3_4_Impl extends androidx.room.migration.Migration {

    public MaterialDatabase_AutoMigration_3_4_Impl()
    {
        super(3, 4);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("ALTER TABLE `interaction_material_table` ADD COLUMN `groupId` INTEGER NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE `interaction_material_table` ADD COLUMN `size` INTEGER NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE `interaction_material_table` ADD COLUMN `keyword` TEXT DEFAULT NULL");
        p1.execSQL("ALTER TABLE `interaction_material_table` ADD COLUMN `fileName` TEXT DEFAULT NULL");
        p1.execSQL("ALTER TABLE `interaction_material_table` ADD COLUMN `order` INTEGER NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE `interaction_material_table` ADD COLUMN `reply` TEXT DEFAULT NULL");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `interaction_material_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        return;
    }
}
