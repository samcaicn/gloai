package com.yunke.helper.ui.wxWindows;
final class WechatHomeWindowActivity$handleGptAnalysis$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity a;
    final synthetic boolean b;

    WechatHomeWindowActivity$handleGptAnalysis$1(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v0_3;
        if (com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.P(this.a) != 2) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        String v1_2;
        com.yunke.helper.ui.FloatWindowUtils.Q().W(0);
        if (com.yunke.common.utils.b0.b("key_gpt_chatting_claim", 0)) {
            v1_2 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity;
        } else {
            v1_2 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity;
        }
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v2_0 = this.a;
        android.content.Intent v3_1 = new android.content.Intent(this.a, v1_2);
        String v1_3 = this.b;
        v3_1.putExtra("analysisType", "18");
        v3_1.putExtra("news", v1_3);
        v3_1.putExtra("group", v0_3);
        v2_0.startActivity(v3_1);
        this.a.finish();
        return;
    }
}
