package com.yunke.rpa.business.scripts.wechatvideo;
final class WechatVideoErrorHandler$pushSpeakContent$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $roomId;
    int label;

    public WechatVideoErrorHandler$pushSpeakContent$1(com.yunke.api.live.model.LiveInfo p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.$liveInfo = p1;
        this.$roomId = p2;
        this.$content = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$pushSpeakContent$1(this.$liveInfo, this.$roomId, this.$content, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$pushSpeakContent$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_2 = this.label;
        try {
            if (v1_2 == 0) {
                kotlin.e.b(p6);
                Object v6_2;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.$liveInfo.getHumanType(), "baidu")) {
                    v6_2 = 0;
                } else {
                    v6_2 = new com.yunke.rpa.data.b();
                }
                if (v6_2 == null) {
                    kotlin.l v5_3 = this.$content;
                    Object[] v0_3 = new StringBuilder();
                    v0_3.append("pushSpeakContent：");
                    v0_3.append(v5_3);
                    Object[] v0_4 = new Object[0];
                    timber.log.Timber.a.a(v0_3.toString(), v0_4);
                } else {
                    int v1_3 = Integer.parseInt(this.$roomId);
                    String v4 = this.$content;
                    this.label = 1;
                    if (v6_2.c(v1_3, v4, this) != v0_0) {
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (kotlin.l v5_2) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.t(v5_2, "pushSpeakContent error", v0_1);
        }
        return kotlin.l.a;
    }
}
