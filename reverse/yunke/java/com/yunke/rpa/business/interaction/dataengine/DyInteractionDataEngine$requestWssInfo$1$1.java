package com.yunke.rpa.business.interaction.dataengine;
final class DyInteractionDataEngine$requestWssInfo$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.q {
    synthetic Object L$0;
    int label;

    public DyInteractionDataEngine$requestWssInfo$1$1(kotlin.coroutines.c p2)
    {
        super(3, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((Throwable) p2), ((kotlin.coroutines.c) p3));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, Throwable p2, kotlin.coroutines.c p3)
    {
        Object v0_0 = new com.yunke.rpa.business.interaction.dataengine.DyInteractionDataEngine$requestWssInfo$1$1;
        v0_0(p3);
        v0_0.L$0 = p2;
        return v0_0.invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_2 = new IllegalStateException;
            v2_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_2;
        } else {
            kotlin.e.b(p3);
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.t(((Throwable) this.L$0), "获取直播wss失败", v0_2);
            return kotlin.l.a;
        }
    }
}
