package com.yunke.rpa.windows;
final class LiveFloatWindow$setupViews$5$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LiveFloatWindow$setupViews$5$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.windows.LiveFloatWindow$setupViews$5$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$setupViews$5$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        long v1_2 = this.label;
        if (v1_2 == 0) {
            kotlin.e.b(p6);
            String v6_3 = kotlinx.coroutines.x0.c();
            long v1_0 = new com.yunke.rpa.windows.LiveFloatWindow$setupViews$5$1$1(0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v6_3, v1_0, this) != v0) {
                this.label = 2;
                if (kotlinx.coroutines.DelayKt.b(10000, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p6);
            } else {
                if (v1_2 != 2) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(p6);
                }
            }
        }
        com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
        return kotlin.l.a;
    }
}
