package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$3 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    public AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$3(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p5)
    {
        java.util.List v5_4;
        java.util.List v5_1 = p5.getData();
        if (v5_1 == null) {
            v5_4 = 0;
        } else {
            v5_4 = v5_1.getStringExtra("data");
        }
        if (!android.text.TextUtils.isEmpty(v5_4)) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.x0(this.a, kotlin.jvm.internal.TypeIntrinsics.asMutableList(new com.google.gson.Gson().fromJson(v5_4, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$7$type$1().getType())), 0, 2, 0);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
