package com.yunke.home.ui.script;
public final class RoomScriptListFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.script.RoomScriptListFragment a;

    public RoomScriptListFragment$b(com.yunke.home.ui.script.RoomScriptListFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p1)
    {
        int v0_3;
        int v0_2 = this.a.requireActivity();
        if (!(v0_2 instanceof com.yunke.home.ui.script.b)) {
            v0_3 = 0;
        } else {
            v0_3 = ((com.yunke.home.ui.script.b) v0_2);
        }
        if (v0_3 != 0) {
            v0_3.a();
        }
        return;
    }

    public void onTitleClick(com.hjq.bar.TitleBar p1)
    {
        return;
    }
}
