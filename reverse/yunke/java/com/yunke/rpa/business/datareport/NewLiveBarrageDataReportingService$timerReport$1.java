package com.yunke.rpa.business.datareport;
final class NewLiveBarrageDataReportingService$timerReport$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.datareport.e this$0;

    public NewLiveBarrageDataReportingService$timerReport$1(com.yunke.rpa.business.datareport.e p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$timerReport$1 v0_1 = new com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$timerReport$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$timerReport$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlinx.coroutines.m0 v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p7);
            v1_1 = ((kotlinx.coroutines.m0) this.L$0);
            if ((!kotlinx.coroutines.n0.e(v1_1)) || (!this.this$0.d)) {
                return kotlin.l.a;
            } else {
                this.L$0 = v1_1;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(3000, this) != v0) {
                    Object v7_6 = this.this$0;
                    this.L$0 = v1_1;
                    this.label = 2;
                    if (com.yunke.rpa.business.datareport.e.b(v7_6, this) == v0) {
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p7);
            } else {
                if (v1_3 != 2) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p7);
                }
            }
        }
        return v0;
    }
}
