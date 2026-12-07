package com.yunke.helper.autoTask;
final class AiOpenUtil$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.autoTask.AiOpenUtil b;
    int c;

    AiOpenUtil$i(com.yunke.helper.autoTask.AiOpenUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.l(0, this);
    }
}
