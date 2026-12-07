package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity$showChooseFileDialog$1 implements com.yunke.helper.dialog.ChooseAiKnowledgeFileTypeDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$showChooseFileDialog$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "type");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, "1")) {
            com.demon.core.DeMonActivityResult v7_4 = this.a;
            android.content.Intent v0_3 = new android.content.Intent();
            int v1_2 = this.a;
            String v2_0 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.X(v1_2);
            java.util.List v3_0 = 0;
            if (v2_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                v2_0 = 0;
            }
            if (v2_0.getData() == null) {
                v0_3.putExtra("chooseJson", "");
            } else {
                String v2_2 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.X(v1_2);
                if (v2_2 != null) {
                    v3_0 = v2_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fileAdapter");
                }
                if (v3_0.getData().isEmpty()) {
                } else {
                    v0_3.putExtra("chooseJson", com.yunke.util.GsonUtils.a.d(v1_2.J0()));
                }
            }
            v0_3.putExtra("robotType", com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.b0(v1_2));
            v0_3.setClass(v1_2, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity);
            int v1_0 = this.a;
            com.demon.core.DeMonActivityResult v7_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v7_4);
            if (v7_2 != null) {
                v7_2.c(v0_3, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity$showChooseFileDialog$1$clickBtn$$inlined$forActivityResult$default$1(v1_0));
                return;
            } else {
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.l0(this.a);
            return;
        }
    }
}
