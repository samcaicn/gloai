package com.yunke.home.ui.dialog;
public final class LiveBroadcastDialog extends com.lxj.xpopup.core.CenterPopupView {
    public com.yunke.home.databinding.DialogLiveBroadcastBinding A;
    public com.yunke.home.ui.dialog.LiveBroadcastDialog$a y;
    public String z;

    public LiveBroadcastDialog(android.content.Context p2, String p3, com.yunke.home.ui.dialog.LiveBroadcastDialog$a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.y = p4;
        super.z = p3;
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.LiveBroadcastDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.LiveBroadcastDialog.R(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.LiveBroadcastDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.LiveBroadcastDialog.Q(p0, p1);
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.LiveBroadcastDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.ui.dialog.LiveBroadcastDialog$a v0_1 = p0.y;
        if (v0_1 != null) {
            v0_1.a();
        }
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.LiveBroadcastDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        com.lihang.ShadowLayout v0_0 = com.yunke.home.databinding.DialogLiveBroadcastBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "bind(...)");
        this.A = v0_0;
        com.yunke.home.ui.dialog.x0 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvMessage.setText(this.z);
        com.lihang.ShadowLayout v0_2 = this.A;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.slOk.setOnClickListener(new com.yunke.home.ui.dialog.w0(this));
        com.lihang.ShadowLayout v0_5 = this.A;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slCancel.setOnClickListener(new com.yunke.home.ui.dialog.x0(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_live_broadcast;
    }

    public final com.yunke.home.ui.dialog.LiveBroadcastDialog$a getListener()
    {
        return this.y;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setListener(com.yunke.home.ui.dialog.LiveBroadcastDialog$a p1)
    {
        this.y = p1;
        return;
    }
}
