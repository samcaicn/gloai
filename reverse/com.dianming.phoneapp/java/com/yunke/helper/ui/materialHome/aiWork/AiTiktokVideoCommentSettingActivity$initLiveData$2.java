package com.yunke.helper.ui.materialHome.aiWork;
final class AiTiktokVideoCommentSettingActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity a;

    AiTiktokVideoCommentSettingActivity$initLiveData$2(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1)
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
            com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.d0(this.a).f();
            this.a.finish();
            return;
        }
    }
}
