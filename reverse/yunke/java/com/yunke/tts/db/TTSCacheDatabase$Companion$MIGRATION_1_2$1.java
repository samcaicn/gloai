package com.yunke.tts.db;
public final class TTSCacheDatabase$Companion$MIGRATION_1_2$1 extends androidx.room.migration.Migration {

    public TTSCacheDatabase$Companion$MIGRATION_1_2$1()
    {
        super(1, 2);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "db");
        p1.execSQL("ALTER TABLE tts_cache ADD COLUMN task_id TEXT NOT NULL DEFAULT \'\'");
        p1.execSQL("CREATE INDEX IF NOT EXISTS index_tts_cache_task_id ON tts_cache(task_id)");
        return;
    }
}
