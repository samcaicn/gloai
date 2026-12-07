package com.yunke.helper.ui.materialHome.aiWork;
final class AiSnsActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity a;

    AiSnsActivity$initLiveData$3(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.AutoReplyCountEntity p5)
    {
        if (p5 != null) {
            android.widget.TextView v0_6 = com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.K(this.a);
            String v1_0 = 0;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            v0_6.tvInteraction.setText(String.valueOf(p5.getTotal()));
            android.widget.TextView v0_2 = com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.K(this.a);
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.tvNowInteraction.setText(String.valueOf(p5.getToday()));
            android.widget.TextView v0_5 = com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.K(this.a);
            if (v0_5 != null) {
                v1_0 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.TextView v0_7 = v1_0.tvAiCount;
            String v1_1 = p5.getConsumedPoints();
            String v5_2 = new StringBuilder();
            v5_2.append("已消耗");
            v5_2.append(v1_1);
            v5_2.append("AI点数");
            v0_7.setText(v5_2.toString());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.AutoReplyCountEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
