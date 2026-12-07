package com.yunke.helper.ui.materialHome.windowReply;
final class AddWindowNotificationReplyGroupActivity$initLabelAdapter$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$initLabelAdapter$1(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int p2)
    {
        int v0_1 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.Q(this.a);
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("fuzzAdapter");
            v0_1 = 0;
        }
        v0_1.removeAt(p2);
        return;
    }
}
