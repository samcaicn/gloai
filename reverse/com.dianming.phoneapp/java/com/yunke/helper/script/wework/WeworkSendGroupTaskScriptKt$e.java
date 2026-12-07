package com.yunke.helper.script.wework;
final class WeworkSendGroupTaskScriptKt$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    int c;

    WeworkSendGroupTaskScriptKt$e(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.sendMessage(0, this);
    }
}
