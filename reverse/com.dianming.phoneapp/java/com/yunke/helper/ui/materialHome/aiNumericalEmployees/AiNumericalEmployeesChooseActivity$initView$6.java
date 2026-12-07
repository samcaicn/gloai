package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesChooseActivity$initView$6 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity a;

    AiNumericalEmployeesChooseActivity$initView$6(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onPageSelected(int p3)
    {
        super.onPageSelected(p3);
        if (p3 != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.a.X().get(p3), "阿里百炼")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a.X().get(p3), "自有员工")) {
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.U(this.a, 1);
                }
                return;
            } else {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.U(this.a, 2);
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.U(this.a, 0);
            return;
        }
    }
}
