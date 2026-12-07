package com.yunke.live;
final class YKLiveService$startUpgradeService$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public YKLiveService$startUpgradeService$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.YKLiveService$startUpgradeService$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.YKLiveService$startUpgradeService$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.YKAppContext v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            com.yunke.base.YKAppContext v1_0 = com.yunke.base.YKAppContext.Companion.getContext();
            this.label = 1;
            if (com.yunke.live.business.upgrade.UpgradeService.a.b(v1_0, this) != v0) {
                this.label = 2;
                if (kotlinx.coroutines.DelayKt.b(10000, this) != v0) {
                    com.yunke.base.YKAppContext v1_3 = com.yunke.base.YKAppContext.Companion.getContext();
                    this.label = 3;
                    if (com.yunke.live.business.upgrade.UpgradeService.a.a(v1_3, this) == v0) {
                        return v0;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p6);
            } else {
                if (v1_1 == 2) {
                    kotlin.e.b(p6);
                } else {
                    if (v1_1 != 3) {
                        kotlin.l v5_2 = new IllegalStateException;
                        v5_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v5_2;
                    } else {
                        kotlin.e.b(p6);
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
