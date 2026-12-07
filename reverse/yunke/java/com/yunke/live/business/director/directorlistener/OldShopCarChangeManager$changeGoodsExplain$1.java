package com.yunke.live.business.director.directorlistener;
final class OldShopCarChangeManager$changeGoodsExplain$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic int $index;
    final synthetic j4.a $onChangeSuccess;
    final synthetic com.yunke.live.business.director.directorlistener.OldShopCarChangeManager this$0;

    public OldShopCarChangeManager$changeGoodsExplain$1(int p1, com.yunke.live.business.director.directorlistener.OldShopCarChangeManager p2, j4.a p3)
    {
        this.$index = p1;
        this.$onChangeSuccess = p3;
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
        String v1_0 = this.$index;
        int v2_1 = new StringBuilder();
        v2_1.append("切换商品成功：");
        v2_1.append(v1_0);
        int v3_0 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v3_0);
        com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.p(0, System.currentTimeMillis());
        com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.o(0, this.$index);
        this.$onChangeSuccess.invoke();
        com.yunke.live.business.director.directorlistener.OldShopCarChangeManager.l(0).set(0);
        return;
    }
}
