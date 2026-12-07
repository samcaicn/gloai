package com.yunke.helper.ui.xhs;
public final synthetic class a implements android.view.ViewTreeObserver$OnGlobalLayoutListener {
    public final synthetic android.view.View a;
    public final synthetic com.yunke.helper.ui.xhs.SettingNumberToOneView b;

    public synthetic a(android.view.View p1, com.yunke.helper.ui.xhs.SettingNumberToOneView p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onGlobalLayout()
    {
        com.yunke.helper.ui.xhs.SettingNumberToOneView.f(this.a, this.b);
        return;
    }
}
