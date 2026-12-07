package com.yunke.helper.ui.materialHome.aiWork;
final class AiTiktokVideoCommentSettingActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity a;

    AiTiktokVideoCommentSettingActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.WechatVideoCommentTaskModel p2)
    {
        if (p2 != null) {
            com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.f0(this.a, p2);
            com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.g0(this.a);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.WechatVideoCommentTaskModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
