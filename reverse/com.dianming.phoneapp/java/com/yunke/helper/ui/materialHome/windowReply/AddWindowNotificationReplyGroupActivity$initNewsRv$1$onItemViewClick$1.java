package com.yunke.helper.ui.materialHome.windowReply;
public final class AddWindowNotificationReplyGroupActivity$initNewsRv$1$onItemViewClick$1 implements com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;
    final synthetic int b;

    AddWindowNotificationReplyGroupActivity$initNewsRv$1$onItemViewClick$1(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        int v0 = this.b;
        if (v0 > 0) {
            com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.Y(this.a, v0, -1);
        }
        return;
    }

    public void b()
    {
        com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener$DefaultImpls.onEdit(this);
        return;
    }

    public void c()
    {
        com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity v0_0 = this.b;
        int v1_4 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.R(this.a);
        if (v1_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v1_4 = 0;
        }
        if (v0_0 < (v1_4.getData().size() - 1)) {
            com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.Y(this.a, this.b, 1);
        }
        return;
    }

    public void onDelete()
    {
        android.widget.TextView v0_5 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.R(this.a);
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_5 = 0;
        }
        v0_5.removeAt(this.b);
        android.widget.TextView v0_2 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.R(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_2 = 0;
        }
        if (v0_2.getData().size() <= 0) {
            android.widget.TextView v0_7 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(this.a);
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.rv.setVisibility(8);
        }
        android.widget.TextView v0_10 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.P(this.a);
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        android.widget.TextView v0_11 = v0_10.tvAddCount;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v3_2 = com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity.R(this.a);
        if (v3_2 != null) {
            v2 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
        }
        v0_11.setText(String.valueOf((5 - v2.getData().size())));
        return;
    }
}
