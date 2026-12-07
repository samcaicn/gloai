package com.yunke.helper.ui.logsummary.viewmodel;
final class LogSummeryViewModel$loadData$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel c;

    LogSummeryViewModel$loadData$1(int p1, com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel$loadData$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel$loadData$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p10);
            com.yunke.common.net.entity.PostLogModel v10_30 = this.b;
            if (v10_30 == null) {
                int v2_2 = ((String) this.c.j().getValue());
                int v3_2 = ((String) this.c.d().getValue());
                if ((v2_2 != 0) && ((v2_2.length() != 0) && ((v3_2 != 0) && (v3_2.length() != 0)))) {
                    com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel v0_3 = this.c;
                    v0_3.f(com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel.b(v0_3, 1, v2_2, v3_2, 0, 0, 24, 0));
                }
            } else {
                if (v10_30 == 1) {
                    int v2_4 = ((String) this.c.j().getValue());
                    int v3_4 = ((String) this.c.d().getValue());
                    if ((v2_4 != 0) && ((v2_4.length() != 0) && ((v3_4 != 0) && (v3_4.length() != 0)))) {
                        com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel v0_6 = this.c;
                        v0_6.f(com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel.b(v0_6, 1, v2_4, v3_4, 0, 0, 24, 0));
                    }
                } else {
                    if (v10_30 == 2) {
                        com.yunke.common.net.entity.PostLogModel v10_32 = ((Integer) this.c.l().getValue());
                        com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel v0_11 = ((Integer) this.c.h().getValue());
                        if ((v10_32 != null) && (v0_11 != null)) {
                            int v1_3 = this.c;
                            v1_3.f(com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel.b(v1_3, 2, 0, 0, v10_32.intValue(), v0_11.intValue(), 6, 0));
                        }
                    } else {
                        if (v10_30 == 3) {
                            com.yunke.common.net.entity.PostLogModel v10_6 = ((Integer) this.c.l().getValue());
                            if (v10_6 != null) {
                                com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel v0_2 = this.c;
                                v0_2.f(com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel.b(v0_2, 3, 0, 0, v10_6.intValue(), 0, 22, 0));
                            }
                        }
                    }
                }
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
