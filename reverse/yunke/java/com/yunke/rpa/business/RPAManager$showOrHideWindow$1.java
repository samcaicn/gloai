package com.yunke.rpa.business;
final class RPAManager$showOrHideWindow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $errorText;
    final synthetic boolean $isSuccess;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;

    public RPAManager$showOrHideWindow$1(boolean p1, com.yunke.api.live.model.LiveInfo p2, String p3, kotlin.coroutines.c p4)
    {
        this.$isSuccess = p1;
        this.$liveInfo = p2;
        this.$errorText = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.RPAManager$showOrHideWindow$1(this.$isSuccess, this.$liveInfo, this.$errorText, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$showOrHideWindow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            String v3_4 = new IllegalStateException;
            v3_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_4;
        } else {
            kotlin.e.b(p4);
            if (!this.$isSuccess) {
                try {
                    com.yunke.base.YKAppContext v4_1 = com.yunke.rpa.windows.i.a;
                } catch (com.yunke.base.YKAppContext v4_2) {
                    timber.log.Timber.a.s(v4_2);
                    e1.g.i("task_execute_log");
                    e1.g.E("task_execute_log");
                    com.yunke.rpa.windows.i.a = 0;
                    com.yunke.rpa.windows.f.d(com.yunke.base.YKAppContext.Companion.getContext(), this.$liveInfo, this.$errorText);
                }
                if (v4_1 == null) {
                } else {
                    v4_1.h();
                }
            } else {
                try {
                    String v3_2 = com.yunke.rpa.windows.i.a;
                } catch (String v3_3) {
                    timber.log.Timber.a.s(v3_3);
                    e1.g.i("task_execute_log");
                    e1.g.E("task_execute_log");
                    com.yunke.rpa.windows.i.a = 0;
                    String v3_5 = com.yunke.rpa.windows.f.c;
                    if (v3_5 != null) {
                        v3_5.cancel();
                    }
                    com.yunke.rpa.windows.f.c = 0;
                    String v3_6 = com.yunke.rpa.windows.f.a;
                    if (v3_6 != null) {
                        v3_6.h();
                    }
                    e1.g.i("task_execute_suspend");
                    e1.g.E("task_execute_suspend");
                    com.yunke.rpa.windows.f.a = 0;
                    com.yunke.rpa.windows.f.b = 0;
                }
                if (v3_2 == null) {
                } else {
                    v3_2.h();
                }
            }
            return kotlin.l.a;
        }
    }
}
