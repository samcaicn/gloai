package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiNumericalEmployeesCreateActivity$initView$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$initView$2(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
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

    public final void invoke(java.util.List p11)
    {
        if (com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.c0(this.a) == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
        }
        int v0_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.c0(this.a);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v2 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            v0_1 = 0;
        }
        if (v0_1.getData() != null) {
            int v0_4 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.c0(this.a);
            if (v0_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                v0_4 = 0;
            }
            if (!v0_4.getData().isEmpty()) {
                return;
            }
        }
        int v0_9 = new java.util.ArrayList();
        int v3 = p11.size();
        int v4 = 0;
        while (v4 < v3) {
            com.yunke.repository.model.GetEnterpriseHostingListModel v5_1 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) p11.get(v4));
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getTaskType(), "101")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getTaskType(), "104")) || (kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getTaskType(), "17")))) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getTaskType(), "101")) {
                    com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.n0(this.a);
                    v0_9.add(v5_1);
                }
            } else {
                v0_9.add(v5_1);
            }
            v4++;
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v11_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.k(v0_9);
        if ((v11_2 != null) && (!v11_2.isEmpty())) {
            int v0_12 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.c0(this.a);
            if (v0_12 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                v0_12 = 0;
            }
            v0_12.addData(v11_2);
        } else {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v11_4 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.c0(this.a);
            if (v11_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
                v11_4 = 0;
            }
            v11_4.setNewInstance(0);
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesTaskAdapter v11_6 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.c0(this.a);
        if (v11_6 != null) {
            v2 = v11_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
        }
        v2.notifyDataSetChanged();
        return;
    }
}
