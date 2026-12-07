package com.yunke.rpa.business;
final class RPAManager$hideDebugWindow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public RPAManager$hideDebugWindow$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.RPAManager$hideDebugWindow$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$hideDebugWindow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            com.yunke.rpa.windows.t0.b();
            try {
                kotlin.l v0_7 = com.yunke.rpa.windows.i.a;
            } catch (kotlin.l v0_2) {
                timber.log.Timber.a.s(v0_2);
                e1.g.i("task_execute_log");
                e1.g.E("task_execute_log");
                com.yunke.rpa.windows.i.a = 0;
                String v1_2 = com.yunke.rpa.windows.f.c;
                if (v1_2 != null) {
                    v1_2.cancel();
                }
                com.yunke.rpa.windows.f.c = 0;
                String v1_3 = com.yunke.rpa.windows.f.a;
                if (v1_3 != null) {
                    v1_3.h();
                }
                e1.g.i("task_execute_suspend");
                e1.g.E("task_execute_suspend");
                com.yunke.rpa.windows.f.a = 0;
                com.yunke.rpa.windows.f.b = 0;
                return kotlin.l.a;
            }
            if (v0_7 == null) {
            } else {
                v0_7.h();
            }
        }
    }
}
