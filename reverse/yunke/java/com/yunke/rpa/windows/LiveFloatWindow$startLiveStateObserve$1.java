package com.yunke.rpa.windows;
final class LiveFloatWindow$startLiveStateObserve$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LiveFloatWindow$startLiveStateObserve$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.windows.LiveFloatWindow$startLiveStateObserve$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$startLiveStateObserve$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.windows.y v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p4);
            String v4_1 = com.yunke.rpa.YKRpaService.Companion.getInstance().subscribeLiveState();
            this.label = 1;
            if (v4_1.collect(com.yunke.rpa.windows.y.a, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p4);
            } else {
                kotlin.KotlinNothingValueException v3_3 = new IllegalStateException;
                v3_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_3;
            }
        }
        kotlin.KotlinNothingValueException v3_2 = new kotlin.KotlinNothingValueException;
        v3_2();
        throw v3_2;
    }
}
