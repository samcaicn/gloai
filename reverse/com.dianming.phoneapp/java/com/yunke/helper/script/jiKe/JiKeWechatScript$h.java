package com.yunke.helper.script.jiKe;
final class JiKeWechatScript$h extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.jiKe.JiKeWechatScript d;
    int e;

    JiKeWechatScript$h(com.yunke.helper.script.jiKe.JiKeWechatScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.k(this);
    }
}
