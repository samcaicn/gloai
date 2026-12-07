package com.yunke.tts;
public interface ITTSClient {
    public static final com.yunke.tts.ITTSClient$Companion Companion;

    static ITTSClient()
    {
        com.yunke.tts.ITTSClient.Companion = com.yunke.tts.ITTSClient$Companion.$$INSTANCE;
        return;
    }

    public abstract Object a(String p0, com.yunke.tts.ITTSClient$TTSConfig p1, kotlin.coroutines.c p2);

    public abstract void release();
}
