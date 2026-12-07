package com.yunke.helper.ui.materialHome.aiWork;
final class AiCustomerProfileAnalysisActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity a;

    AiCustomerProfileAnalysisActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.AutoReplyCountEntity p6)
    {
        if (p6 != null) {
            android.widget.TextView v0_0 = this.a;
            com.yunke.helper.ui.databinding.ActivityAiCustomerProfileAnalysisBinding v2_3 = com.yunke.util.GsonUtils.a.d(p6);
            String v3_3 = new StringBuilder();
            v3_3.append("--it次数--");
            v3_3.append(v2_3);
            com.yunke.util.LogUtils.a.c(v3_3.toString());
            String v1_0 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.K(v0_0);
            com.yunke.helper.ui.databinding.ActivityAiCustomerProfileAnalysisBinding v2_1 = 0;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            v1_0.tvInteraction.setText(String.valueOf(p6.getTotal()));
            String v1_3 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.K(v0_0);
            if (v1_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            v1_3.tvNowInteraction.setText(String.valueOf(p6.getToday()));
            android.widget.TextView v0_1 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.K(v0_0);
            if (v0_1 != null) {
                v2_1 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.TextView v0_2 = v2_1.tvConsumptionPoints;
            String v1_5 = p6.getConsumedPoints();
            String v6_2 = new StringBuilder();
            v6_2.append("已消耗");
            v6_2.append(v1_5);
            v6_2.append("AI点数");
            v0_2.setText(v6_2.toString());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.AutoReplyCountEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
