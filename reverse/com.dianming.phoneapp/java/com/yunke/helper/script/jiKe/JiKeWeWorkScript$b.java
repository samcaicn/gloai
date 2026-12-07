package com.yunke.helper.script.jiKe;
final class JiKeWeWorkScript$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.jiKe.JiKeWeWorkScript g;
    int h;

    JiKeWeWorkScript$b(com.yunke.helper.script.jiKe.JiKeWeWorkScript p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return this.g.c(0, this);
    }
}
