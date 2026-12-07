package com.yunke.helper.ui;
 class WindowSelectSaleLable$3 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic CharSequence b;
    final synthetic com.yunke.helper.ui.WindowSelectSaleLable c;

    WindowSelectSaleLable$3(com.yunke.helper.ui.WindowSelectSaleLable p1, String p2, CharSequence p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p4)
    {
        com.yunke.helper.ui.WindowSelectSaleLable.d(this.c).a(p4.getData(), this.a, this.b);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
