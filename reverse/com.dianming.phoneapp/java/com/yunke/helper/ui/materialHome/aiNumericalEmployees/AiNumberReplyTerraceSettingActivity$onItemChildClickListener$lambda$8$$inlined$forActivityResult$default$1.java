package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumberReplyTerraceSettingActivity$onItemChildClickListener$lambda$8$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity a;

    public AiNumberReplyTerraceSettingActivity$onItemChildClickListener$lambda$8$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p7)
    {
        java.util.List v7_1 = p7.getData();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity v0_0 = -1;
        if (v7_1 != null) {
            v0_0 = v7_1.getIntExtra("position", -1);
        }
        if (v0_0 >= null) {
            com.google.gson.Gson v1_0 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity.M(this.a);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyWindowAdapter v3 = 0;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v1_0 = 0;
            }
            if (v0_0 < v1_0.getData().size()) {
                com.google.gson.Gson v1_3;
                if (v7_1 == null) {
                    v1_3 = 0;
                } else {
                    v1_3 = v7_1.getStringExtra("data");
                }
                com.google.gson.Gson v1_6 = ((com.yunke.repository.model.GetNumberChooseReplyModel) com.yunke.util.GsonUtils.a.a(v1_3, com.yunke.repository.model.GetNumberChooseReplyModel));
                if (v1_6 != null) {
                    java.util.List v4_2 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity.M(this.a);
                    if (v4_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                        v4_2 = 0;
                    }
                    v4_2.getData().set(v0_0, v1_6);
                    com.google.gson.Gson v1_9 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity.M(this.a);
                    if (v1_9 != null) {
                        v3 = v1_9;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                    }
                    v3.notifyItemChanged(v0_0);
                    if (v7_1 != null) {
                        java.util.List v7_2 = v7_1.getStringExtra("msgReplyConfigs");
                        if (v7_2 != null) {
                            java.util.List v7_4 = ((java.util.List) new com.google.gson.Gson().fromJson(v7_2, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity$onItemChildClickListener$1$2$1$type$1().getType()));
                            if ((v7_4 != null) && (!v7_4.isEmpty())) {
                                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity.N(this.a, kotlin.collections.CollectionsKt.toMutableList(v7_4));
                            }
                        }
                    }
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
