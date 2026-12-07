package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesCreateActivity$initView$13 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$initView$13(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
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

    public final void invoke(java.util.List p5)
    {
        if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.f0(this.a)) {
            String v1_3 = com.yunke.util.GsonUtils.a.d(p5);
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("---replyTypeList--");
            v2_1.append(v1_3);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            int v0_2 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.a0(this.a);
            if (v0_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v0_2 = 0;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p5, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.repository.model.GetNumberChooseReplyModel>");
            v0_2.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p5));
            return;
        } else {
            return;
        }
    }
}
