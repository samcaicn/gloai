package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$4 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    public AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$4(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p5)
    {
        com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v1_3;
        com.bumptech.glide.l v5_1 = p5.getData();
        android.widget.ImageView v0_0 = 0;
        if (v5_1 == null) {
            v1_3 = 0;
        } else {
            v1_3 = v5_1.getStringExtra("name");
        }
        String v3_0;
        android.widget.TextView v2_4 = this.a;
        if (v5_1 == null) {
            v3_0 = 0;
        } else {
            v3_0 = v5_1.getStringExtra("id");
        }
        com.bumptech.glide.l v5_2;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.o0(v2_4, String.valueOf(v3_0));
        if (v5_1 == null) {
            v5_2 = 0;
        } else {
            v5_2 = v5_1.getStringExtra("icon");
        }
        android.widget.TextView v2_2 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        v2_2.tvAiName.setText(v1_3);
        if (android.text.TextUtils.isEmpty(v5_2)) {
            com.bumptech.glide.l v5_5 = com.bumptech.glide.b.I(this.a).M(Integer.valueOf(2131232364));
            com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v1_5 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
            if (v1_5 != null) {
                v0_0 = v1_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5_5.p1(v0_0.ivAi);
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.p0(this.a, v5_2);
            com.bumptech.glide.l v5_6 = com.bumptech.glide.b.I(this.a).O(v5_2);
            com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesCreateBinding v1_11 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
            if (v1_11 != null) {
                v0_0 = v1_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5_6.p1(v0_0.ivAi);
            return;
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
