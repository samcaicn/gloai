package com.yunke.base.utils;
final class ScreenCaptureUtils$captureScreen$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    int label;

    public ScreenCaptureUtils$captureScreen$2(android.content.Context p1, kotlin.coroutines.c p2)
    {
        this.$context = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.base.utils.ScreenCaptureUtils$captureScreen$2(this.$context, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.base.utils.ScreenCaptureUtils$captureScreen$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            String v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            String v2_2 = com.yunke.base.utils.q.a;
            String v1_1 = v2_2.c(this.$context);
            if (v1_1 != null) {
                return v2_2.e(v1_1);
            } else {
                return 0;
            }
        }
    }
}
