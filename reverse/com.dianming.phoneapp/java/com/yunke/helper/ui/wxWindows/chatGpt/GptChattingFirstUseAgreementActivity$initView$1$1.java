package com.yunke.helper.ui.wxWindows.chatGpt;
public final class GptChattingFirstUseAgreementActivity$initView$1$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity a;
    final synthetic String b;
    final synthetic Boolean c;
    final synthetic boolean d;

    GptChattingFirstUseAgreementActivity$initView$1$1(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity p1, String p2, Boolean p3, boolean p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        com.yunke.common.util.a.b(this.a, "领取失败");
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p7)
    {
        com.yunke.common.utils.b0.p("key_gpt_chatting_claim", 1);
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity v7_2 = this.a;
        android.content.Intent v0_2 = new android.content.Intent();
        Boolean v2 = this.c;
        boolean v3 = this.d;
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity v4 = this.a;
        v0_2.putExtra("analysisType", this.b);
        v0_2.putExtra("news", v2);
        v0_2.putExtra("group", v3);
        v0_2.setClass(v4, com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity);
        v7_2.startActivity(v0_2);
        this.a.finish();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.common.util.a.b(this.a, "网络错误");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
