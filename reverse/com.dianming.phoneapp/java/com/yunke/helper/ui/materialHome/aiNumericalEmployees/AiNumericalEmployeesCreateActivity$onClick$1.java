package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesCreateActivity$onClick$1 implements com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseTimeEmployDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity a;

    AiNumericalEmployeesCreateActivity$onClick$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "leftText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rightText");
        android.widget.TextView v0_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity.T(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.TextView v0_2 = v0_1.tvChooseTime;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append(" 至 ");
        v1_1.append(p4);
        v0_2.setText(v1_1.toString());
        return;
    }
}
