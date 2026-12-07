package com.yunke.helper.ui.materialHome.aiWork;
public final class AiCustomerProfileSettingActivity$initLabelAdapter$1$getView$view$1 implements com.yunke.helper.ui.notificationAuto.view.AnswerLabelView$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity a;
    final synthetic int b;

    AiCustomerProfileSettingActivity$initLabelAdapter$1$getView$view$1(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "string");
        java.util.ArrayList v0_2 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity.N(this.a);
        if (v0_2 != null) {
            v0_2.add(0, p3);
        }
        int v3_1 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity.M(this.a);
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
            v3_1 = 0;
        }
        v3_1.e();
        return;
    }

    public void onDelete()
    {
        int v0_3 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity.N(this.a);
        if (v0_3 != 0) {
            v0_3.remove(this.b);
        }
        int v0_1 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity.M(this.a);
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
            v0_1 = 0;
        }
        v0_1.e();
        return;
    }
}
