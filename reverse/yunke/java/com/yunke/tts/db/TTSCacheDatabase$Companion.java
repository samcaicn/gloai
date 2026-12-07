package com.yunke.tts.db;
public final class TTSCacheDatabase$Companion {

    private TTSCacheDatabase$Companion()
    {
        return;
    }

    public synthetic TTSCacheDatabase$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    private final com.yunke.tts.db.TTSCacheDatabase buildDatabase(android.content.Context p4)
    {
        com.yunke.tts.db.TTSCacheDatabase v3_0 = p4.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getApplicationContext(...)");
        com.yunke.tts.db.TTSCacheDatabase v3_5 = androidx.room.Room.databaseBuilder(v3_0, com.yunke.tts.db.TTSCacheDatabase, "yk_tts_cache.db");
        int v4_4 = com.yunke.tts.db.TTSCacheDatabase.b();
        com.yunke.tts.db.TTSCacheDatabase$Companion$MIGRATION_2_3$1 v0_0 = com.yunke.tts.db.TTSCacheDatabase.c();
        androidx.room.migration.Migration[] v1_1 = new androidx.room.migration.Migration[2];
        v1_1[0] = v4_4;
        v1_1[1] = v0_0;
        return ((com.yunke.tts.db.TTSCacheDatabase) v3_5.addMigrations(v1_1).fallbackToDestructiveMigration().build());
    }

    public final com.yunke.tts.db.TTSCacheDatabase get(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.tts.db.TTSCacheDatabase v0_3 = com.yunke.tts.db.TTSCacheDatabase.a();
        if (v0_3 != null) {
            return v0_3;
        } else {
            try {
                com.yunke.tts.db.TTSCacheDatabase v0_2 = com.yunke.tts.db.TTSCacheDatabase.a();
            } catch (android.content.Context v3_2) {
                throw v3_2;
            }
            if (v0_2 == null) {
                android.content.Context v3_1 = p3.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getApplicationContext(...)");
                v0_2 = com.yunke.tts.db.TTSCacheDatabase.Companion.buildDatabase(v3_1);
                com.yunke.tts.db.TTSCacheDatabase.d(v0_2);
            }
            return v0_2;
        }
    }
}
