package com.yunke.helper.script.privateMessag;
final class AjkGetPrivateMessagesScript$h extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    AjkGetPrivateMessagesScript$h(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$h(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$h) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$h v8_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p13);
            com.yunke.helper.utils.AppUtils.a.n("com.anjuke.android.newbroker");
            Object v13_3 = com.yunke.rpa.api.By.a.R0("始终允许打开");
            this.a = 1;
            p13 = v13_3.l0(1000, this);
            if (p13 != v0_0) {
                if (((com.yunke.rpa.uni.UiObject) p13) == null) {
                    return 0;
                } else {
                    this.a = 2;
                    v8_1 = this;
                    if (com.yunke.rpa.uni.UiObject.B(((com.yunke.rpa.uni.UiObject) p13), 0, 0, this, 2, 0) != v0_0) {
                        Object v13_6 = com.yunke.rpa.api.By.a.R0("打开");
                        v8_1.a = 3;
                        p13 = v13_6.l0(200, this);
                        if (p13 != v0_0) {
                            if (((com.yunke.rpa.uni.UiObject) p13) == null) {
                                return 0;
                            } else {
                                v8_1.a = 4;
                                if (com.yunke.rpa.uni.UiObject.B(((com.yunke.rpa.uni.UiObject) p13), 0, 0, v8_1, 2, 0) == v0_0) {
                                    return v0_0;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.ResultKt.throwOnFailure(p13);
            } else {
                if (v1_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(p13);
                    v8_1 = this;
                } else {
                    if (v1_2 == 3) {
                        kotlin.ResultKt.throwOnFailure(p13);
                        v8_1 = this;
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
