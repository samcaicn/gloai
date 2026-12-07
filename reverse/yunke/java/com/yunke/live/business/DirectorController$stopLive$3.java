package com.yunke.live.business;
final class DirectorController$stopLive$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public DirectorController$stopLive$3(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.business.DirectorController$stopLive$3;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.DirectorController$stopLive$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.YKAppContext v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            com.yunke.base.YKAppContext v1_2 = com.yunke.base.YKAppContext.Companion.getContext();
            this.label = 1;
            if (com.yunke.live.business.upgrade.UpgradeService.a.a(v1_2, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
            }
        }
        return kotlin.l.a;
    }
}
