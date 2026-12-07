package com.yunke.rpa.business;
final class RPAManager$stopLive$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public RPAManager$stopLive$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.RPAManager$stopLive$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$stopLive$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p1)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v0_4 = new IllegalStateException;
            v0_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v0_4;
        } else {
            kotlin.e.b(p1);
            kotlin.l v0_5 = com.yunke.rpa.business.d.a;
            if (v0_5 != null) {
                v0_5.c();
            }
            com.yunke.rpa.business.d.a = 0;
            com.yunke.rpa.business.datareport.h v1_1 = com.yunke.rpa.business.d.b;
            if (v1_1 != null) {
                v1_1.e();
            }
            com.yunke.rpa.business.d.b = 0;
            return kotlin.l.a;
        }
    }
}
