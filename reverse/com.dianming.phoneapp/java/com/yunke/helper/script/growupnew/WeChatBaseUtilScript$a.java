package com.yunke.helper.script.growupnew;
final class WeChatBaseUtilScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.growupnew.WeChatBaseUtilScript b;
    int c;

    WeChatBaseUtilScript$a(com.yunke.helper.script.growupnew.WeChatBaseUtilScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.a(this);
    }
}
