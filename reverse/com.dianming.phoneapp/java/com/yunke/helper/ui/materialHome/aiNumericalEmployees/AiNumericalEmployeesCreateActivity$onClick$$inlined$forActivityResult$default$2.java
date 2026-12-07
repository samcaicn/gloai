package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$2 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    public AiNumericalEmployeesCreateActivity$onClick$$inlined$forActivityResult$default$2(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p5)
    {
        java.util.List v5_1 = p5.getData();
        if (v5_1 != null) {
            java.util.List v5_8 = v5_1.getStringExtra("data");
            if (v5_8 != null) {
                com.yunke.util.j.a("getChooseId1", v5_8);
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter v1 = 0;
                if (!android.text.TextUtils.isEmpty(v5_8)) {
                    reflect.Type v0_3 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$onClick$5$1$type$1().getType();
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesFileAdapter v3_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.X(this.a);
                    if (v3_1 != null) {
                        v1 = v3_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                    }
                    v1.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(new com.google.gson.Gson().fromJson(v5_8, v0_3)));
                } else {
                    java.util.List v5_5 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.X(this.a);
                    if (v5_5 != null) {
                        v1 = v5_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                    }
                    v1.setNewInstance(new java.util.ArrayList());
                    return;
                }
            }
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
