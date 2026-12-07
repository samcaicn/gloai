package com.yunke.tts;
final class PlaybackController$pendingInterrupts$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    public static final com.yunke.tts.PlaybackController$pendingInterrupts$1 INSTANCE;

    static PlaybackController$pendingInterrupts$1()
    {
        com.yunke.tts.PlaybackController$pendingInterrupts$1.INSTANCE = new com.yunke.tts.PlaybackController$pendingInterrupts$1();
        return;
    }

    public PlaybackController$pendingInterrupts$1()
    {
        super(2);
        return;
    }

    public final Integer invoke(com.yunke.tts.InterruptRequest p1, com.yunke.tts.InterruptRequest p2)
    {
        return Integer.valueOf((p1.h().ordinal() - p2.h().ordinal()));
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((com.yunke.tts.InterruptRequest) p1), ((com.yunke.tts.InterruptRequest) p2));
    }
}
