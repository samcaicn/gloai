package com.yunke.helper.ui;
 class SearchAddActivity$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RequestLoadingDialog a;
    final synthetic com.yunke.helper.ui.SearchAddActivity b;

    SearchAddActivity$3(com.yunke.helper.ui.SearchAddActivity p1, com.yunke.helper.ui.RequestLoadingDialog p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        this.a.cancel();
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.a.cancel();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        this.a.cancel();
        com.yunke.helper.ui.SearchAddActivity.Q(this.b).e(((com.yunke.entity.YunkeListEntity) p2.getData()).getDataDataList());
        com.yunke.helper.ui.SearchAddActivity.Q(this.b).notifyDataSetChanged();
        com.yunke.helper.ui.SearchAddActivity.R(this.b).setText("全选(0)");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
