package com.yunke.live.business.director.directorlistener;
final class OldShopCarChangeManager$startDurationTimer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.directorlistener.OldShopCarChangeManager this$0;

    public OldShopCarChangeManager$startDurationTimer$1(com.yunke.live.business.director.directorlistener.OldShopCarChangeManager p1, kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.business.director.directorlistener.OldShopCarChangeManager$startDurationTimer$1;
        this(0, p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.directorlistener.OldShopCarChangeManager$startDurationTimer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        boolean v2_1 = this.label;
        if (!v2_1) {
            kotlin.e.b(p3);
            if ((com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.n(0)) && (com.yunke.live.YKLiveService.Companion.getInstance().isLiving())) {
                throw 0;
            }
        } else {
            if (v2_1 != 1) {
                boolean v2_11 = new IllegalStateException;
                v2_11("call to \'resume\' before \'invoke\' with coroutine");
                throw v2_11;
            } else {
                kotlin.e.b(p3);
                if ((com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.n(0)) && (com.yunke.live.YKLiveService.Companion.getInstance().isLiving())) {
                    com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.h(0);
                }
            }
        }
        return kotlin.l.a;
    }
}
