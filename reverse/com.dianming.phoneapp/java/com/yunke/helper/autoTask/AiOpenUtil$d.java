package com.yunke.helper.autoTask;
final class AiOpenUtil$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;

    AiOpenUtil$d(android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.AiOpenUtil$d(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiOpenUtil$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.content.Context v1_0 = this.a;
        int v2 = 0;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                android.content.Context v1_1 = this.b;
                this.a = 1;
                p6 = com.yunke.helper.autoTask.AiOpenUtil.a.e(v1_1, this);
                if (p6 != v0_0) {
                    if (((Boolean) p6).booleanValue()) {
                        this.a = 2;
                        p6 = com.yunke.helper.autoTask.AiOpenUtil.a.g(this);
                        if (p6 != v0_0) {
                            if (((Boolean) p6).booleanValue()) {
                                v2 = 1;
                            }
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 == 1) {
                    kotlin.ResultKt.throwOnFailure(p6);
                } else {
                    if (v1_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p6);
                    }
                }
            }
        } catch (Exception) {
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2);
    }
}
