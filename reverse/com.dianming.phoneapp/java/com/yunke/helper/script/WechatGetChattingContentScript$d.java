package com.yunke.helper.script;
final class WechatGetChattingContentScript$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.WechatGetChattingContentScript c;
    int d;

    WechatGetChattingContentScript$d(com.yunke.helper.script.WechatGetChattingContentScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.b = p3;
        this.d = (this.d | -2147483648);
        return this.c.m(0, 0, this);
    }
}
