package com.yunke.helper.script.util;
final class WechatChattingManager$u extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    boolean a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.util.WechatChattingManager c;
    int d;

    WechatChattingManager$u(com.yunke.helper.script.util.WechatChattingManager p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.util.WechatChattingManager.c(this.c, 0, this);
    }
}
