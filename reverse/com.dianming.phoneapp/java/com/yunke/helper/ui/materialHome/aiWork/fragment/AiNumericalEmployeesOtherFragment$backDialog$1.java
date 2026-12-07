package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class AiNumericalEmployeesOtherFragment$backDialog$1 implements com.yunke.helper.dialog.AiNumbericalDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment a;

    AiNumericalEmployeesOtherFragment$backDialog$1(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment v0_2 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.u(this.a);
        androidx.fragment.app.FragmentActivity v1_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        android.content.Intent v2_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment v0_1 = v0_2.getData().iterator();
        while (v0_1.hasNext()) {
            Class v3_1 = v0_1.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.EnterpriseEntity) v3_1).getId(), com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.t(v2_0))) {
                v1_0 = v3_1;
                break;
            }
        }
        androidx.fragment.app.FragmentActivity v1_1 = ((com.yunke.common.net.entity.EnterpriseEntity) v1_0);
        if (v1_1 != null) {
            com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment v0_3 = this.a;
            android.content.Intent v2_2 = new android.content.Intent();
            v2_2.putExtra("chooseRobotId", v1_1.getId());
            v2_2.putExtra("chooseRobotName", v1_1.getName());
            v2_2.putExtra("onlyOne", 0);
            v2_2.putExtra("isOpen", v1_1.isChoose());
            v2_2.putExtra("isOther", 1);
            androidx.fragment.app.FragmentActivity v1_4 = com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesOtherFragment.v(v0_3);
            if (v1_4 == null) {
                v1_4 = "3";
            }
            v2_2.putExtra("robotType", v1_4);
            v2_2.setClass(v0_3.requireActivity(), com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity);
            v0_3.startActivity(v2_2);
        }
        return;
    }
}
