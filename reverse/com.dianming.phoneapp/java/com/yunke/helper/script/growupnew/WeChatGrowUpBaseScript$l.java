package com.yunke.helper.script.growupnew;
final class WeChatGrowUpBaseScript$l extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript b;
    int c;

    WeChatGrowUpBaseScript$l(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.M(this);
    }
}
