package com.yunke.home.ui.dialog;
public final class ChangeNameDialog extends com.lxj.xpopup.core.CenterPopupView {
    public com.yunke.home.ui.dialog.ChangeNameDialog$a A;
    public android.widget.TextView B;
    public final String y;
    public final String z;

    public ChangeNameDialog(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.y = p3;
        super.z = p4;
        return;
    }

    public synthetic ChangeNameDialog(android.content.Context p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic void O(android.widget.EditText p0, com.yunke.home.ui.dialog.ChangeNameDialog p1, android.view.View p2)
    {
        com.yunke.home.ui.dialog.ChangeNameDialog.S(p0, p1, p2);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.ChangeNameDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChangeNameDialog.R(p0, p1);
        return;
    }

    public static final synthetic android.widget.TextView Q(com.yunke.home.ui.dialog.ChangeNameDialog p0)
    {
        return p0.B;
    }

    public static final void R(com.yunke.home.ui.dialog.ChangeNameDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void S(android.widget.EditText p0, com.yunke.home.ui.dialog.ChangeNameDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v2_3 = p0.getText();
        if ((v2_3 != null) && (v2_3.length() != 0)) {
            p1.p();
            String v0_2 = p0.getText().toString();
            com.yunke.home.ui.dialog.ChangeNameDialog$a v1_1 = p1.A;
            if (v1_1 != null) {
                v1_1.a(v0_2);
            }
            return;
        } else {
            com.yunke.home.ui.dialog.ChangeNameDialog$a v1_2 = p1.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v1_2, "请输入名称");
            return;
        }
    }

    public void D()
    {
        com.yunke.home.ui.dialog.h v2_1;
        super.D();
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(com.yunke.home.R$id.ed_name));
        com.yunke.home.ui.dialog.ChangeNameDialog$b v1_15 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_remind));
        com.yunke.home.ui.dialog.h v2_10 = this.z;
        if ((v2_10 != null) && (v2_10.length() != 0)) {
            v2_1 = this.z;
        } else {
            v2_1 = this.getContext().getString(com.yunke.home.R$string.change_name);
        }
        v1_15.setText(v2_1);
        this.B = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_number_02));
        v0_2.setText(this.y);
        v0_2.selectAll();
        com.yunke.home.ui.dialog.ChangeNameDialog$b v1_4 = this.B;
        if (v1_4 != null) {
            v1_4.setText(String.valueOf(this.y.length()));
        }
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.dialog.g(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.dialog.h(v0_2, this));
        v0_2.addTextChangedListener(new com.yunke.home.ui.dialog.ChangeNameDialog$b(this));
        return;
    }

    public final com.yunke.home.ui.dialog.ChangeNameDialog T(com.yunke.home.ui.dialog.ChangeNameDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.A = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_change_name;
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
