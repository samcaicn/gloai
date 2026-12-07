package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$addVideoLayer$1$onSurfaceTextureCreated$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.view.Surface $surface;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$addVideoLayer$1$onSurfaceTextureCreated$1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1, android.view.Surface p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$surface = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$addVideoLayer$1$onSurfaceTextureCreated$1(this.this$0, this.$surface, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$addVideoLayer$1$onSurfaceTextureCreated$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            String v2_1 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.s0(this.this$0);
            if (v2_1 != null) {
                v2_1.setVideoSurface(this.$surface);
            }
            return kotlin.l.a;
        }
    }
}
