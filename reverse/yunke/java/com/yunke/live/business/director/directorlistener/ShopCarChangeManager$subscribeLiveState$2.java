package com.yunke.live.business.director.directorlistener;
final class ShopCarChangeManager$subscribeLiveState$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.directorlistener.ShopCarChangeManager this$0;

    public ShopCarChangeManager$subscribeLiveState$2(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1 v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1 v1_2 = new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1(com.yunke.rpa.business.newinteraction.b.b);
            String v5_1 = new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$a(this.this$0);
            this.label = 1;
            if (v1_2.collect(v5_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}
