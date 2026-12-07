package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment a;
    final synthetic com.yunke.common.net.entity.AutoReplyEntity b;

    WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$2(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p1, com.yunke.common.net.entity.AutoReplyEntity p2)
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
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v0_0 = this.a;
        int v1_1 = this.b.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "replyEntity.id");
        v0_0.C(v1_1);
        this.a.D(1);
        return;
    }
}
