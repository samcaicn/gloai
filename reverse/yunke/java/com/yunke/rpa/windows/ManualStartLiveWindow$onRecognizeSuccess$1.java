package com.yunke.rpa.windows;
final class ManualStartLiveWindow$onRecognizeSuccess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public ManualStartLiveWindow$onRecognizeSuccess$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.windows.ManualStartLiveWindow$onRecognizeSuccess$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.ManualStartLiveWindow$onRecognizeSuccess$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            kotlin.l v1_5 = com.yunke.rpa.windows.y0.c;
            if (v1_5 != null) {
                v1_5.cancel();
            }
            com.yunke.rpa.windows.y0.c = 0;
            try {
                String v2_1 = com.yunke.rpa.windows.y0.a;
            } catch (String v2_2) {
                timber.log.Timber.a.s(v2_2);
                e1.g.i("task_manual_start");
                e1.g.E("task_manual_start");
                com.yunke.rpa.windows.y0.a = 0;
                com.yunke.rpa.windows.y0.b = 0;
                return kotlin.l.a;
            }
            if (v2_1 == null) {
                e1.g.i("task_manual_start");
                e1.g.E("task_manual_start");
                com.yunke.rpa.windows.y0.a = 0;
                com.yunke.rpa.windows.y0.b = 0;
                return kotlin.l.a;
            } else {
                v2_1.h();
                e1.g.i("task_manual_start");
                e1.g.E("task_manual_start");
                com.yunke.rpa.windows.y0.a = 0;
                com.yunke.rpa.windows.y0.b = 0;
                return kotlin.l.a;
            }
        }
    }
}
