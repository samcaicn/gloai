package com.yunke.helper.ui.materialHome;
public final synthetic class f implements android.widget.CompoundButton$OnCheckedChangeListener {
    public final synthetic String a;
    public final synthetic com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity b;

    public synthetic f(String p1, com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onCheckedChanged(android.widget.CompoundButton p3, boolean p4)
    {
        com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.P(this.a, this.b, p3, p4);
        return;
    }
}
