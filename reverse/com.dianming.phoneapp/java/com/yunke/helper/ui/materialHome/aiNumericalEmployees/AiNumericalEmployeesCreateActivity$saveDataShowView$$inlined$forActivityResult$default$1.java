package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity$saveDataShowView$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    public AiNumericalEmployeesCreateActivity$saveDataShowView$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p7)
    {
        int v7_2;
        int v7_1 = p7.getData();
        if (v7_1 == 0) {
            v7_2 = 0;
        } else {
            v7_2 = Boolean.valueOf(v7_1.getBooleanExtra("refresh", 0));
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v7_2, Boolean.TRUE)) {
            int v7_6;
            int v7_5 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.S(this.a);
            if (v7_5 == 0) {
                v7_6 = 0;
            } else {
                String v3_1 = com.yunke.util.GsonUtils.a.d(v7_5);
                StringBuilder v4_1 = new StringBuilder();
                v4_1.append("---listData--");
                v4_1.append(v3_1);
                com.yunke.util.LogUtils.a.c(v4_1.toString());
                String v2_2 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.R(this.a);
                if (v2_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appInstanceAdapter");
                    v2_2 = 0;
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_5, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.helper.entity.AiAppInstanceEntity>");
                v2_2.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v7_5));
                v7_6 = kotlin.Unit.INSTANCE;
            }
            if (v7_6 == 0) {
                com.yunke.util.LogUtils.a.c("---listData--1111");
                int v7_10 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.R(this.a);
                if (v7_10 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appInstanceAdapter");
                    v7_10 = 0;
                }
                v7_10.setNewInstance(0);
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
