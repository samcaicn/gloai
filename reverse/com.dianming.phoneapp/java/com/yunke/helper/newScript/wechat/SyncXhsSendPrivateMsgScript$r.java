package com.yunke.helper.newScript.wechat;
final class SyncXhsSendPrivateMsgScript$r extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript b;

    SyncXhsSendPrivateMsgScript$r(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$r(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$r) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_3 = this.a;
        if (v1_3 == 0) {
            int v1_2;
            kotlin.ResultKt.throwOnFailure(p6);
            int v1_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "mContext");
            com.yunke.helper.script.util.XhsScriptUtil.a.i(v1_4);
            int v1_1 = com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript.V(this.b);
            if (v1_1 == 0) {
                v1_2 = 0;
            } else {
                v1_2 = v1_1.getIndex();
            }
            this.a = 1;
            if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("小红书", v1_2, this) != v0_0) {
                kotlin.Unit v6_3 = this.b;
                this.a = 2;
                if (com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript.a0(v6_3, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.ResultKt.throwOnFailure(p6);
            } else {
                if (v1_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
