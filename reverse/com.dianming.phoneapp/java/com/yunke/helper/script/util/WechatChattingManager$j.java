package com.yunke.helper.script.util;
final class WechatChattingManager$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.util.WechatChattingManager e;
    int f;

    WechatChattingManager$j(com.yunke.helper.script.util.WechatChattingManager p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.v(0, this);
    }
}
