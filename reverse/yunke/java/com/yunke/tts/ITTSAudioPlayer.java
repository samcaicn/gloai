package com.yunke.tts;
public interface ITTSAudioPlayer {
    public static final com.yunke.tts.ITTSAudioPlayer$Companion Companion;

    static ITTSAudioPlayer()
    {
        com.yunke.tts.ITTSAudioPlayer.Companion = com.yunke.tts.ITTSAudioPlayer$Companion.$$INSTANCE;
        return;
    }

    public abstract Object a(long p0, kotlin.coroutines.c p1);

    public abstract Object b(long p0, kotlin.coroutines.c p1);

    public abstract Object c(byte[] p0, String p1, kotlin.coroutines.c p2);

    public abstract void d();

    public abstract long getCurrentPosition();

    public abstract void release();

    public abstract void setVolume(float p0);

    public abstract void stop();
}
