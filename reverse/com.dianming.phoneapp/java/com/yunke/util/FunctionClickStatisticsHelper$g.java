package com.yunke.util;
final class FunctionClickStatisticsHelper$g extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic android.content.Context c;
    final synthetic String d;
    final synthetic int e;
    final synthetic int f;

    FunctionClickStatisticsHelper$g(android.content.Context p1, String p2, int p3, int p4, kotlin.coroutines.Continuation p5)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        this.f = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.util.FunctionClickStatisticsHelper$g v0_1 = new com.yunke.util.FunctionClickStatisticsHelper$g(this.c, this.d, this.e, this.f, p8);
        v0_1.b = p7;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.FunctionClickStatisticsHelper$g) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        kotlinx.coroutines.CoroutineScope v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CoroutineScope v1_2 = this.a;
        kotlin.Unit v2_0 = 0;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p15);
            v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
            int v7_0 = this.c;
            com.yunke.util.FunctionClickStatisticsHelper v8_0 = this.d;
            this.b = v1_1;
            this.a = 1;
            p15 = com.yunke.util.FunctionClickStatisticsHelper.a.f(v7_0, 0, v8_0, this);
            if (p15 != v0_0) {
                if (((com.yunke.repository.db.table.FunctionClickStatisticsModel) p15) != null) {
                    kotlin.Unit v2_1 = this.e;
                    int v7_1 = this.f;
                    android.content.Context v9 = this.c;
                    String v12 = this.d;
                    com.yunke.util.FunctionClickStatisticsHelper v8_2 = new StringBuilder();
                    v8_2.append("---pushFunctionResult--最近数据---");
                    v8_2.append(com.yunke.util.GsonUtils.a.d(((com.yunke.repository.db.table.FunctionClickStatisticsModel) p15)));
                    com.yunke.util.j.d(v8_2.toString());
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.FunctionClickStatisticsModel) p15).getFunctionKey(), String.valueOf(v2_1))) {
                        com.yunke.util.j.d("---pushFunctionResult--当前不一致，不记录");
                        v2_0 = kotlin.Unit.INSTANCE;
                    } else {
                        if (v7_1 == 1) {
                            int v10_3 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p15).getClickType();
                            String v11_0 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p15).getFunctionKey();
                            this.b = v1_1;
                            this.a = 2;
                            if (com.yunke.util.FunctionClickStatisticsHelper.a.q(v9, v10_3, v11_0, v12, this) != v0_0) {
                            } else {
                                return v0_0;
                            }
                        } else {
                            if (v7_1 == 2) {
                                int v10_4 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p15).getClickType();
                                String v11_1 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p15).getFunctionKey();
                                this.b = v1_1;
                                this.a = 3;
                                if (com.yunke.util.FunctionClickStatisticsHelper.a.p(v9, v10_4, v11_1, v12, this) != v0_0) {
                                }
                            } else {
                                if (v7_1 == 3) {
                                    int v10_5 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p15).getClickType();
                                    String v11_2 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p15).getFunctionKey();
                                    this.b = v1_1;
                                    this.a = 4;
                                    if (com.yunke.util.FunctionClickStatisticsHelper.a.o(v9, v10_5, v11_2, v12, this) != v0_0) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
                kotlin.ResultKt.throwOnFailure(p15);
            } else {
                if (v1_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(p15);
                } else {
                    if ((v1_2 != 3) && (v1_2 != 4)) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p15);
                    }
                }
            }
        }
        if (v2_0 == null) {
            com.yunke.util.j.d("---pushFunctionResult--没有最近数据");
        }
        return kotlin.Unit.INSTANCE;
    }
}
