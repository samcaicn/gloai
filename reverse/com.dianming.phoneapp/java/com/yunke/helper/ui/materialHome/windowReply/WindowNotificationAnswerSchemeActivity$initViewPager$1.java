package com.yunke.helper.ui.materialHome.windowReply;
public final class WindowNotificationAnswerSchemeActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {

    WindowNotificationAnswerSchemeActivity$initViewPager$1(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity p1)
    {
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p2)
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v2_1;
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v0_1 = new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment();
        if (p2 != null) {
            v2_1 = 2;
        } else {
            v2_1 = 1;
        }
        return v0_1.A(v2_1);
    }

    public int getItemCount()
    {
        int v0_1 = com.yunke.login.l0.C().companyCode;
        if ((v0_1 != 0) && (v0_1.length() != 0)) {
            return 2;
        } else {
            return 1;
        }
    }
}
