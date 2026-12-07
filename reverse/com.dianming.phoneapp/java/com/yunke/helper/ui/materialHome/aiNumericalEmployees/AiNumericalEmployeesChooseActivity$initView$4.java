package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesChooseActivity$initView$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity a;

    AiNumericalEmployeesChooseActivity$initView$4(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.GetChooseEnterpriseBodyModel p12)
    {
        com.yunke.util.j.a("choose-----", "choose");
        if (p12 != null) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.Q(this.a, p12.isModify());
            if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.M(this.a)) {
                android.widget.ImageView v0_3 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.L(this.a);
                if (v0_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_3 = 0;
                }
                v0_3.ivCreate.setVisibility(8);
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.T(this.a, p12);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.K(this.a);
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity v12_2 = this.a;
            android.widget.ImageView v0_8 = new com.yunke.repository.model.GetChooseEnterpriseBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            v0_8.setRobotType("2");
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.T(v12_2, v0_8);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.K(this.a);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
