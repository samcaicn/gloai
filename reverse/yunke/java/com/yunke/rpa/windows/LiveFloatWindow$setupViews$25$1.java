package com.yunke.rpa.windows;
final class LiveFloatWindow$setupViews$25$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $baiduRoomId;
    final synthetic com.yunke.live.databinding.FloatWindowBinding $binding;
    final synthetic String $content;
    final synthetic android.content.Context $context;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;

    public LiveFloatWindow$setupViews$25$1(String p1, String p2, com.yunke.api.live.model.LiveInfo p3, com.yunke.live.databinding.FloatWindowBinding p4, android.content.Context p5, kotlin.coroutines.c p6)
    {
        this.$baiduRoomId = p1;
        this.$content = p2;
        this.$liveInfo = p3;
        this.$binding = p4;
        this.$context = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.rpa.windows.LiveFloatWindow$setupViews$25$1(this.$baiduRoomId, this.$content, this.$liveInfo, this.$binding, this.$context, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$setupViews$25$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.windows.LiveFloatWindow$setupViews$25$1$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            com.yunke.rpa.windows.LiveFloatWindow$setupViews$25$1$1 v1_3 = this.$baiduRoomId;
            android.content.Context v4_1 = this.$content;
            int v5_0 = this.$liveInfo;
            this.label = 1;
            if (com.yunke.rpa.windows.t0.a(com.yunke.rpa.windows.t0.a, v1_3, v4_1, v5_0, this) != v0) {
                String v7_2 = kotlinx.coroutines.x0.c();
                com.yunke.rpa.windows.LiveFloatWindow$setupViews$25$1$1 v1_2 = new com.yunke.rpa.windows.LiveFloatWindow$setupViews$25$1$1(this.$binding, this.$context, 0);
                this.label = 2;
                if (kotlinx.coroutines.g.e(v7_2, v1_2, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p7);
            } else {
                if (v1_1 != 2) {
                    kotlin.l v6_2 = new IllegalStateException;
                    v6_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_2;
                } else {
                    kotlin.e.b(p7);
                }
            }
        }
        return kotlin.l.a;
    }
}
