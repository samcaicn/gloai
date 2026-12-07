package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    public AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$6(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p3)
    {
        int v3_2;
        int v3_1 = p3.getData();
        android.widget.EditText v0_0 = 0;
        if (v3_1 == 0) {
            v3_2 = 0;
        } else {
            v3_2 = v3_1.getStringExtra("text");
        }
        if (!android.text.TextUtils.isEmpty(v3_2)) {
            String v1_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
            if (v1_1 != null) {
                v0_0 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.etDescribe.setText(v3_2);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
