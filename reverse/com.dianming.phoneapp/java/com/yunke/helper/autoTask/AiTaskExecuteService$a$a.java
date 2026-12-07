package com.yunke.helper.autoTask;
final class AiTaskExecuteService$a$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;

    AiTaskExecuteService$a$a(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.autoTask.AiTaskExecuteService$a$a(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskExecuteService$a$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        long v1_0;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.b;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p9);
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            v1_0 = 0;
            this.a = 0;
            this.b = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                this.b = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("微信", v1_0, this) != v0_0) {
                    this.b = 3;
                    if (kotlinx.coroutines.DelayKt.delay(3000, this) != v0_0) {
                        this.b = 4;
                        p9 = com.yunke.helper.script.util.WechatScriptUtil.a.l(this);
                        if (p9 != v0_0) {
                            if (((Boolean) p9).booleanValue()) {
                                this.b = 5;
                                if (kotlinx.coroutines.DelayKt.delay(2000, this) == v0_0) {
                                    return v0_0;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_0 = this.a;
                kotlin.ResultKt.throwOnFailure(p9);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(p9);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(p9);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(p9);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(p9);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
