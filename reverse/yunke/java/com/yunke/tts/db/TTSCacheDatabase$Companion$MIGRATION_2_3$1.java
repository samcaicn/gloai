package com.yunke.tts.db;
public final class TTSCacheDatabase$Companion$MIGRATION_2_3$1 extends androidx.room.migration.Migration {

    public TTSCacheDatabase$Companion$MIGRATION_2_3$1()
    {
        super(2, 3);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "db");
        p1.execSQL("ALTER TABLE tts_cache ADD COLUMN speaker_version TEXT");
        return;
    }
}
