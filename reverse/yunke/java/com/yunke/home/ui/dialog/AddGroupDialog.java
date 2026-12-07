package com.yunke.home.ui.dialog;
public final class AddGroupDialog extends com.lxj.xpopup.core.CenterPopupView {
    public android.widget.TextView A;
    public final String y;
    public com.yunke.home.ui.dialog.AddGroupDialog$a z;

    public AddGroupDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = p3;
        return;
    }

    public static synthetic void O(android.widget.EditText p0, com.yunke.home.ui.dialog.AddGroupDialog p1, android.view.View p2)
    {
        com.yunke.home.ui.dialog.AddGroupDialog.S(p0, p1, p2);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.AddGroupDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.AddGroupDialog.R(p0, p1);
        return;
    }

    public static final synthetic android.widget.TextView Q(com.yunke.home.ui.dialog.AddGroupDialog p0)
    {
        return p0.A;
    }

    public static final void R(com.yunke.home.ui.dialog.AddGroupDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void S(android.widget.EditText p0, com.yunke.home.ui.dialog.AddGroupDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v2_3 = p0.getText();
        if ((v2_3 != null) && (v2_3.length() != 0)) {
            String v0_1 = p0.getText().toString();
            com.yunke.home.ui.dialog.AddGroupDialog$a v1_1 = p1.z;
            if (v1_1 != null) {
                v1_1.a(v0_1);
            }
            return;
        } else {
            com.yunke.home.ui.dialog.AddGroupDialog$a v1_2 = p1.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v1_2, "请输入分组名称");
            return;
        }
    }

    public void D()
    {
        com.yunke.home.ui.dialog.b v2_1;
        super.D();
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(com.yunke.home.R$id.ed_name));
        com.yunke.home.ui.dialog.AddGroupDialog$b v1_13 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_remind));
        com.yunke.home.ui.dialog.b v2_7 = this.y;
        if ((v2_7 != null) && (v2_7.length() != 0)) {
            v2_1 = this.y;
        } else {
            v2_1 = this.getContext().getString(com.yunke.home.R$string.change_name);
        }
        v1_13.setText(v2_1);
        this.A = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_number_02));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.dialog.a(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.dialog.b(v0_2, this));
        v0_2.addTextChangedListener(new com.yunke.home.ui.dialog.AddGroupDialog$b(this));
        return;
    }

    public final com.yunke.home.ui.dialog.AddGroupDialog T(com.yunke.home.ui.dialog.AddGroupDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.z = p2;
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
