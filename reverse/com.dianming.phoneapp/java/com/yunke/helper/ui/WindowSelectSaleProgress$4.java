package com.yunke.helper.ui;
 class WindowSelectSaleProgress$4 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic CharSequence b;
    final synthetic com.yunke.helper.ui.WindowSelectSaleProgress c;

    WindowSelectSaleProgress$4(com.yunke.helper.ui.WindowSelectSaleProgress p1, String p2, CharSequence p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p5)
    {
        if (p5.getData() != null) {
            com.yunke.helper.ui.SaleProgressBaseRecyclerAdapter v0_4 = p5.getData().iterator();
            while (v0_4.hasNext()) {
                com.yunke.common.net.entity.SaleProgressEntity v1_1 = ((com.yunke.common.net.entity.SaleProgressEntity) v0_4.next());
                v1_1.setCustomerId(this.a);
                if ((!android.text.TextUtils.isEmpty(this.b)) && (android.text.TextUtils.equals(v1_1.getName(), this.b))) {
                    v1_1.setChecked(1);
                }
            }
        }
        com.yunke.helper.ui.WindowSelectSaleProgress.d(this.c).h(p5.getData());
        com.yunke.helper.ui.WindowSelectSaleProgress.d(this.c).notifyDataSetChanged();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
