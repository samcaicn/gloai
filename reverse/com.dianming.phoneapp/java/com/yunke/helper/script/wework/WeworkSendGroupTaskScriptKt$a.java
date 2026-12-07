package com.yunke.helper.script.wework;
final class WeworkSendGroupTaskScriptKt$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    int d;

    WeworkSendGroupTaskScriptKt$a(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickChattingWindow(0, this);
    }
}
