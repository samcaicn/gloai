package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$addCameraLayer$1$onSurfaceLayerError$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$addCameraLayer$1$onSurfaceLayerError$1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$addCameraLayer$1$onSurfaceLayerError$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$addCameraLayer$1$onSurfaceLayerError$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            IllegalStateException v1_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_1, "打开摄像头失败，可退出重试");
            return kotlin.l.a;
        }
    }
}
