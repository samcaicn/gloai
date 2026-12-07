package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class AiNumericalEmployeesBaseTwoFragment$initViewPager$2 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment a;

    AiNumericalEmployeesBaseTwoFragment$initViewPager$2(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onPageSelected(int p2)
    {
        super.onPageSelected(p2);
        if (p2 == null) {
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.r(this.a, 0);
            return;
        } else {
            if (p2 == 1) {
                com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.r(this.a, 1);
                return;
            } else {
                return;
            }
        }
    }
}
