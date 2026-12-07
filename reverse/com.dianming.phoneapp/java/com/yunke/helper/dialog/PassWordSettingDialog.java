package com.yunke.helper.dialog;
public final class PassWordSettingDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private com.yunke.helper.dialog.PassWordSettingDialog$OnClickListener y;

    static PassWordSettingDialog()
    {
        return;
    }

    public PassWordSettingDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.PassWordSettingDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.PassWordSettingDialog.Z(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.PassWordSettingDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.PassWordSettingDialog.Y(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.PassWordSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.PassWordSettingDialog$OnClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.PassWordSettingDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.PassWordSettingDialog$OnClickListener v2_1 = p1.y;
        if (v2_1 != null) {
            v2_1.b(((android.widget.EditText) p1.findViewById(2131362946)).getText().toString());
        }
        p1.t();
        return;
    }

    protected void J()
    {
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(new com.yunke.helper.dialog.f2(this));
        ((android.widget.TextView) this.findViewById(2131365816)).setOnClickListener(new com.yunke.helper.dialog.g2(this));
        return;
    }

    public final com.yunke.helper.dialog.PassWordSettingDialog a0(com.yunke.helper.dialog.PassWordSettingDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559125;
    }
}
