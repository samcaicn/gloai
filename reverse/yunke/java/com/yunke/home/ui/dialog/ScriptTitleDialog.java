package com.yunke.home.ui.dialog;
public final class ScriptTitleDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final com.yunke.home.ui.dialog.ScriptTitleDialog$Companion Companion;
    public com.yunke.home.ui.dialog.ScriptTitleDialog$a y;
    public android.widget.TextView z;

    static ScriptTitleDialog()
    {
        com.yunke.home.ui.dialog.ScriptTitleDialog.Companion = new com.yunke.home.ui.dialog.ScriptTitleDialog$Companion(0);
        return;
    }

    public ScriptTitleDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.ScriptTitleDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ScriptTitleDialog.R(p0, p1);
        return;
    }

    public static synthetic void P(android.widget.EditText p0, com.yunke.home.ui.dialog.ScriptTitleDialog p1, android.view.View p2)
    {
        com.yunke.home.ui.dialog.ScriptTitleDialog.S(p0, p1, p2);
        return;
    }

    public static final synthetic android.widget.TextView Q(com.yunke.home.ui.dialog.ScriptTitleDialog p0)
    {
        return p0.z;
    }

    public static final void R(com.yunke.home.ui.dialog.ScriptTitleDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        com.yunke.home.ui.dialog.ScriptTitleDialog$a v0_1 = p0.y;
        if (v0_1 != null) {
            v0_1.onCancel();
        }
        return;
    }

    public static final void S(android.widget.EditText p0, com.yunke.home.ui.dialog.ScriptTitleDialog p1, android.view.View p2)
    {
        com.android.lib.base.utils.l v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.android.lib.base.utils.l v0_4 = p0.getText();
        if (v0_4 == null) {
            v0_2 = 0;
        } else {
            com.android.lib.base.utils.l v0_5 = v0_4.toString();
            if (v0_5 == null) {
            } else {
                v0_2 = kotlin.text.StringsKt__StringsKt.T0(v0_5).toString();
            }
        }
        if (v0_2 == null) {
            v0_2 = "";
        }
        if (v0_2.length() != 0) {
            p1.p();
            com.yunke.home.ui.dialog.ScriptTitleDialog$a v1_1 = p1.y;
            if (v1_1 != null) {
                v1_1.a(v0_2);
            }
            return;
        } else {
            com.yunke.home.ui.dialog.ScriptTitleDialog$a v1_2 = p1.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v1_2, "请输入剧本标题");
            return;
        }
    }

    public void D()
    {
        super.D();
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(com.yunke.home.R$id.ed_name));
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_remind)).setText("剧本标题");
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_number_01)).setText("/50");
        this.z = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_number_02));
        v0_2.setHint("请输入剧本标题");
        v0_2.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(50)})));
        com.yunke.home.ui.dialog.ScriptTitleDialog$b v1_11 = this.z;
        if (v1_11 != null) {
            v1_11.setText("0");
        }
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.dialog.e1(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.dialog.f1(v0_2, this));
        v0_2.addTextChangedListener(new com.yunke.home.ui.dialog.ScriptTitleDialog$b(this));
        return;
    }

    public final com.yunke.home.ui.dialog.ScriptTitleDialog T(com.yunke.home.ui.dialog.ScriptTitleDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_change_name;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
