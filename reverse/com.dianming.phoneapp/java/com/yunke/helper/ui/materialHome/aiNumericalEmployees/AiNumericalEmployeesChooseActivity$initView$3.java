package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesChooseActivity$initView$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity a;

    AiNumericalEmployeesChooseActivity$initView$3(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p12, "it");
        if (p12.booleanValue()) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity v12_3 = this.a;
            com.yunke.repository.model.GetChooseEnterpriseBodyModel v0_1 = new com.yunke.repository.model.GetChooseEnterpriseBodyModel(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            v0_1.setRobotType("2");
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.T(v12_3, v0_1);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.K(this.a);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
