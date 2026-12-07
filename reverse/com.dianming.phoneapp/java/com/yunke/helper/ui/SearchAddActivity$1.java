package com.yunke.helper.ui;
 class SearchAddActivity$1 extends com.yunke.net.a {
    final synthetic java.util.ArrayList a;
    final synthetic com.yunke.helper.ui.SearchAddActivity b;

    SearchAddActivity$1(com.yunke.helper.ui.SearchAddActivity p1, java.util.ArrayList p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        if (!android.text.TextUtils.isEmpty(p3.getMessage())) {
            new com.yunke.helper.ui.RequestLoadingErrorDialog(this.b, p3.getMessage()).show();
        }
        com.yunke.helper.ui.SearchAddActivity.P(this.b).cancel();
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        com.yunke.helper.ui.SearchAddActivity.T(this.b, this.a);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.helper.ui.SearchAddActivity.P(this.b).cancel();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
