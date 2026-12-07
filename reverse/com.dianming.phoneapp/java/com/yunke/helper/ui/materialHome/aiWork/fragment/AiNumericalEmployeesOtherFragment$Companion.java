package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class AiNumericalEmployeesOtherFragment$Companion {

    private AiNumericalEmployeesOtherFragment$Companion()
    {
        return;
    }

    public synthetic AiNumericalEmployeesOtherFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment a(String p4, boolean p5, com.yunke.repository.model.GetChooseEnterpriseBodyModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "position");
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment v1_1 = new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment();
        android.os.Bundle v2_1 = new android.os.Bundle();
        v2_1.putString("position", p4);
        v2_1.putBoolean("isFromGetDetails", p5);
        if (p6 != null) {
            v2_1.putSerializable("chooseModel", p6);
        }
        v1_1.setArguments(v2_1);
        return v1_1;
    }
}
