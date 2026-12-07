package com.yunke.helper.script.wework;
final class WeworkSendGroupTaskScriptKt$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    int f;
    synthetic Object g;
    int h;

    WeworkSendGroupTaskScriptKt$d(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.g = p2;
        this.h = (this.h | -2147483648);
        return com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.getGroup(0, this);
    }
}
