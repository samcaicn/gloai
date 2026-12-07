package com.yunke.helper.ui.notificationAuto;
final class TiktokNotificationHelper$sendMessage$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef a;
    final synthetic java.util.List b;
    final synthetic String c;

    TiktokNotificationHelper$sendMessage$1(kotlin.jvm.internal.Ref$ObjectRef p1, java.util.List p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.a.t("", ((java.util.List) this.a.element), this.b, this.c));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
