package com.yunke.helper.ui;
 class AccurateGuestActivity$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.AccurateGuestActivity a;

    AccurateGuestActivity$3(com.yunke.helper.ui.AccurateGuestActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.helper.ui.AccurateGuestActivity.L(this.a).e(((com.yunke.entity.YunkeListEntity) p2.getData()).getDataDataList());
        com.yunke.helper.ui.AccurateGuestActivity.L(this.a).notifyDataSetChanged();
        com.yunke.helper.ui.AccurateGuestActivity.M(this.a).setText("全选（0）");
        com.yunke.common.utils.f.a();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
