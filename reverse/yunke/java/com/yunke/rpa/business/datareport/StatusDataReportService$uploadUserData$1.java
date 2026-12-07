package com.yunke.rpa.business.datareport;
final class StatusDataReportService$uploadUserData$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.rpa.business.datareport.h this$0;

    public StatusDataReportService$uploadUserData$1(com.yunke.rpa.business.datareport.h p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.business.datareport.StatusDataReportService$uploadUserData$1 v0_1 = new com.yunke.rpa.business.datareport.StatusDataReportService$uploadUserData$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.datareport.StatusDataReportService$uploadUserData$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        com.yunke.rpa.business.datareport.h v1_5;
        com.yunke.rpa.business.datareport.h v3_0;
        com.yunke.rpa.business.datareport.h v1_2;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.datareport.h v1_3 = this.label;
        kotlin.l v5 = 0;
        if (v1_3 == null) {
            kotlin.e.b(p9);
            Object[] v9_1 = ((kotlinx.coroutines.m0) this.L$0);
            com.yunke.rpa.business.datareport.h v1_0 = this.this$0;
            this.L$0 = v9_1;
            this.label = 1;
            com.yunke.rpa.business.datareport.h v1_1 = v1_0.b(this);
            if (v1_1 != v0_0) {
                v1_2 = v9_1;
                p9 = v1_1;
                if (((com.yunke.rpa.model.UploadUserDataRequest) p9) != null) {
                    com.yunke.rpa.business.datareport.h v4_0 = this.this$0;
                    com.yunke.rpa.data.h v6 = v4_0.c;
                    this.L$0 = v1_2;
                    this.L$1 = v4_0;
                    this.label = 2;
                    p9 = v6.o(((com.yunke.rpa.model.UploadUserDataRequest) p9));
                    if (p9 != v0_0) {
                        v3_0 = v1_2;
                        v1_5 = v4_0;
                        Object[] v9_4 = kotlinx.coroutines.flow.e.f(((kotlinx.coroutines.flow.c) p9), new com.yunke.rpa.business.datareport.StatusDataReportService$uploadUserData$1$1$1(0));
                        com.yunke.rpa.business.datareport.h v4_4 = new com.yunke.rpa.business.datareport.g(v1_5);
                        this.L$0 = v3_0;
                        this.L$1 = 0;
                        this.label = 3;
                        if (v9_4.collect(v4_4, this) != v0_0) {
                            v5 = kotlin.l.a;
                        } else {
                            return v0_0;
                        }
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                v1_2 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p9);
            } else {
                if (v1_3 == 2) {
                    v1_5 = ((com.yunke.rpa.business.datareport.h) this.L$1);
                    v3_0 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p9);
                } else {
                    if (v1_3 != 3) {
                        kotlin.l v8_2 = new IllegalStateException;
                        v8_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_2;
                    } else {
                        kotlin.e.b(p9);
                    }
                }
            }
        }
        if (v5 == null) {
            Object[] v9_7 = new Object[0];
            timber.log.Timber.a.r("当前登录信息获取异常，停止上报", v9_7);
        }
        return kotlin.l.a;
    }
}
