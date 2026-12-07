package com.yunke.helper.ui;
 class WindowSelectCustomerLable$4 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic java.util.List b;
    final synthetic com.yunke.helper.ui.WindowSelectCustomerLable c;

    WindowSelectCustomerLable$4(com.yunke.helper.ui.WindowSelectCustomerLable p1, String p2, java.util.List p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p4)
    {
        java.util.List v4_1;
        com.yunke.helper.ui.CustomerLableContainer v0_1 = com.yunke.helper.ui.WindowSelectCustomerLable.g(this.c);
        if (p4.getData() != null) {
            v4_1 = p4.getData();
        } else {
            v4_1 = new java.util.ArrayList();
        }
        v0_1.b(v4_1, this.a, this.b);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
