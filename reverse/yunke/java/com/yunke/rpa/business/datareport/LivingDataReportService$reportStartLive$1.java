package com.yunke.rpa.business.datareport;
final class LivingDataReportService$reportStartLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $taskId;
    int label;
    final synthetic com.yunke.rpa.business.datareport.d this$0;

    public LivingDataReportService$reportStartLive$1(com.yunke.rpa.business.datareport.d p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.datareport.LivingDataReportService$reportStartLive$1(this.this$0, this.$taskId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.datareport.LivingDataReportService$reportStartLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.datareport.c v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p5);
            String v5_5 = this.this$0.c;
            com.yunke.rpa.business.datareport.c v1_5 = this.$taskId;
            this.label = 1;
            p5 = v5_5.s(v1_5);
            if (p5 != v0) {
                String v5_2 = kotlinx.coroutines.flow.e.f(((kotlinx.coroutines.flow.c) p5), new com.yunke.rpa.business.datareport.LivingDataReportService$reportStartLive$1$1(0));
                com.yunke.rpa.business.datareport.c v1_4 = new com.yunke.rpa.business.datareport.c(this.this$0);
                this.label = 2;
                if (v5_2.collect(v1_4, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p5);
            } else {
                if (v1_2 != 2) {
                    kotlin.l v4_2 = new IllegalStateException;
                    v4_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_2;
                } else {
                    kotlin.e.b(p5);
                }
            }
        }
        return kotlin.l.a;
    }
}
