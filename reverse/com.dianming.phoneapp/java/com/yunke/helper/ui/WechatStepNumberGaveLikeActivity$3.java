package com.yunke.helper.ui;
 class WechatStepNumberGaveLikeActivity$3 extends com.yunke.net.a {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.ui.WechatStepNumberGaveLikeActivity b;

    WechatStepNumberGaveLikeActivity$3(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v5_3 = ((com.yunke.common.net.entity.StatsInfoEntity) p5.getData());
        if (v5_3 != null) {
            com.yunke.helper.ui.WechatStepNumberGaveLikeActivity.L(this.b).a(this.a, "无限制", String.valueOf(v5_3.getCount()), "累计点赞");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
