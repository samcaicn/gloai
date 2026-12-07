package com.yunke.helper.ui.materialHome.windowReply;
public final class AddWindowNotificationReplyGroupActivity$initNewsRv$1 implements com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter$OnItemViewClickListener {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$initNewsRv$1(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onItemViewClick(android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        new com.lxj.xpopup.XPopup$Builder(this.a).F(p6).S(Boolean.FALSE).n0(5).r(new com.yunke.helper.dialog.NewsGroupDeleteDialog(this.a, 0, 2, 0).j0(new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$initNewsRv$1$onItemViewClick$1(this.a, p7))).P();
        return;
    }
}
