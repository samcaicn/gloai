package com.yunke.tts.db;
public final class TTSPhraseDatabase$Companion {

    private TTSPhraseDatabase$Companion()
    {
        return;
    }

    public synthetic TTSPhraseDatabase$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    private final com.yunke.tts.db.TTSPhraseDatabase buildDatabase(android.content.Context p2)
    {
        com.yunke.tts.db.TTSPhraseDatabase v1_0 = p2.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "getApplicationContext(...)");
        return ((com.yunke.tts.db.TTSPhraseDatabase) androidx.room.Room.databaseBuilder(v1_0, com.yunke.tts.db.TTSPhraseDatabase, "yk_tts_phrase.db").fallbackToDestructiveMigration().build());
    }

    public final com.yunke.tts.db.TTSPhraseDatabase get(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.tts.db.TTSPhraseDatabase v0_3 = com.yunke.tts.db.TTSPhraseDatabase.a();
        if (v0_3 != null) {
            return v0_3;
        } else {
            try {
                com.yunke.tts.db.TTSPhraseDatabase v0_2 = com.yunke.tts.db.TTSPhraseDatabase.a();
            } catch (android.content.Context v3_2) {
                throw v3_2;
            }
            if (v0_2 == null) {
                android.content.Context v3_1 = p3.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getApplicationContext(...)");
                v0_2 = com.yunke.tts.db.TTSPhraseDatabase.Companion.buildDatabase(v3_1);
                com.yunke.tts.db.TTSPhraseDatabase.b(v0_2);
            }
            return v0_2;
        }
    }
}
