package com.yunke.helper.script.jiKe;
final class JiKeWechatScript$n extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.jiKe.JiKeWechatScript c;
    int d;

    JiKeWechatScript$n(com.yunke.helper.script.jiKe.JiKeWechatScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.p(this);
    }
}
