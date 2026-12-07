package com.yunke.helper.ui.materialHome.aiWork;
final class AiWechatVideoCommentSettingActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity a;

    AiWechatVideoCommentSettingActivity$initLiveData$2(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.common.util.a.b(this.a, p2);
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.b0(this.a).g();
            this.a.finish();
            return;
        }
    }
}
