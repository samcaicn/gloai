package com.yunke.live.business.director.directorlistener;
public final class OldShopCarChangeManager$subscribeLiveState$1$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.directorlistener.OldShopCarChangeManager this$0;

    public OldShopCarChangeManager$subscribeLiveState$1$a(com.yunke.live.business.director.directorlistener.OldShopCarChangeManager p1)
    {
        return;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((Boolean) p1).booleanValue(), p2);
    }

    public final Object emit(boolean p1, kotlin.coroutines.c p2)
    {
        if (p1 == null) {
            kotlinx.coroutines.u1 v1_1 = com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.m(0);
            if (v1_1 != null) {
                kotlinx.coroutines.u1$a.b(v1_1, 0, 1, 0);
            }
        } else {
            com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.h(0);
            com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.q(0);
        }
        return kotlin.l.a;
    }
}
