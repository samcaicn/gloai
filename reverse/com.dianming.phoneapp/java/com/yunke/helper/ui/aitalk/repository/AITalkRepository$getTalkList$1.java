package com.yunke.helper.ui.aitalk.repository;
final class AITalkRepository$getTalkList$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.ui.aitalk.repository.AITalkRepository d;
    int e;

    AITalkRepository$getTalkList$1(com.yunke.helper.ui.aitalk.repository.AITalkRepository p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.d(0, 0, this);
    }
}
