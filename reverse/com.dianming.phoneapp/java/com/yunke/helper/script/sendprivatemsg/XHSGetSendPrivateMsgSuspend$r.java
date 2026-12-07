package com.yunke.helper.script.sendprivatemsg;
final class XHSGetSendPrivateMsgSuspend$r extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    XHSGetSendPrivateMsgSuspend$r(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$r(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$r) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_7 = this.b;
            if (v4_7 != null) {
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", v4_7.getIndex());
            } else {
                com.yunke.helper.script.util.MultipleAccountSelectionUtil v1_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                com.yunke.helper.script.util.XhsScriptUtil.a.i(v1_1);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
