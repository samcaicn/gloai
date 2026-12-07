package com.yunke.rpa.windows;
final class LivingWarningWindow$stopLiveWhenTimeout$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $timeout;
    int label;

    public LivingWarningWindow$stopLiveWhenTimeout$1(long p1, kotlin.coroutines.c p3)
    {
        this.$timeout = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.windows.LivingWarningWindow$stopLiveWhenTimeout$1(this.$timeout, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LivingWarningWindow$stopLiveWhenTimeout$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            long v3_4 = this.$timeout;
            String v1_3 = new StringBuilder();
            v1_3.append(v3_4);
            v1_3.append(" ms后不处理结束进程");
            long v3_2 = new Object[0];
            timber.log.Timber.a.a(v1_3.toString(), v3_2);
            long v3_3 = this.$timeout;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(v3_3, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        com.yunke.rpa.windows.v0.a();
        kotlin.l v5_3 = com.yunke.rpa.windows.v0.d;
        if (v5_3 != null) {
            com.yunke.rpa.business.scripts.c.d(v5_3, new com.yunke.rpa.windows.LivingWarningWindow$stopLiveWhenTimeout$1$1$1(v5_3));
        }
        return kotlin.l.a;
    }
}
