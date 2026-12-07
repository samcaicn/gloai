package com.yunke.helper.ui;
 class WithoutDisturbDetectDieFansActivity$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity a;

    WithoutDisturbDetectDieFansActivity$3(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.W(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
