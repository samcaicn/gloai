package com.yunke.rpa.windows;
final class LiveFloatWindow$startLiveStateObserve$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isLive;
    int label;

    public LiveFloatWindow$startLiveStateObserve$1$1$1(boolean p1, kotlin.coroutines.c p2)
    {
        this.$isLive = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.windows.LiveFloatWindow$startLiveStateObserve$1$1$1(this.$isLive, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$startLiveStateObserve$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Boolean v1_2 = new IllegalStateException;
            v1_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_2;
        } else {
            kotlin.e.b(p2);
            Boolean v1_5 = this.$isLive;
            try {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.windows.t0.m, d4.a.a(v1_5))) {
                    androidx.constraintlayout.widget.ConstraintLayout v2_2 = com.yunke.rpa.windows.t0.c;
                    if (v2_2 != null) {
                        androidx.constraintlayout.widget.ConstraintLayout v2_3 = v2_2.clLive;
                        if (v2_3 != null) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
                            x.c.s(v2_3, (v1_5 ^ 1));
                        }
                    }
                    androidx.constraintlayout.widget.ConstraintLayout v2_4 = com.yunke.rpa.windows.t0.c;
                    if (v2_4 != null) {
                        androidx.constraintlayout.widget.ConstraintLayout v2_5 = v2_4.clLiving;
                        if (v2_5 != null) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_5);
                            x.c.s(v2_5, v1_5);
                        }
                    }
                    com.yunke.rpa.windows.t0.m = d4.a.a(v1_5);
                }
            } catch (Boolean v1_1) {
                timber.log.Timber.a.s(v1_1);
            }
            return kotlin.l.a;
        }
    }
}
