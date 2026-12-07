package com.yunke.rpa;
final class YKRpaService$showDebugWindow$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isShow;
    int label;

    public YKRpaService$showDebugWindow$1$1(boolean p1, kotlin.coroutines.c p2)
    {
        this.$isShow = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.YKRpaService$showDebugWindow$1$1(this.$isShow, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.YKRpaService$showDebugWindow$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_6 = new IllegalStateException;
            v1_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_6;
        } else {
            kotlin.e.b(p2);
            if (!this.$isShow) {
                com.yunke.rpa.windows.t0.b();
                e1.g.i("task_setting");
                e1.g.E("task_setting");
                com.yunke.rpa.windows.t0.c = 0;
                com.yunke.rpa.windows.t0.m = 0;
                com.yunke.rpa.windows.t0.b = 0;
            } else {
                com.yunke.rpa.windows.t0.g(com.yunke.base.YKAppContext.Companion.getContext());
            }
            return kotlin.l.a;
        }
    }
}
