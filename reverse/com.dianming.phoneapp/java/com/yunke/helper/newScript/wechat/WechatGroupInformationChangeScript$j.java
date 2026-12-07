package com.yunke.helper.newScript.wechat;
final class WechatGroupInformationChangeScript$j extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$j a;

    static WechatGroupInformationChangeScript$j()
    {
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$j.a = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$j();
        return;
    }

    WechatGroupInformationChangeScript$j()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.request.GroupOperateLogsBody p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$this$reportEntryFailLog");
        p2.setUpdateAnnouncementStatus(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.request.GroupOperateLogsBody) p1));
        return kotlin.Unit.INSTANCE;
    }
}
