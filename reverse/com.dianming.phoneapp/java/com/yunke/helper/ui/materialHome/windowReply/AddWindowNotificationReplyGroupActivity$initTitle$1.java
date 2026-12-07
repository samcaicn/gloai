package com.yunke.helper.ui.materialHome.windowReply;
public final class AddWindowNotificationReplyGroupActivity$initTitle$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$initTitle$1(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        this.a.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "v");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.T(this.a).m().getValue(), Boolean.TRUE)) {
            com.lxj.xpopup.core.BasePopupView v7_4 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.T(this.a).c();
            if (v7_4 != null) {
                com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v0_1 = this.a;
                new com.lxj.xpopup.XPopup$Builder(v0_1).N(Boolean.FALSE).r(new com.yunke.helper.dialog.DeleteDialog(v0_1, "是否删除", "是否删除当前方案", "删除").a0(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initTitle$1$onTitleRightClick$1$1(v0_1, v7_4))).P();
            }
        }
        return;
    }
}
