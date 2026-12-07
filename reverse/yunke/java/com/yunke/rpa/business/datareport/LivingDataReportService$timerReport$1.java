package com.yunke.rpa.business.datareport;
final class LivingDataReportService$timerReport$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.datareport.d this$0;

    public LivingDataReportService$timerReport$1(com.yunke.rpa.business.datareport.d p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.datareport.LivingDataReportService$timerReport$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.datareport.LivingDataReportService$timerReport$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p8);
            if (this.this$0.g) {
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(5000, this) != v0) {
                    if (com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) {
                        com.yunke.api.home.UserConfigSyncManager v8_10 = this.this$0;
                        this.label = 2;
                        if (com.yunke.rpa.business.datareport.d.a(v8_10, this) != v0) {
                            com.yunke.api.home.UserConfigSyncManager v8_12 = this.this$0;
                            this.label = 3;
                            if (com.yunke.rpa.business.datareport.d.e(v8_12, this) == v0) {
                                return v0;
                            } else {
                                com.yunke.api.home.UserConfigSyncManager v8_2 = this.this$0;
                                int v1_2 = (v8_2.i + 1);
                                v8_2.i = v1_2;
                                if (v1_2 < 12) {
                                } else {
                                    v8_2.i = 0;
                                    com.yunke.api.home.UserConfigSyncManager.a.r();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p8);
            } else {
                if (v1_1 == 2) {
                    kotlin.e.b(p8);
                } else {
                    if (v1_1 != 3) {
                        IllegalStateException v7_1 = new IllegalStateException;
                        v7_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v7_1;
                    } else {
                        kotlin.e.b(p8);
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
