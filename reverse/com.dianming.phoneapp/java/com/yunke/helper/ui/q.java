package com.yunke.helper.ui;
public final synthetic class q implements com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener {
    public final synthetic com.yunke.helper.ui.AddNearPeopleActivity a;
    public final synthetic android.app.Activity b;

    public synthetic q(com.yunke.helper.ui.AddNearPeopleActivity p1, android.app.Activity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onOffsetChanged(com.google.android.material.appbar.AppBarLayout p3, int p4)
    {
        com.yunke.helper.ui.AddNearPeopleActivity.M(this.a, this.b, p3, p4);
        return;
    }
}
