package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesCreateActivity$initView$12 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$initView$12(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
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

    public final void invoke(java.util.List p6)
    {
        if ((!com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.f0(this.a)) && ((p6 != null) && (!p6.isEmpty()))) {
            String v0_1 = com.yunke.util.GsonUtils.a.d(p6);
            com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v1_1 = new StringBuilder();
            v1_1.append("ai---list---");
            v1_1.append(v0_1);
            com.yunke.util.j.a("LogIntercepto", v1_1.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
            android.widget.TextView v6_1 = p6.iterator();
            do {
                String v0_6;
                com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v1_3 = 0;
                if (!v6_1.hasNext()) {
                    v0_6 = 0;
                    break;
                } else {
                    v0_6 = v6_1.next();
                }
            } while(!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseAiListModel) v0_6).getName(), "豆包pro_32k"));
            String v0_7 = ((com.yunke.repository.model.GetEnterpriseAiListModel) v0_6);
            if (v0_7 != null) {
                android.widget.TextView v6_2 = this.a;
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.o0(v6_2, v0_7.getId());
                android.widget.ImageView v2_6 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(v6_2);
                if (v2_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_6 = 0;
                }
                v2_6.tvAiName.setText(v0_7.getName());
                if (android.text.TextUtils.isEmpty(v0_7.getLogo())) {
                    String v0_10 = com.bumptech.glide.b.I(v6_2).M(Integer.valueOf(2131232364));
                    android.widget.ImageView v2_12 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(v6_2);
                    if (v2_12 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_12 = 0;
                    }
                    v0_10.p1(v2_12.ivAi);
                } else {
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.p0(v6_2, v0_7.getLogo());
                    String v0_13 = com.bumptech.glide.b.I(v6_2).O(v0_7.getLogo());
                    android.widget.ImageView v2_16 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(v6_2);
                    if (v2_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_16 = 0;
                    }
                    v0_13.p1(v2_16.ivAi);
                }
                android.widget.TextView v6_3 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(v6_2);
                if (v6_3 != null) {
                    v1_3 = v6_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_3.tvAiModelSetting.setText("更换");
            }
        }
        return;
    }
}
