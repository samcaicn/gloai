package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryHomeActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic java.util.List a;

    ScriptLibraryHomeActivity$initViewPager$1(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p1, java.util.List p2)
    {
        this.a = p2;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p4)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment v0_1 = new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment();
        int v1_3 = ((com.yunke.common.net.entity.ScriptGroupEntity) this.a.get(p4)).getId();
        com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment v4_3 = ((com.yunke.common.net.entity.ScriptGroupEntity) this.a.get(p4)).getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "data[position].name");
        return v0_1.y(v1_3, v4_3);
    }

    public int getItemCount()
    {
        return this.a.size();
    }
}
