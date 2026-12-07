package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesCreateActivity$initView$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$initView$3(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p6)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v0_0 = com.yunke.util.GsonUtils.a;
        String v1_7 = v0_0.d(Integer.valueOf(p6.getIdleTime()));
        String v2_0 = v0_0.d(p6.getPlatform());
        String v3_1 = v0_0.d(p6.getRobotInfo());
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v0_1 = v0_0.d(p6.getYxzRobotInfo());
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append(v1_7);
        v4_2.append("----");
        v4_2.append(v2_0);
        v4_2.append("---");
        v4_2.append(v3_1);
        v4_2.append("----");
        v4_2.append(v0_1);
        com.yunke.util.j.a("LogIntercepto---", v4_2.toString());
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.s0(this.a, p6.isModify());
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v0_4 = p6.getMsgReplyConfigs();
        if ((v0_4 != null) && (!v0_4.isEmpty())) {
            this.a.k1(p6.getMsgReplyConfigs());
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.h0(this.a);
        if (!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.f0(this.a)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.b0(this.a), "5")) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v0_13 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.O(v0_13, p6);
                return;
            } else {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v0_14 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.P(v0_14, p6);
                return;
            }
        } else {
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
