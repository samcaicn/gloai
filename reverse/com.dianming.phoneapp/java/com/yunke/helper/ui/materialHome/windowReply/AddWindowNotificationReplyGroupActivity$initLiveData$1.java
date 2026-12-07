package com.yunke.helper.ui.materialHome.windowReply;
final class AddWindowNotificationReplyGroupActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$initLiveData$1(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p5)
    {
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v0_3 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(this.a);
        int v1_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v0_6 = v0_3.onlyScrollView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
        v0_6.setEnableOnlyScroll(p5.booleanValue());
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v0_2 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(this.a);
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v1_2;
        if (!p5.booleanValue()) {
            v1_2 = 0;
        } else {
            v1_2 = 8;
        }
        v1_0.btn.setVisibility(v1_2);
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.U(this.a, p5.booleanValue());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
