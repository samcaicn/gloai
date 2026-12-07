package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity$showChooseFileDialog$1$clickBtn$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    public AiNumericalEmployeesCreateActivity$showChooseFileDialog$1$clickBtn$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p4)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v4_6;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v4_1 = p4.getData();
        int v0_0 = 0;
        if (v4_1 == null) {
            v4_6 = 0;
        } else {
            v4_6 = v4_1.getStringExtra("chooseBeanJson");
        }
        com.yunke.util.j.a("List===", String.valueOf(v4_6));
        if (!android.text.TextUtils.isEmpty(v4_6)) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v4_2 = new com.google.gson.Gson().fromJson(v4_6, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$showChooseFileDialog$1$clickBtn$2$json$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "Gson().fromJson<List<Mat…                        )");
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity v4_3 = ((java.util.List) v4_2);
            String v1_5 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.X(this.a);
            if (v1_5 != null) {
                v0_0 = v1_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
            }
            v0_0.setNewInstance(kotlin.collections.CollectionsKt.toMutableList(v4_3));
            this.a.l1(1);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
