package com.yunke.home.ui;
final class MainViewModel$onTokenInvalid$1$loggedIn$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public MainViewModel$onTokenInvalid$1$loggedIn$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.ui.MainViewModel$onTokenInvalid$1$loggedIn$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainViewModel$onTokenInvalid$1$loggedIn$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p1)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Boolean v0_7 = new IllegalStateException;
            v0_7("call to \'resume\' before \'invoke\' with coroutine");
            throw v0_7;
        } else {
            Boolean v0_4;
            kotlin.e.b(p1);
            Boolean v0_2 = com.yunke.base.data.d.a.j(1);
            if ((v0_2 != null) && (v0_2.length() != 0)) {
                v0_4 = 0;
            } else {
                v0_4 = 1;
            }
            return d4.a.a((v0_4 ^ 1));
        }
    }
}
