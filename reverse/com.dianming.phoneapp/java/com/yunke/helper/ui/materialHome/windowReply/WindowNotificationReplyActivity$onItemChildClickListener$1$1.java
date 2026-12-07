package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationReplyActivity$onItemChildClickListener$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.common.net.entity.AutoReplyHistoryEntity a;

    WindowNotificationReplyActivity$onItemChildClickListener$1$1(com.yunke.common.net.entity.AutoReplyHistoryEntity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        String v1_1 = this.a.getNickName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "item.nickName");
        return Boolean.valueOf(com.yunke.helper.script.TokerTiktokVideoScript.a.C0(v1_1));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
