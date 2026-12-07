package com.yunke.home.ui.goods;
public final class GoodsListFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.goods.GoodsListFragment a;

    public GoodsListFragment$b(com.yunke.home.ui.goods.GoodsListFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p4)
    {
        androidx.activity.result.ActivityResultLauncher v4_1 = com.yunke.home.ui.goods.GoodsListFragment.N(this.a);
        android.content.Intent v3_3 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
        v4_1.launch(com.yunke.home.ui.goods.add.AddGoodsActivity$Companion.newIntent$default(com.yunke.home.ui.goods.add.AddGoodsActivity.Companion, v3_3, 0, 2, 0));
        return;
    }
}
