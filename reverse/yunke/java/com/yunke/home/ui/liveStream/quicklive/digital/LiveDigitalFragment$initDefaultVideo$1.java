package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$initDefaultVideo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$initDefaultVideo$1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initDefaultVideo$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initDefaultVideo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v7_4;
        String v0_1;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p7);
            String v7_1 = this.this$0.requireContext().getExternalFilesDir("edit");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_1);
            String v7_2 = v7_1.getAbsolutePath();
            Object v1_1 = new StringBuilder();
            v1_1.append(v7_2);
            v1_1.append("/live_green_video.mp4");
            v7_4 = v1_1.toString();
            if (!new java.io.File(v7_4).exists()) {
                Object v1_6 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initDefaultVideo$1$1 v3_1 = new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initDefaultVideo$1$1(this.this$0, v7_4, 0);
                this.L$0 = v7_4;
                this.label = 1;
                if (kotlinx.coroutines.g.e(v1_6, v3_1, this) != v0_0) {
                    v0_1 = v7_4;
                    v7_4 = v0_1;
                } else {
                    return v0_0;
                }
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                v0_1 = ((String) this.L$0);
                kotlin.e.b(p7);
            }
        }
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.D0(this.this$0, v7_4, 1);
        return kotlin.l.a;
    }
}
