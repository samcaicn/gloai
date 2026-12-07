package com.yunke.rpa.business.datareport;
final class StatusDataReportService$uploadEnd$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.datareport.h this$0;

    public StatusDataReportService$uploadEnd$1(com.yunke.rpa.business.datareport.h p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.datareport.StatusDataReportService$uploadEnd$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.datareport.StatusDataReportService$uploadEnd$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.data.h v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p7);
            String v7_4 = this.this$0;
            com.yunke.rpa.data.h v1_1 = v7_4.c;
            String v4 = v7_4.f;
            String v5 = "";
            if (v4 == null) {
                v4 = "";
            }
            String v7_1 = v7_4.e;
            if (v7_1 != null) {
                v5 = v7_1;
            }
            com.yunke.rpa.model.UpdateLiveStatusRequest v3_0 = new com.yunke.rpa.model.UpdateLiveStatusRequest(v4, v5, "0");
            this.label = 1;
            if (v1_1.f(v3_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                Object v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
            }
        }
        return kotlin.l.a;
    }
}
