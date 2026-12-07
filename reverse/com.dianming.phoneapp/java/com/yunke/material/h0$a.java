package com.yunke.material;
 class h0$a extends com.yunke.material.MaterialLableBaseRecyclerAdapter {
    final synthetic com.yunke.material.h0 d;

    h0$a(com.yunke.material.h0 p1, android.content.Context p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    protected bridge synthetic com.yunke.material.card.MaterialAbstractCard e(android.view.ViewGroup p1, int p2)
    {
        return this.i(p1, p2);
    }

    protected com.yunke.material.card.LableDialogCard i(android.view.ViewGroup p2, int p3)
    {
        return new com.yunke.material.card.LableDialogCard(p2, com.yunke.material.h0.a(this.d));
    }
}
