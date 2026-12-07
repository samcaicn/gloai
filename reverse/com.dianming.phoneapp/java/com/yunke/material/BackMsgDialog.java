package com.yunke.material;
public final class BackMsgDialog extends com.lxj.xpopup.core.CenterPopupView {
    private String y;
    private com.yunke.material.BackMsgDialog$OnClickListener z;

    public BackMsgDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.y = p3;
        return;
    }

    public static synthetic void W(com.yunke.material.BackMsgDialog p0, android.view.View p1)
    {
        com.yunke.material.BackMsgDialog.Z(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.material.BackMsgDialog p0, android.view.View p1)
    {
        com.yunke.material.BackMsgDialog.Y(p0, p1);
        return;
    }

    private static final void Y(com.yunke.material.BackMsgDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.t();
        com.yunke.util.j.a("onMessageEvent----111", "");
        com.yunke.material.BackMsgDialog$OnClickListener v1_1 = p1.z;
        if (v1_1 != null) {
            v1_1.a();
        }
        return;
    }

    private static final void Z(com.yunke.material.BackMsgDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        if (!android.text.TextUtils.isEmpty(this.y)) {
            ((android.widget.TextView) this.findViewById(com.yunke.material.R$id.tv_message)).setText(this.y);
        }
        ((android.widget.TextView) this.findViewById(com.yunke.material.R$id.tv_touch)).setOnClickListener(new com.yunke.material.a(this));
        ((android.widget.TextView) this.findViewById(com.yunke.material.R$id.tv_superior_closed)).setOnClickListener(new com.yunke.material.b(this));
        return;
    }

    public final com.yunke.material.BackMsgDialog a0(com.yunke.material.BackMsgDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.z = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return com.yunke.material.R$layout.dialog_back_msg;
    }

    protected int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    protected int getMaxWidth()
    {
        return -1;
    }
}
