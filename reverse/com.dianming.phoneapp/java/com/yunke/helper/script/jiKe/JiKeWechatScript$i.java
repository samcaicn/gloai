package com.yunke.helper.script.jiKe;
final class JiKeWechatScript$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.jiKe.JiKeWechatScript e;
    int f;

    JiKeWechatScript$i(com.yunke.helper.script.jiKe.JiKeWechatScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.l(0, 0, this);
    }
}
