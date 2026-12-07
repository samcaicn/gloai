package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesCreateActivity$initView$10 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$initView$10(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.DocumentEntity p3)
    {
        if ((kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.b0(this.a), "5")) && (com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.W(this.a) != null)) {
            if ((p3 == null) || (android.text.TextUtils.isEmpty(p3.getId()))) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v3_2 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.W(this.a);
                if (v3_2 != null) {
                    v3_2.setError(1);
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v3_4 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.W(this.a);
                if (v3_4 != null) {
                    v3_4.setErrorMsg("文档创建失败，请重试");
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v3_5 = this.a;
                com.yunke.common.net.entity.MaterialMsgsEntity v1_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.W(v3_5);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.Q(v3_5, v1_1);
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v3_7 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.Y(this.a);
                if (v3_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
                    v3_7 = 0;
                }
                v3_7.t();
                com.yunke.common.util.a.b(this.a, "文档创建失败，请重试");
            } else {
                com.yunke.common.net.entity.MaterialMsgsEntity v0_7 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.W(this.a);
                if (v0_7 != null) {
                    v0_7.setFileId(p3.getId());
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v3_12 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.W(this.a);
                if (v3_12 != null) {
                    v3_12.setError(0);
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v3_13 = this.a;
                com.yunke.common.net.entity.MaterialMsgsEntity v0_10 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.W(v3_13);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10);
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.Q(v3_13, v0_10);
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.m0(this.a);
                return;
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.DocumentEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
