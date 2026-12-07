package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationReplyActivity$onItemChildClickListener$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.common.net.entity.AutoReplyHistoryEntity a;

    WindowNotificationReplyActivity$onItemChildClickListener$1$2(com.yunke.common.net.entity.AutoReplyHistoryEntity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        String v1_1 = this.a.getNickName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "item.nickName");
        return Boolean.valueOf(com.yunke.helper.script.XhsExtensionGuestScript.Z0(com.yunke.helper.script.XhsExtensionGuestScript.a, v1_1, 0, 2, 0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
