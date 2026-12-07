package com.yunke.tts.db;
public abstract class TTSCacheDatabase extends androidx.room.RoomDatabase {
    public static final com.yunke.tts.db.TTSCacheDatabase$Companion Companion;
    public static volatile com.yunke.tts.db.TTSCacheDatabase a;
    public static final com.yunke.tts.db.TTSCacheDatabase$Companion$MIGRATION_1_2$1 b;
    public static final com.yunke.tts.db.TTSCacheDatabase$Companion$MIGRATION_2_3$1 c;

    static TTSCacheDatabase()
    {
        com.yunke.tts.db.TTSCacheDatabase.Companion = new com.yunke.tts.db.TTSCacheDatabase$Companion(0);
        com.yunke.tts.db.TTSCacheDatabase.b = new com.yunke.tts.db.TTSCacheDatabase$Companion$MIGRATION_1_2$1();
        com.yunke.tts.db.TTSCacheDatabase.c = new com.yunke.tts.db.TTSCacheDatabase$Companion$MIGRATION_2_3$1();
        return;
    }

    public TTSCacheDatabase()
    {
        return;
    }

    public static final synthetic com.yunke.tts.db.TTSCacheDatabase a()
    {
        return com.yunke.tts.db.TTSCacheDatabase.a;
    }

    public static final synthetic com.yunke.tts.db.TTSCacheDatabase$Companion$MIGRATION_1_2$1 b()
    {
        return com.yunke.tts.db.TTSCacheDatabase.b;
    }

    public static final synthetic com.yunke.tts.db.TTSCacheDatabase$Companion$MIGRATION_2_3$1 c()
    {
        return com.yunke.tts.db.TTSCacheDatabase.c;
    }

    public static final synthetic void d(com.yunke.tts.db.TTSCacheDatabase p0)
    {
        com.yunke.tts.db.TTSCacheDatabase.a = p0;
        return;
    }

    public abstract com.yunke.tts.db.dao.TTSCacheDao e();
}
