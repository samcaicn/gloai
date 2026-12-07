package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep2$initDefaultVideo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 this$0;

    public LiveGreenStep2$initDefaultVideo$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$initDefaultVideo$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$initDefaultVideo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_1;
        String v7_5;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p7);
            String v7_2 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).requireContext().getExternalFilesDir("edit");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2);
            String v7_3 = v7_2.getAbsolutePath();
            Object v1_2 = new StringBuilder();
            v1_2.append(v7_3);
            v1_2.append("/live_green_video.mp4");
            v7_5 = v1_2.toString();
            if (!new java.io.File(v7_5).exists()) {
                Object v1_7 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$initDefaultVideo$1$1 v3_1 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$initDefaultVideo$1$1(this.this$0, v7_5, 0);
                this.L$0 = v7_5;
                this.label = 1;
                if (kotlinx.coroutines.g.e(v1_7, v3_1, this) != v0_0) {
                    v0_1 = v7_5;
                    v7_5 = v0_1;
                } else {
                    return v0_0;
                }
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                v0_1 = ((String) this.L$0);
                kotlin.e.b(p7);
            }
        }
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.k(this.this$0, v7_5, 1);
        return kotlin.l.a;
    }
}
