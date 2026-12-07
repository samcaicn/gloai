package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class AiNumericalEmployeesTwoFragment$Companion {

    private AiNumericalEmployeesTwoFragment$Companion()
    {
        return;
    }

    public synthetic AiNumericalEmployeesTwoFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment a(String p4, boolean p5, com.yunke.repository.model.GetChooseEnterpriseBodyModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "position");
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment v1_1 = new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesTwoFragment();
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
