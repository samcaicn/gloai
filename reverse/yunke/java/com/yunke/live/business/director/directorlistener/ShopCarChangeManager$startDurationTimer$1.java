package com.yunke.live.business.director.directorlistener;
final class ShopCarChangeManager$startDurationTimer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.directorlistener.ShopCarChangeManager this$0;

    public ShopCarChangeManager$startDurationTimer$1(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$startDurationTimer$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager$startDurationTimer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p8);
            if ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager.n(this.this$0)) && ((com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) && (this.this$0.d().getTaskInfo().getRemainStopTime() > 60000))) {
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(10000, this) != v0) {
                    if ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager.n(this.this$0)) && (com.yunke.live.YKLiveService.Companion.getInstance().isLiving())) {
                        com.yunke.live.business.director.directorlistener.ShopCarChangeManager.h(this.this$0);
                    }
                } else {
                    return v0;
                }
            }
        } else {
            if (v1 != 1) {
                kotlin.l v7_2 = new IllegalStateException;
                v7_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_2;
            } else {
                kotlin.e.b(p8);
            }
        }
        return kotlin.l.a;
    }
}
