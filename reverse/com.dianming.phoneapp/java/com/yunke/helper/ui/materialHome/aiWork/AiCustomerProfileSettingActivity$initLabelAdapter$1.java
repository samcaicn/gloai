package com.yunke.helper.ui.materialHome.aiWork;
public final class AiCustomerProfileSettingActivity$initLabelAdapter$1 extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity d;

    AiCustomerProfileSettingActivity$initLabelAdapter$1(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p1, java.util.ArrayList p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((String) p3));
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p2, int p3, String p4)
    {
        com.yunke.helper.ui.notificationAuto.view.AnswerLabelView v2_2 = new com.yunke.helper.ui.notificationAuto.view.AnswerLabelView(this.d).f(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity$initLabelAdapter$1$getView$view$1(this.d, p3));
        String v4_1 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity.N(this.d);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
        String v3_1 = v4_1.get(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mWeChatLabel!![position]");
        v2_2.setDate(((String) v3_1));
        return v2_2;
    }
}
