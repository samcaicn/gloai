package com.yunke.repository.db;
public final class AppDatabaseKt$MIGRATION_48_49$1 extends androidx.room.migration.Migration {

    AppDatabaseKt$MIGRATION_48_49$1()
    {
        super(48, 49);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "database");
        String v0_2 = new java.util.LinkedHashSet();
        String v1_12 = ((java.io.Closeable) p6.query("SELECT name FROM sqlite_master WHERE type=\'table\'"));
        int v2_2 = ((android.database.Cursor) v1_12);
        while (v2_2.moveToNext()) {
            String v3_2 = v2_2.getString(0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "cursor.getString(0)");
            v0_2.add(v3_2);
        }
        kotlin.io.CloseableKt.closeFinally(v1_12, 0);
        if (!v0_2.contains("new_phrasery_material_table")) {
            p6.execSQL("CREATE TABLE IF NOT EXISTS `new_phrasery_material_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `title` TEXT NOT NULL, `groupId` INTEGER, `groupName` TEXT, `phraseryType` INTEGER, `supportMoments` INTEGER, `materialTimeEnabled` INTEGER NOT NULL, `materialStartTime` TEXT, `materialEndTime` TEXT, `payload` TEXT NOT NULL, `updateTime` TEXT, PRIMARY KEY(`id`))");
            p6.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_material_table_userId` ON `new_phrasery_material_table` (`userId`)");
        }
        if (!v0_2.contains("new_phrasery_match_text_table")) {
            p6.execSQL("CREATE TABLE IF NOT EXISTS `new_phrasery_match_text_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `materialId` TEXT NOT NULL, `fieldType` INTEGER NOT NULL, `text` TEXT NOT NULL, FOREIGN KEY(`materialId`) REFERENCES `new_phrasery_material_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            p6.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_match_text_table_userId` ON `new_phrasery_match_text_table` (`userId`)");
            p6.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_match_text_table_materialId` ON `new_phrasery_match_text_table` (`materialId`)");
        }
        if (!v0_2.contains("new_phrasery_hit_log_table")) {
            p6.execSQL("CREATE TABLE IF NOT EXISTS `new_phrasery_hit_log_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `materialId` TEXT NOT NULL, `fieldType` INTEGER NOT NULL, `matchedText` TEXT NOT NULL, `messageDigest` TEXT NOT NULL, `hitTime` INTEGER NOT NULL)");
            p6.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_hit_log_table_userId` ON `new_phrasery_hit_log_table` (`userId`)");
        }
        return;
    }
}
