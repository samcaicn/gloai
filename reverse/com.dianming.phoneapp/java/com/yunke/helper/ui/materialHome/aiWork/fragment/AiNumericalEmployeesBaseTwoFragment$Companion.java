package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class AiNumericalEmployeesBaseTwoFragment$Companion {

    private AiNumericalEmployeesBaseTwoFragment$Companion()
    {
        return;
    }

    public synthetic AiNumericalEmployeesBaseTwoFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment a(String p4, boolean p5, boolean p6, com.yunke.repository.model.GetChooseEnterpriseBodyModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "position");
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment v1_1 = new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment();
        android.os.Bundle v2_1 = new android.os.Bundle();
        v2_1.putString("position", p4);
        v2_1.putBoolean("isFromGetDetails", p5);
        v2_1.putBoolean("isOnlyOne", p6);
        if (p7 != null) {
            v2_1.putSerializable("chooseModel", p7);
        }
        v1_1.setArguments(v2_1);
        return v1_1;
    }
}
