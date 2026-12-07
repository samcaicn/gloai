package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class AiNumericalEmployeesBaseTwoFragment$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment a;

    AiNumericalEmployeesBaseTwoFragment$initViewPager$1(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p4)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment v4_2;
        if (com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.q(this.a)) {
            v4_2 = "1";
        } else {
            v4_2 = String.valueOf(p4);
        }
        return com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.n.a(v4_2, com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.p(this.a), com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.o(this.a));
    }

    public int getItemCount()
    {
        if (!com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.q(this.a)) {
            return 2;
        } else {
            return 1;
        }
    }
}
