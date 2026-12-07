package com.yunke.helper.newScript.wechat;
final class WechatGroupInformationChangeScript$n extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    WechatGroupInformationChangeScript$n(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$n(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$n) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中...");
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                this.a = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("微信", 0, this) != v0_0) {
                    this.a = 3;
                    if (kotlinx.coroutines.DelayKt.delay(2000, this) != v0_0) {
                        this.a = 4;
                        p11 = com.yunke.helper.script.util.WechatScriptUtil.a.l(this);
                        if (p11 != v0_0) {
                            if (((Boolean) p11).booleanValue()) {
                                this.a = 5;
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
                kotlin.ResultKt.throwOnFailure(p11);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(p11);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(p11);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(p11);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(p11);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
