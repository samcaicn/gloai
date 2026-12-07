package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesChooseActivity$initView$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity a;

    AiNumericalEmployeesChooseActivity$initView$2(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p2)
    {
        if ((p2 == null) || (p2.isEmpty())) {
            this.a.X().remove("自有员工");
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.S(this.a, 1);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity.K(this.a);
        return;
    }
}
