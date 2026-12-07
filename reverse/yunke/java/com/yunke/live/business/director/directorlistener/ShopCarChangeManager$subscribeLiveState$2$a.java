package com.yunke.live.business.director.directorlistener;
public final class ShopCarChangeManager$subscribeLiveState$2$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.directorlistener.ShopCarChangeManager this$0;

    public ShopCarChangeManager$subscribeLiveState$2$a(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.rpa.business.newinteraction.model.TaskExecuteResult p5, kotlin.coroutines.c p6)
    {
        if (p5 != 0) {
            int v6_4 = p5.getInteractionTask().getPayload();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_4, "null cannot be cast to non-null type com.yunke.rpa.business.newinteraction.model.ChangeGoods");
            int v6_6 = ((com.yunke.rpa.business.newinteraction.model.ChangeGoods) v6_4);
            com.yunke.live.business.director.directorlistener.ShopCarChangeManager.p(this.this$0, System.currentTimeMillis());
            com.yunke.live.business.director.directorlistener.ShopCarChangeManager.l(this.this$0).set(0);
            if (!p5.isSuccess()) {
                long v5_2 = v6_6.getIndex();
                int v6_2 = new StringBuilder();
                v6_2.append("切换商品失败：");
                v6_2.append(v5_2);
                int v6_3 = new Object[0];
                timber.log.Timber.a.r(v6_2.toString(), v6_3);
            } else {
                int v0_3 = v6_6.getIndex();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("切换商品成功：");
                v2_1.append(v0_3);
                Object[] v1_2 = new Object[0];
                timber.log.Timber.a.a(v2_1.toString(), v1_2);
                com.yunke.live.business.director.directorlistener.ShopCarChangeManager.o(this.this$0, v6_6.getIndex());
                long v5_6 = v6_6.getByType();
                if (v5_6 == 0) {
                    long v5_8 = com.yunke.live.business.director.directorlistener.ShopCarChangeManager.j(this.this$0);
                    if (v5_8 != 0) {
                        v5_8.setCurrentIndex(v6_6.getIndex());
                    }
                    com.yunke.live.model.info.ByKeywordSnapshot v4_3 = com.yunke.live.business.director.directorlistener.ShopCarChangeManager.j(this.this$0);
                    if (v4_3 != null) {
                        v4_3.setShowTimestamp(System.currentTimeMillis());
                    }
                } else {
                    if (v5_6 == 1) {
                        long v5_11 = com.yunke.live.business.director.directorlistener.ShopCarChangeManager.k(this.this$0);
                        if (v5_11 != 0) {
                            v5_11.setCurrentIndex(v6_6.getIndex());
                        }
                        com.yunke.live.model.info.ByKeywordSnapshot v4_5 = com.yunke.live.business.director.directorlistener.ShopCarChangeManager.k(this.this$0);
                        if (v4_5 != null) {
                            v4_5.setShowTimestamp(System.currentTimeMillis());
                        }
                    } else {
                        if (v5_6 == 2) {
                            long v5_14 = com.yunke.live.business.director.directorlistener.ShopCarChangeManager.i(this.this$0);
                            if (v5_14 != 0) {
                                v5_14.setCurrentIndex(v6_6.getIndex());
                            }
                            com.yunke.live.model.info.ByKeywordSnapshot v4_7 = com.yunke.live.business.director.directorlistener.ShopCarChangeManager.i(this.this$0);
                            if (v4_7 != null) {
                                v4_7.setShowTimestamp(System.currentTimeMillis());
                            }
                        }
                    }
                }
            }
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.rpa.business.newinteraction.model.TaskExecuteResult) p1), p2);
    }
}
