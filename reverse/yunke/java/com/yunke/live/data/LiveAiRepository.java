package com.yunke.live.data;
public final class LiveAiRepository {
    public final kotlin.c a;

    public LiveAiRepository()
    {
        this.a = kotlin.d.a(com.yunke.live.data.LiveAiRepository$liveAiApi$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.live.data.a a(com.yunke.live.data.LiveAiRepository p0)
    {
        return p0.e();
    }

    public static synthetic Object d(com.yunke.live.data.LiveAiRepository p1, String p2, String p3, String p4, String p5, String p6, kotlin.coroutines.c p7, int p8, Object p9)
    {
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        return p1.c(p2, p3, p4, p5, p6, p7);
    }

    public final Object b(com.yunke.live.model.response.DigitalChatRequest p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.data.LiveAiRepository$digitalChat$2(this, p4, 0), p5);
    }

    public final Object c(String p10, String p11, String p12, String p13, String p14, kotlin.coroutines.c p15)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.data.LiveAiRepository$digitalChatReply$2(this, p10, p12, p11, p13, p14, 0), p15);
    }

    public final com.yunke.live.data.a e()
    {
        return ((com.yunke.live.data.a) this.a.getValue());
    }
}
