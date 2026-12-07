package com.yunke.helper.ui.materialHome.windowReply;
final class AddWindowNotificationReplyGroupActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$initLiveData$2(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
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

    public final void invoke(String p9)
    {
        com.yunke.view.TitlebarUI v0_3 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(this.a);
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v1_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        boolean v4_1;
        String v5 = "默认应答";
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p9, "1")) {
            v4_1 = "默认应答";
        } else {
            v4_1 = "关键词应答";
        }
        v0_3.tvMessageTitle.setText(v4_1);
        com.yunke.view.TitlebarUI v0_2 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        boolean v4_3;
        int v6 = 8;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p9, "1")) {
            v4_3 = 8;
        } else {
            v4_3 = 0;
        }
        v0_2.clKey.setVisibility(v4_3);
        com.yunke.view.TitlebarUI v0_6 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(this.a);
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(p9, "1")) {
            v6 = 0;
        }
        v0_6.clName.setVisibility(v6);
        com.yunke.view.TitlebarUI v0_9 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(this.a);
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(p9, "1")) {
            v5 = "新建应答方案";
        }
        v1_0.titleBar.a(this.a, v5);
        return;
    }
}
