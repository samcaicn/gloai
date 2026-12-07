package com.yunke.helper.script.wework;
final class WeworkSendGroupTaskScriptKt$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    int c;

    WeworkSendGroupTaskScriptKt$c(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.findGroup(0, this);
    }
}
