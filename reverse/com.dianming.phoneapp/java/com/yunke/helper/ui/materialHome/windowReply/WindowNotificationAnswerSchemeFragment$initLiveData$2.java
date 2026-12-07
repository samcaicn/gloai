package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationAnswerSchemeFragment$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment a;

    WindowNotificationAnswerSchemeFragment$initLiveData$2(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.AutoReplyEntity p3)
    {
        if ((com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).getPageNum() == 1) && (p3 != null)) {
            int v0_1 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            p3.setDefReply(Boolean.TRUE);
            v0_1.addData(0, p3);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.AutoReplyEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
