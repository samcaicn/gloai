package com.yunke.home.ui.dialog;
public final class DelDialog extends com.lxj.xpopup.core.CenterPopupView {
    public com.yunke.home.ui.dialog.DelDialog$a A;
    public String y;
    public String z;

    public DelDialog(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        super(p2);
        super.y = p4;
        super.z = p3;
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.DelDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.DelDialog.R(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.DelDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.DelDialog.Q(p0, p1);
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.DelDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        com.yunke.home.ui.dialog.DelDialog$a v0_1 = p0.A;
        if (v0_1 != null) {
            v0_1.a();
        }
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.DelDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        if (!android.text.TextUtils.isEmpty(this.z)) {
            ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_remind)).setText(this.z);
        }
        if (!android.text.TextUtils.isEmpty(this.y)) {
            ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_message)).setText(this.y);
        }
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.dialog.h0(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.dialog.i0(this));
        return;
    }

    public final com.yunke.home.ui.dialog.DelDialog S(com.yunke.home.ui.dialog.DelDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.A = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_del;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
