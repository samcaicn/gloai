package com.yunke.util;
final class FunctionClickStatisticsHelper$h extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic String c;
    final synthetic int d;

    FunctionClickStatisticsHelper$h(android.content.Context p1, String p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.util.FunctionClickStatisticsHelper$h(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.FunctionClickStatisticsHelper$h) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p13);
            int v1_0 = this.b;
            com.yunke.util.FunctionClickStatisticsHelper v6_0 = this.c;
            this.a = 1;
            p13 = com.yunke.util.FunctionClickStatisticsHelper.a.f(v1_0, 0, v6_0, this);
            if (p13 != v0_0) {
                if (((com.yunke.repository.db.table.FunctionClickStatisticsModel) p13) != null) {
                    int v1_2 = this.d;
                    android.content.Context v7_1 = this.b;
                    String v10 = this.c;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.FunctionClickStatisticsModel) p13).getFunctionKey(), "191")) {
                        com.yunke.util.j.d("---pushScriptLibraryResult----不是话术库进来的不处理---");
                    } else {
                        com.yunke.util.j.d("---pushScriptLibraryResult----话术库类型---");
                        if (v1_2 == 1) {
                            int v8_1 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p13).getClickType();
                            String v9_0 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p13).getFunctionKey();
                            this.a = 2;
                            if (com.yunke.util.FunctionClickStatisticsHelper.a.q(v7_1, v8_1, v9_0, v10, this) == v0_0) {
                                return v0_0;
                            }
                        } else {
                            if (v1_2 == 2) {
                                int v8_2 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p13).getClickType();
                                String v9_1 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p13).getFunctionKey();
                                this.a = 3;
                                if (com.yunke.util.FunctionClickStatisticsHelper.a.p(v7_1, v8_2, v9_1, v10, this) == v0_0) {
                                    return v0_0;
                                }
                            } else {
                                if (v1_2 == 3) {
                                    int v8_3 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p13).getClickType();
                                    String v9_2 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p13).getFunctionKey();
                                    this.a = 4;
                                    if (com.yunke.util.FunctionClickStatisticsHelper.a.o(v7_1, v8_3, v9_2, v10, this) == v0_0) {
                                        return v0_0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p13);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(p13);
                } else {
                    if ((v1_1 != 3) && (v1_1 != 4)) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p13);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
