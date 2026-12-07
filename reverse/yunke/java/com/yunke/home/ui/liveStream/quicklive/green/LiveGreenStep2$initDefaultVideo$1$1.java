package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep2$initDefaultVideo$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $filePath;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 this$0;

    public LiveGreenStep2$initDefaultVideo$1$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$filePath = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$initDefaultVideo$1$1(this.this$0, this.$filePath, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2$initDefaultVideo$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            android.content.Context v0_2 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
            return a3.d.a.a(v0_2, "live_green_video.mp4", this.$filePath);
        }
    }
}
