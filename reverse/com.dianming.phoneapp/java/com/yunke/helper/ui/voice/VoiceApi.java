package com.yunke.helper.ui.voice;
public final class VoiceApi {
    public static final com.yunke.helper.ui.voice.VoiceApi a = None;
    public static final String b = "10000";
    public static final int c;

    static VoiceApi()
    {
        com.yunke.helper.ui.voice.VoiceApi.a = new com.yunke.helper.ui.voice.VoiceApi();
        return;
    }

    private VoiceApi()
    {
        return;
    }

    public static synthetic Object d(com.yunke.helper.ui.voice.VoiceApi p0, int p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 10;
        }
        return p0.c(p1, p2, p3);
    }

    public static synthetic Object f(com.yunke.helper.ui.voice.VoiceApi p0, int p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 10;
        }
        return p0.e(p1, p2, p3);
    }

    public final Object a(retrofit2.Call p1, kotlin.coroutines.Continuation p2)
    {
        return com.yunke.helper.utils.CallAwaitKt.awaitBody(p1, p2);
    }

    public final Object b(String p3, kotlin.coroutines.Continuation p4)
    {
        Object v3_3 = com.yunke.common.net.d.with().j0(new com.yunke.common.net.request.SimpleBody().id(p3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "with().deleVoice(SimpleBody().id(id))");
        return this.a(v3_3, p4);
    }

    public final Object c(int p4, int p5, kotlin.coroutines.Continuation p6)
    {
        Object v4_2 = com.yunke.common.net.d.with().u1(new com.yunke.common.net.request.MyVoiceListBody().isCollect("2").pageNum(p4).pageSize(p5));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "with().getVoice(\n       …eSize(pageSize)\n        )");
        return this.a(v4_2, p6);
    }

    public final Object e(int p4, int p5, kotlin.coroutines.Continuation p6)
    {
        Object v4_2 = com.yunke.common.net.d.with().u1(new com.yunke.common.net.request.MyVoiceListBody().voiceType("1").pageNum(p4).pageSize(p5));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "with().getVoice(\n       …eSize(pageSize)\n        )");
        return this.a(v4_2, p6);
    }

    public final Object g(com.yunke.common.net.request.VoiceBody p2, kotlin.coroutines.Continuation p3)
    {
        Object v2_1 = com.yunke.common.net.d.with().O(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "with().saveVoice(body)");
        return this.a(v2_1, p3);
    }

    public final Object h(java.io.File p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.voice.VoiceApi$uploadVoiceFile$2(p4, 0), p5);
    }

    public final Object i(String p2, kotlin.coroutines.Continuation p3)
    {
        Object v2_1 = com.yunke.common.net.d.witchNewWxz().V(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "witchNewWxz().upVoiceFile2(voicePath)");
        return this.a(v2_1, p3);
    }
}
