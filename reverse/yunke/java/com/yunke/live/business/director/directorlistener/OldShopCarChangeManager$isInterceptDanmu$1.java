package com.yunke.live.business.director.directorlistener;
final class OldShopCarChangeManager$isInterceptDanmu$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic int $preShowProductIndex;
    final synthetic com.yunke.live.business.director.directorlistener.OldShopCarChangeManager this$0;

    public OldShopCarChangeManager$isInterceptDanmu$1(com.yunke.live.business.director.directorlistener.OldShopCarChangeManager p1, int p2)
    {
        this.$preShowProductIndex = p2;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        com.yunke.live.model.info.ByKeywordSnapshot v1 = com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.i(0);
        if (v1 != null) {
            v1.setCurrentIndex(this.$preShowProductIndex);
        }
        com.yunke.live.model.info.ByKeywordSnapshot v2_2 = com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.i(0);
        if (v2_2 != null) {
            v2_2.setShowTimestamp(System.currentTimeMillis());
            return;
        } else {
            return;
        }
    }
}
