package com.yunke.helper.ui;
public final class SendMoneyScriptLibraryActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic com.yunke.helper.ui.SendMoneyScriptLibraryActivity a;

    SendMoneyScriptLibraryActivity$initViewPager$1(com.yunke.helper.ui.SendMoneyScriptLibraryActivity p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p5)
    {
        int v1_8 = com.yunke.helper.ui.SendMoneyScriptLibraryActivity.K(this.a)[p5];
        String v2_4 = new StringBuilder();
        v2_4.append("当前点击的  ");
        v2_4.append(v1_8);
        v2_4.append("     ---poooo");
        v2_4.append(p5);
        com.yunke.util.LogUtils.a.c(v2_4.toString());
        com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment v0_2 = new com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment();
        int v1_6 = com.yunke.helper.ui.SendMoneyScriptLibraryActivity.K(this.a)[p5].getId();
        com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment v5_2 = com.yunke.helper.ui.SendMoneyScriptLibraryActivity.K(this.a)[p5].getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "titleTab[position].name");
        return v0_2.y(v1_6, v5_2);
    }

    public int getItemCount()
    {
        return com.yunke.helper.ui.SendMoneyScriptLibraryActivity.K(this.a).length;
    }
}
