package com.yunke.helper.autoTask;
final class AiOpenUtil$j extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic android.content.Context c;

    AiOpenUtil$j(android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.AiOpenUtil$j(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiOpenUtil$j) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        int v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = this.b;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p13);
            v1_1 = new com.yunke.rpa.api.Device(com.yunke.helper.UiApp.mContext);
            com.yunke.util.LogUtils.a.c("---ssssssssss111111");
            this.a = v1_1;
            this.b = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                v1_1.l();
                this.a = 0;
                this.b = 2;
                if (kotlinx.coroutines.DelayKt.delay(2000, this) != v0_0) {
                    kotlin.Unit v13_7 = (com.blankj.utilcode.util.g1.g() / 10);
                    int v1_5 = (com.blankj.utilcode.util.g1.i() / 2);
                    com.yunke.helper.autoTask.AiOpenUtil v5_0 = (v13_7 * 7);
                    kotlin.Unit v13_8 = (v13_7 * 3);
                    int v7_1 = new StringBuilder();
                    v7_1.append("x: ");
                    v7_1.append(v1_5);
                    v7_1.append("--y: ");
                    v7_1.append(v5_0);
                    v7_1.append("---y1: ");
                    v7_1.append(v13_8);
                    com.yunke.util.j.d(v7_1.toString());
                    StringBuilder v11_1 = new StringBuilder();
                    v11_1.append("x: ");
                    v11_1.append(v1_5);
                    v11_1.append("--y: ");
                    v11_1.append(v5_0);
                    v11_1.append("---y1: ");
                    v11_1.append(v13_8);
                    com.yunke.util.LogUtils.a.c(v11_1.toString());
                    com.yunke.helper.accessibility.n.j1(v1_5, v5_0, v13_8, 400);
                    this.b = 3;
                    if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                        android.content.Context v6_1 = this.c;
                        this.b = 4;
                        if (com.yunke.helper.autoTask.AiOpenUtil.i(com.yunke.helper.autoTask.AiOpenUtil.a, v6_1, 0, this, 2, 0) == v0_0) {
                            return v0_0;
                        }
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = ((com.yunke.rpa.api.Device) this.a);
                kotlin.ResultKt.throwOnFailure(p13);
            } else {
                if (v1_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(p13);
                } else {
                    if (v1_2 == 3) {
                        kotlin.ResultKt.throwOnFailure(p13);
                    } else {
                        if (v1_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p13);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
