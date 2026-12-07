package com.yunke.helper.dialog;
public final class AppVipToastDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int D = 8;
    private com.yunke.helper.dialog.AppVipToastDialog$OnClickListener A;
    private android.os.CountDownTimer B;
    private boolean C;
    private int y;
    private int z;

    static AppVipToastDialog()
    {
        return;
    }

    public AppVipToastDialog(android.content.Context p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = p4;
        super.z = p3;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AppVipToastDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AppVipToastDialog.Y(p0, p1);
        return;
    }

    public static final synthetic void X(com.yunke.helper.dialog.AppVipToastDialog p0, boolean p1)
    {
        p0.C = p1;
        return;
    }

    private static final void Y(com.yunke.helper.dialog.AppVipToastDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p0.C) {
            p0.t();
            com.yunke.helper.dialog.AppVipToastDialog$OnClickListener v0_1 = p0.A;
            if (v0_1 != null) {
                v0_1.a();
            }
        }
        return;
    }

    private final void a0(android.widget.TextView p2)
    {
        p2.setText("已知晓 (3s)");
        this.C = 1;
        this.B = new com.yunke.helper.dialog.AppVipToastDialog$startCountdown$1(p2, this).start();
        return;
    }

    protected void J()
    {
        android.widget.TextView v0_4;
        super.J();
        if (this.y != 1) {
            v0_4 = "到期提醒\n使用权限已到期！";
        } else {
            v0_4 = "续费提醒\n使用权限即将到期！";
        }
        ((android.widget.TextView) this.findViewById(2131366085)).setText(v0_4);
        android.widget.TextView v0_3 = ((android.widget.TextView) this.findViewById(2131365574));
        if (this.y != 1) {
            v0_3.setText("您的使用权限已到期\n请联系管理员开通");
        } else {
            android.text.Spanned v1_4;
            android.text.Spanned v1_2 = this.z;
            if (v1_2 != null) {
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append(v1_2);
                v2_2.append("天");
                v1_4 = v2_2.toString();
            } else {
                v1_4 = "今天";
            }
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("您的使用权限<br>将于<font color=\'#247EFF\'>「");
            v2_4.append(v1_4);
            v2_4.append("」</font>后到期<br>请联系管理员续费");
            v0_3.setText(android.text.Html.fromHtml(v2_4.toString(), 0));
        }
        android.text.Spanned v1_9 = ((android.widget.TextView) this.findViewById(2131365102));
        v1_9.setEnabled(0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "btnConfirm");
        this.a0(v1_9);
        ((android.widget.TextView) this.findViewById(2131365102)).setOnClickListener(new com.yunke.helper.dialog.t(this));
        return;
    }

    public final com.yunke.helper.dialog.AppVipToastDialog Z(com.yunke.helper.dialog.AppVipToastDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.A = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559084;
    }

    protected int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    protected int getMaxWidth()
    {
        return -1;
    }

    public void t()
    {
        android.os.CountDownTimer v0 = this.B;
        if (v0 != null) {
            v0.cancel();
        }
        super.t();
        return;
    }
}
