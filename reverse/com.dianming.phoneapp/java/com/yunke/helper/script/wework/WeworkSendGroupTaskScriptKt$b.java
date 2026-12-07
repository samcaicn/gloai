package com.yunke.helper.script.wework;
final class WeworkSendGroupTaskScriptKt$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    int b;

    WeworkSendGroupTaskScriptKt$b(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.b = (this.b | -2147483648);
        return com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickGroupGoToChatting(this);
    }
}
