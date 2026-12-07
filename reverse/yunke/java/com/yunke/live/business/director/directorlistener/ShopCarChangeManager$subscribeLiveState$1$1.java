package com.yunke.live.business.director.directorlistener;
public final class ShopCarChangeManager$subscribeLiveState$1$1 implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.directorlistener.ShopCarChangeManager this$0;

    public ShopCarChangeManager$subscribeLiveState$1$1(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((Boolean) p1).booleanValue(), p2);
    }

    public final Object emit(boolean p5, kotlin.coroutines.c p6)
    {
        com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1$1$emit$1 v0_2;
        if (!(p6 instanceof com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1$1$emit$1)) {
            v0_2 = new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1$1$emit$1(this, p6);
        } else {
            v0_2 = ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1$1$emit$1) p6);
            Object v1_2 = ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1$1$emit$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1$1$emit$1) p6).label = (v1_2 - -2147483648);
            }
        }
        Object v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v6_1);
            if (p5 == 0) {
                kotlin.l v4_2 = com.yunke.live.business.director.directorlistener.ShopCarChangeManager.m(this.this$0);
                if (v4_2 != null) {
                    kotlinx.coroutines.u1$a.b(v4_2, 0, 1, 0);
                }
            } else {
                v0_2.L$0 = this;
                v0_2.label = 1;
                if (kotlinx.coroutines.DelayKt.b(5000, v0_2) != v1_1) {
                    com.yunke.live.business.director.directorlistener.ShopCarChangeManager.h(this.this$0);
                    com.yunke.live.business.director.directorlistener.ShopCarChangeManager.q(this.this$0);
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            } else {
                this = ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1$1) v0_2.L$0);
                kotlin.e.b(v6_1);
            }
        }
        return kotlin.l.a;
    }
}
