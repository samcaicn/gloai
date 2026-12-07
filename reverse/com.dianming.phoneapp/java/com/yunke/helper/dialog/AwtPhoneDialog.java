package com.yunke.helper.dialog;
public final class AwtPhoneDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int B = 8;
    private final String A;
    private com.yunke.helper.dialog.AwtPhoneDialog$OnClickListener y;
    private final String z;

    static AwtPhoneDialog()
    {
        return;
    }

    public AwtPhoneDialog(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "editText");
        super(p2);
        super.z = p3;
        super.A = p4;
        return;
    }

    public synthetic AwtPhoneDialog(android.content.Context p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic void W(android.widget.EditText p0, android.widget.TextView p1, com.yunke.helper.dialog.AwtPhoneDialog p2, android.view.View p3)
    {
        com.yunke.helper.dialog.AwtPhoneDialog.Y(p0, p1, p2, p3);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.AwtPhoneDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AwtPhoneDialog.Z(p0, p1);
        return;
    }

    private static final void Y(android.widget.EditText p1, android.widget.TextView p2, com.yunke.helper.dialog.AwtPhoneDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.view.View v1_6 = p1.getText().toString();
        if (v1_6.length() >= 11) {
            if (v1_6.length() <= 11) {
                if (com.yunke.common.utils.g.i(v1_6)) {
                    com.yunke.helper.dialog.AwtPhoneDialog$OnClickListener v2_1 = p3.y;
                    if (v2_1 != null) {
                        v2_1.b(v1_6);
                    }
                    com.blankj.utilcode.util.KeyboardUtils.k(p3.x);
                    p3.t();
                    return;
                } else {
                    p2.setText("手机号格式错误！");
                    return;
                }
            } else {
                p2.setText("请输入正确手机号！");
                return;
            }
        } else {
            p2.setText("请输入完整手机号！");
            return;
        }
    }

    private static final void Z(com.yunke.helper.dialog.AwtPhoneDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.view.View v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.a();
        }
        com.blankj.utilcode.util.KeyboardUtils.k(p0.x);
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131366050)).setText(this.z);
        android.widget.TextView v0_1 = ((android.widget.EditText) this.findViewById(2131362946));
        v0_1.setText(this.A);
        v0_1.setSelection(v0_1.getText().length());
        ((android.widget.TextView) this.findViewById(2131365801)).setOnClickListener(new com.yunke.helper.dialog.y(v0_1, ((android.widget.TextView) this.findViewById(2131365320)), this));
        ((android.widget.TextView) this.findViewById(2131365468)).setOnClickListener(new com.yunke.helper.dialog.z(this));
        return;
    }

    public final com.yunke.helper.dialog.AwtPhoneDialog a0(com.yunke.helper.dialog.AwtPhoneDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559087;
    }

    protected int getMaxWidth()
    {
        return -1;
    }
}
