package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesChooseTwoActivity$initView$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity a;

    AiNumericalEmployeesChooseTwoActivity$initView$2(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.GetChooseEnterpriseBodyModel p3)
    {
        com.yunke.util.j.a("choose-----", "choose");
        if (p3 != null) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity v0_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity.L(this.a);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.ivCreate.setVisibility(8);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity.O(this.a, p3);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity.K(this.a);
            return;
        } else {
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
