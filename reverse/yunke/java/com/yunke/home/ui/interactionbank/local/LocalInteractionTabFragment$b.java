package com.yunke.home.ui.interactionbank.local;
public final class LocalInteractionTabFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment a;

    public LocalInteractionTabFragment$b(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        if (com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment.C(this.a)) {
            this.a.requireActivity().setResult(-1);
        }
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p1)
    {
        this.a.Q();
        return;
    }
}
