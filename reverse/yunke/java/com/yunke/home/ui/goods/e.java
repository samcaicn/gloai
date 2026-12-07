package com.yunke.home.ui.goods;
public final synthetic class e implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.ui.goods.GoodsChooseAdapter a;
    public final synthetic com.yunke.home.model.response.GoodsBean b;

    public synthetic e(com.yunke.home.ui.goods.GoodsChooseAdapter p1, com.yunke.home.model.response.GoodsBean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onClick(android.view.View p2)
    {
        com.yunke.home.ui.goods.GoodsChooseAdapter.u(this.a, this.b, p2);
        return;
    }
}
