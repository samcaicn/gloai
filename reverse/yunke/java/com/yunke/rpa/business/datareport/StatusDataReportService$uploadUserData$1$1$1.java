package com.yunke.rpa.business.datareport;
final class StatusDataReportService$uploadUserData$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.q {
    synthetic Object L$0;
    int label;

    public StatusDataReportService$uploadUserData$1$1$1(kotlin.coroutines.c p2)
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
        Object v0_0 = new com.yunke.rpa.business.datareport.StatusDataReportService$uploadUserData$1$1$1;
        v0_0(p3);
        v0_0.L$0 = p2;
        return v0_0.invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_2 = new IllegalStateException;
            v3_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_2;
        } else {
            kotlin.e.b(p4);
            IllegalStateException v3_4 = ((Throwable) this.L$0);
            String v0_1 = v3_4.getMessage();
            Object[] v1_1 = new StringBuilder();
            v1_1.append("生成直播间ID失败---");
            v1_1.append(v0_1);
            Object[] v1_3 = new Object[0];
            timber.log.Timber.a.r(v1_1.toString(), v1_3);
            v3_4.printStackTrace();
            return kotlin.l.a;
        }
    }
}
