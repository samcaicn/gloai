package com.yunke.live.business.director.directorlistener;
public final class ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1$2 implements kotlinx.coroutines.flow.d {
    final synthetic kotlinx.coroutines.flow.d $this_unsafeFlow;

    public ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1$2(kotlinx.coroutines.flow.d p1)
    {
        this.$this_unsafeFlow = p1;
        return;
    }

    public final Object emit(Object p6, kotlin.coroutines.c p7)
    {
        com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1$2$1 v0_2;
        if (!(p7 instanceof com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1$2$1)) {
            v0_2 = new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1$2$1(this, p7);
        } else {
            v0_2 = ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1$2$1) p7);
            Object v1_2 = ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1$2$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2$invokeSuspend$$inlined$filter$1$2$1) p7).label = (v1_2 - -2147483648);
            }
        }
        boolean v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v7_1);
            Object v5_1 = this.$this_unsafeFlow;
            if ((((com.yunke.rpa.business.newinteraction.model.TaskExecuteResult) p6) != null) && ((((com.yunke.rpa.business.newinteraction.model.TaskExecuteResult) p6).getInteractionTask().getTaskType() == com.yunke.rpa.business.newinteraction.model.RPAInteractionType.GOODS_CHANGE) && ((((com.yunke.rpa.business.newinteraction.model.TaskExecuteResult) p6).getInteractionTask().getPayload() instanceof com.yunke.rpa.business.newinteraction.model.ChangeGoods)))) {
                v0_2.label = 1;
                if (v5_1.emit(p6, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                Object v5_3 = new IllegalStateException;
                v5_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_3;
            } else {
                kotlin.e.b(v7_1);
            }
        }
        return kotlin.l.a;
    }
}
