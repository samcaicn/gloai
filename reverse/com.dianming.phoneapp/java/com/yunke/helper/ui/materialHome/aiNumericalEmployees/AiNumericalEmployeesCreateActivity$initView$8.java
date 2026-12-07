package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesCreateActivity$initView$8 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$initView$8(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "isSuccess");
        if (!p2.booleanValue()) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v2_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.Y(this.a);
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
                v2_1 = 0;
            }
            v2_1.t();
            com.yunke.common.util.a.b(this.a, "更新智能体失败");
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.v0(this.a);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
