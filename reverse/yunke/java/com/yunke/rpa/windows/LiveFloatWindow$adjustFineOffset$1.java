package com.yunke.rpa.windows;
final class LiveFloatWindow$adjustFineOffset$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LiveFloatWindow$adjustFineOffset$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.windows.LiveFloatWindow$adjustFineOffset$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$adjustFineOffset$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        long v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        com.yunke.rpa.windows.t0.p(com.yunke.rpa.windows.t0.k);
        return kotlin.l.a;
    }
}
