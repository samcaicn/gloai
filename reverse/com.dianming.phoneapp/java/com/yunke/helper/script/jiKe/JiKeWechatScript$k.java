package com.yunke.helper.script.jiKe;
final class JiKeWechatScript$k extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    int f;
    boolean g;
    synthetic Object h;
    final synthetic com.yunke.helper.script.jiKe.JiKeWechatScript i;
    int j;

    JiKeWechatScript$k(com.yunke.helper.script.jiKe.JiKeWechatScript p1, kotlin.coroutines.Continuation p2)
    {
        this.i = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.h = p2;
        this.j = (this.j | -2147483648);
        return this.i.m(0, this);
    }
}
