package com.yunke.helper.script.wework.weworkGroup;
final class WeworkAddGroupScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript c;
    int d;

    WeworkAddGroupScript$a(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.b(this);
    }
}
