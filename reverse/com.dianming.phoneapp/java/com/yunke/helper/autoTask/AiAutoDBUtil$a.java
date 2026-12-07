package com.yunke.helper.autoTask;
final class AiAutoDBUtil$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.autoTask.AiAutoDBUtil c;
    int d;

    AiAutoDBUtil$a(com.yunke.helper.autoTask.AiAutoDBUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.k(this);
    }
}
