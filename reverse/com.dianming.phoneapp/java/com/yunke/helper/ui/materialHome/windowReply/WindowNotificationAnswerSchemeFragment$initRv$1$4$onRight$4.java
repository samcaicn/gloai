package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment a;
    final synthetic com.yunke.common.net.entity.AutoReplyEntity b;
    final synthetic int c;

    WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$4(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p1, com.yunke.common.net.entity.AutoReplyEntity p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public final kotlinx.coroutines.flow.Flow a()
    {
        kotlinx.coroutines.flow.Flow v0_2 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a);
        String v1_1 = this.b.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "replyEntity.id");
        return v0_2.g(v1_1, this.c, 1);
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
