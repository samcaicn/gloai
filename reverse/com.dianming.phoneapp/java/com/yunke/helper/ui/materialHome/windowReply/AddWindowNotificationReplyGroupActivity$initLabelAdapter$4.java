package com.yunke.helper.ui.materialHome.windowReply;
final class AddWindowNotificationReplyGroupActivity$initLabelAdapter$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$initLabelAdapter$4(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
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

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        int v0_2 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.O(this.a);
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("accurateAdapter");
            v0_2 = 0;
        }
        v0_2.addData(0, p3);
        return;
    }
}
