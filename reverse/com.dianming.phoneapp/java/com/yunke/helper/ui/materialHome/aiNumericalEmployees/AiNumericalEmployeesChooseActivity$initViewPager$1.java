package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesChooseActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity a;
    final synthetic com.yunke.repository.model.GetChooseEnterpriseBodyModel b;

    AiNumericalEmployeesChooseActivity$initViewPager$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p1, com.yunke.repository.model.GetChooseEnterpriseBodyModel p2)
    {
        this.a = p1;
        this.b = p2;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p5)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$Companion v0_1;
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment$Companion v0_0 = this.b;
        if ((v0_0 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0.getRobotType(), "2"))) {
            v0_1 = 0;
        } else {
            v0_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.O(this.a);
        }
        if (p5 != null) {
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment v5_4;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((String) this.a.X().get(p5)), "阿里百炼")) {
                v5_4 = "1";
            } else {
                v5_4 = "3";
            }
            return com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.o.a(v5_4, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.N(this.a), this.b);
        } else {
            if (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
                if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.P(this.a)) {
                    return com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseFragment.g.a("0", com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.N(this.a), v0_1, this.b);
                } else {
                    return com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseFragment.g.a("0", com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.N(this.a), v0_1, this.b);
                }
            } else {
                return com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.g.a("0", com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.N(this.a), v0_1, this.b);
            }
        }
    }

    public int getItemCount()
    {
        return this.a.X().size();
    }
}
