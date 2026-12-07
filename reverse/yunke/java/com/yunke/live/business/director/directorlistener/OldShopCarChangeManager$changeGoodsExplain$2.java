package com.yunke.live.business.director.directorlistener;
final class OldShopCarChangeManager$changeGoodsExplain$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic int $index;
    final synthetic com.yunke.live.business.director.directorlistener.OldShopCarChangeManager this$0;

    public OldShopCarChangeManager$changeGoodsExplain$2(com.yunke.live.business.director.directorlistener.OldShopCarChangeManager p1, int p2)
    {
        this.$index = p2;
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
        com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.p(0, System.currentTimeMillis());
        java.util.concurrent.atomic.AtomicBoolean v4_3 = this.$index;
        int v1_2 = new StringBuilder();
        v1_2.append("切换商品失败：");
        v1_2.append(v4_3);
        Object[] v3_0 = new Object[0];
        timber.log.Timber.a.r(v1_2.toString(), v3_0);
        com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.l(0).set(0);
        return;
    }
}
