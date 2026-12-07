package com.yunke.helper.ui.materialHome.windowReply;
public final class WindowNotificationAnswerSchemeActivity$initViewPager$2 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity a;

    WindowNotificationAnswerSchemeActivity$initViewPager$2(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onPageScrollStateChanged(int p1)
    {
        super.onPageScrollStateChanged(p1);
        return;
    }

    public void onPageScrolled(int p1, float p2, int p3)
    {
        super.onPageScrolled(p1, p2, p3);
        return;
    }

    public void onPageSelected(int p7)
    {
        super.onPageSelected(p7);
        android.widget.TextView v0_4 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity.J(this.a);
        com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding v1 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        int v5;
        int v3 = 0;
        if (p7 != 0) {
            v5 = 0;
        } else {
            v5 = 1;
        }
        v0_4.tvTabLeft.setSelected(v5);
        android.widget.TextView v0_2 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity.J(this.a);
        if (v0_2 != null) {
            v1 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (p7 == 1) {
            v3 = 1;
        }
        v1.tvTabRight.setSelected(v3);
        return;
    }
}
