package com.yunke.helper.ui.materialHome.windowReply;
final class AddWindowNotificationReplyGroupActivity$initLiveData$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$initLiveData$6(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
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
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v0_1 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.S(this.a);
        if (v0_1 != null) {
            v0_1.t();
        }
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v2_2;
        if (p2 == null) {
            v2_2 = 0;
        } else {
            com.yunke.common.util.a.b(this.a, p2);
            v2_2 = kotlin.Unit.INSTANCE;
        }
        if (v2_2 == null) {
            this.a.finish();
        }
        return;
    }
}
