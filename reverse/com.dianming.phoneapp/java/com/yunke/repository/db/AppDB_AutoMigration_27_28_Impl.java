package com.yunke.repository.db;
 class AppDB_AutoMigration_27_28_Impl extends androidx.room.migration.Migration {

    public AppDB_AutoMigration_27_28_Impl()
    {
        super(27, 28);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("ALTER TABLE `pending_tasks_table` ADD COLUMN `isCondition` TEXT DEFAULT NULL");
        p2.execSQL("ALTER TABLE `pending_tasks_table` ADD COLUMN `taskTypeQ` TEXT DEFAULT NULL");
        p2.execSQL("ALTER TABLE `pending_tasks_table` ADD COLUMN `executeCount` INTEGER NOT NULL DEFAULT 0");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `app_instance_model` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `categoryName` TEXT NOT NULL, `account` TEXT NOT NULL, `name` TEXT NOT NULL, `avatarUrl` TEXT NOT NULL, `updateTime` INTEGER NOT NULL, `errorType` INTEGER NOT NULL, `index` INTEGER NOT NULL, `select` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_app_instance_model_categoryName` ON `app_instance_model` (`categoryName`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_app_instance_model_account` ON `app_instance_model` (`account`)");
        return;
    }
}
