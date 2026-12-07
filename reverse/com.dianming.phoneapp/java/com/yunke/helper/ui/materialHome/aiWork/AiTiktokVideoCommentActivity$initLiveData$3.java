package com.yunke.helper.ui.materialHome.aiWork;
final class AiTiktokVideoCommentActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity a;

    AiTiktokVideoCommentActivity$initLiveData$3(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.WechatVideoCommentInteractStatModel p5)
    {
        if (p5 != null) {
            android.widget.TextView v0_7 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity.L(this.a);
            StringBuilder v1_0 = 0;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.tvInteraction.setText(p5.getInteractCount());
            android.widget.TextView v0_2 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity.L(this.a);
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.tvNowInteraction.setText(p5.getTodayInteractCount());
            android.widget.TextView v0_5 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity.L(this.a);
            if (v0_5 != null) {
                v1_0 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.TextView v0_6 = v1_0.tvAiCount;
            String v5_2 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity.K(this.a, p5.getConsumedPoints());
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("已消耗");
            v1_3.append(v5_2);
            v1_3.append("AI点数");
            v0_6.setText(v1_3.toString());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.WechatVideoCommentInteractStatModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
