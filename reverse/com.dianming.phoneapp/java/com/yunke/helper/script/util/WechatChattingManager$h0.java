package com.yunke.helper.script.util;
final class WechatChattingManager$h0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.util.WechatChattingManager d;
    int e;

    WechatChattingManager$h0(com.yunke.helper.script.util.WechatChattingManager p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.script.util.WechatChattingManager.g(this.d, this);
    }
}
