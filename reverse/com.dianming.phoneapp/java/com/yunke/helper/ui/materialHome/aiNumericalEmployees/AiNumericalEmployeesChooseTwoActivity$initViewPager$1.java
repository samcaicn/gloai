package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesChooseTwoActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity a;

    AiNumericalEmployeesChooseTwoActivity$initViewPager$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p4)
    {
        return com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment.n.a(String.valueOf(p4), com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity.N(this.a), com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity.M(this.a));
    }

    public int getItemCount()
    {
        return this.a.R().size();
    }
}
