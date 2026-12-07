package com.yunke.helper.newScript.wechat;
final class SyncXhsHomeBrowseScript$i extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    SyncXhsHomeBrowseScript$i(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$i(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript$i) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.app.Application v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
            com.yunke.helper.script.util.XhsScriptUtil.a.i(v1_1);
            this.a = 1;
            if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(this) != v0_0) {
                this.a = 2;
                if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(this) == v0_0) {
                    return v0_0;
                }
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
        return kotlin.Unit.INSTANCE;
    }
}
