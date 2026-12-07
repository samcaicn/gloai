package com.yunke.tts.db;
public abstract class TTSPhraseDatabase extends androidx.room.RoomDatabase {
    public static final com.yunke.tts.db.TTSPhraseDatabase$Companion Companion;
    public static volatile com.yunke.tts.db.TTSPhraseDatabase a;

    static TTSPhraseDatabase()
    {
        com.yunke.tts.db.TTSPhraseDatabase.Companion = new com.yunke.tts.db.TTSPhraseDatabase$Companion(0);
        return;
    }

    public TTSPhraseDatabase()
    {
        return;
    }

    public static final synthetic com.yunke.tts.db.TTSPhraseDatabase a()
    {
        return com.yunke.tts.db.TTSPhraseDatabase.a;
    }

    public static final synthetic void b(com.yunke.tts.db.TTSPhraseDatabase p0)
    {
        com.yunke.tts.db.TTSPhraseDatabase.a = p0;
        return;
    }

    public abstract com.yunke.tts.db.dao.TTSPhraseDao c();
}
