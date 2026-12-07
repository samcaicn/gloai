package com.yunke.helper.ui.materialHome.aiWork;
final class AiWeChatGrowUpNewActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity a;

    AiWeChatGrowUpNewActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.AutoReplyCountEntity p6)
    {
        if (p6 != null) {
            android.widget.TextView v0_6 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity.K(this.a);
            String v1_0 = 0;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            v0_6.tvInteraction.setText(String.valueOf(p6.getTotal()));
            android.widget.TextView v0_2 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity.K(this.a);
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.tvNowInteraction.setText(String.valueOf(p6.getToday()));
            android.widget.TextView v0_5 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity.K(this.a);
            if (v0_5 != null) {
                v1_0 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v6_3;
            android.widget.TextView v0_7 = v1_0.tvConsumptionPoints;
            if (p6.getConsumedPoints() != 0) {
                String v1_3 = p6.getConsumedPoints();
                String v6_2 = new StringBuilder();
                v6_2.append("已消耗");
                v6_2.append(v1_3);
                v6_2.append("AI点数");
                v6_3 = v6_2.toString();
            } else {
                v6_3 = "已消耗0AI点数";
            }
            v0_7.setText(v6_3);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.AutoReplyCountEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
