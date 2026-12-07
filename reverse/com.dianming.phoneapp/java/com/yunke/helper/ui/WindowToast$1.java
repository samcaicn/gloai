package com.yunke.helper.ui;
 class WindowToast$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.WindowToast a;

    WindowToast$1(com.yunke.helper.ui.WindowToast p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.helper.ui.WindowToast.e(this.a);
        com.yunke.common.utils.b0.r("key_frequency_switch", new java.util.Date().getTime());
        com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.UiApp.mContext).getFunctionalFrequencyDao().updateFrequency(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name());
        com.yunke.helper.ui.FloatWindowUtils.Q().P("fl_toast");
        return;
    }
}
