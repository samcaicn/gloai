package com.yunke.helper.script.growupnew;
final class WeChatGrowUpBaseScript$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript c;
    int d;

    WeChatGrowUpBaseScript$c(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a(this.c, 0, this);
    }
}
