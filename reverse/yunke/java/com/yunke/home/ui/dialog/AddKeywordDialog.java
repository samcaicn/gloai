package com.yunke.home.ui.dialog;
public final class AddKeywordDialog extends com.lxj.xpopup.core.CenterPopupView {
    public android.widget.TextView A;
    public android.widget.TextView B;
    public final String y;
    public com.yunke.home.ui.dialog.AddKeywordDialog$a z;

    public AddKeywordDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = p3;
        return;
    }

    public static synthetic void O(android.widget.EditText p0, com.yunke.home.ui.dialog.AddKeywordDialog p1, android.view.View p2)
    {
        com.yunke.home.ui.dialog.AddKeywordDialog.T(p0, p1, p2);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.AddKeywordDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.AddKeywordDialog.S(p0, p1);
        return;
    }

    public static final synthetic android.widget.TextView Q(com.yunke.home.ui.dialog.AddKeywordDialog p0)
    {
        return p0.A;
    }

    public static final synthetic android.widget.TextView R(com.yunke.home.ui.dialog.AddKeywordDialog p0)
    {
        return p0.B;
    }

    public static final void S(com.yunke.home.ui.dialog.AddKeywordDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void T(android.widget.EditText p0, com.yunke.home.ui.dialog.AddKeywordDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_5 = p0.getText();
        if ((v2_5 != 0) && (v2_5.length() != 0)) {
            int v2_2 = p1.B;
            if (v2_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvError");
                v2_2 = 0;
            }
            x.c.e(v2_2);
            String v0_2 = p0.getText().toString();
            com.yunke.home.ui.dialog.AddKeywordDialog$a v1_1 = p1.z;
            if (v1_1 != null) {
                v1_1.a(v0_2);
            }
            return;
        } else {
            com.yunke.home.ui.dialog.AddKeywordDialog$a v1_2 = p1.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v1_2, "请输入关键词");
            return;
        }
    }

    public void D()
    {
        com.yunke.home.ui.dialog.f v2_2;
        super.D();
        android.widget.EditText v0_3 = this.findViewById(com.yunke.home.R$id.tv_error);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "findViewById(...)");
        this.B = ((android.widget.TextView) v0_3);
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(com.yunke.home.R$id.ed_name));
        com.yunke.home.ui.dialog.AddKeywordDialog$b v1_2 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_remind));
        com.yunke.home.ui.dialog.f v2_0 = this.y;
        if ((v2_0 != null) && (v2_0.length() != 0)) {
            v2_2 = this.y;
        } else {
            v2_2 = this.getContext().getString(com.yunke.home.R$string.change_name);
        }
        v1_2.setText(v2_2);
        this.A = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_number_02));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.dialog.e(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.dialog.f(v0_2, this));
        v0_2.addTextChangedListener(new com.yunke.home.ui.dialog.AddKeywordDialog$b(this));
        return;
    }

    public final com.yunke.home.ui.dialog.AddKeywordDialog U(com.yunke.home.ui.dialog.AddKeywordDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.z = p2;
        return this;
    }

    public final void V(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "error");
        int v0_1 = this.B;
        android.widget.TextView v1 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvError");
            v0_1 = 0;
        }
        v0_1.setText(p4);
        int v3_3 = this.B;
        if (v3_3 != 0) {
            v1 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvError");
        }
        int v3_2;
        if (p4.length() <= 0) {
            v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        x.c.s(v1, v3_2);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_add_keyword;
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
