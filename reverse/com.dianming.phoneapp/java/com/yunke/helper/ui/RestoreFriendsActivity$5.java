package com.yunke.helper.ui;
 class RestoreFriendsActivity$5 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RestoreFriendsActivity a;

    RestoreFriendsActivity$5(com.yunke.helper.ui.RestoreFriendsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        com.yunke.helper.ui.RestoreFriendsActivity.K(this.a).setChecked(0);
        com.yunke.helper.ui.RestoreFriendsActivity.L(this.a).setText("已选择项（0）");
        if (p3.getData() != null) {
            com.yunke.helper.ui.RestoreFriendsActivity.M(this.a).e(p3.getData());
            com.yunke.helper.ui.RestoreFriendsActivity.M(this.a).notifyDataSetChanged();
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
