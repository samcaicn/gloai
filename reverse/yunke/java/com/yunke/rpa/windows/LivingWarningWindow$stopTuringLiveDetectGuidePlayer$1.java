package com.yunke.rpa.windows;
final class LivingWarningWindow$stopTuringLiveDetectGuidePlayer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LivingWarningWindow$stopTuringLiveDetectGuidePlayer$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.windows.LivingWarningWindow$stopTuringLiveDetectGuidePlayer$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LivingWarningWindow$stopTuringLiveDetectGuidePlayer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p1)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v0_5 = new IllegalStateException;
            v0_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v0_5;
        } else {
            kotlin.e.b(p1);
            try {
                kotlin.l v0_6 = com.yunke.rpa.windows.v0.b;
            } catch (kotlin.l v0_2) {
                timber.log.Timber.a.s(v0_2);
                com.yunke.rpa.windows.v0.b = 0;
                return kotlin.l.a;
            }
            if (v0_6 == null) {
                com.yunke.rpa.windows.v0.b = 0;
                return kotlin.l.a;
            } else {
                v0_6.release();
                com.yunke.rpa.windows.v0.b = 0;
                return kotlin.l.a;
            }
        }
    }
}
