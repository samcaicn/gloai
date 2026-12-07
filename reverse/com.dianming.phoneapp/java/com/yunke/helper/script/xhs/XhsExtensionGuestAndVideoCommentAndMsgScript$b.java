package com.yunke.helper.script.xhs;
final class XhsExtensionGuestAndVideoCommentAndMsgScript$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic retrofit2.Call a;

    XhsExtensionGuestAndVideoCommentAndMsgScript$b(retrofit2.Call p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Throwable) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(Throwable p2)
    {
        try {
            this.a.cancel();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            return;
        } catch (Object v2_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_3));
            return;
        }
    }
}
