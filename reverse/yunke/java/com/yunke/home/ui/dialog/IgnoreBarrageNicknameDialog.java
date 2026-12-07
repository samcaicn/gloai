package com.yunke.home.ui.dialog;
public final class IgnoreBarrageNicknameDialog extends com.lxj.xpopup.core.CenterPopupView {
    public final String y;
    public com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog$a z;

    public IgnoreBarrageNicknameDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "initialText");
        super(p2);
        super.y = p3;
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog.Q(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog p0, android.widget.EditText p1, android.view.View p2)
    {
        com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog.R(p0, p1, p2);
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog p0, android.widget.EditText p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog$a v2_1 = p0.z;
        if (v2_1 != null) {
            String v1_1;
            String v1_2 = p1.getText();
            if (v1_2 == null) {
                v1_1 = 0;
            } else {
                v1_1 = v1_2.toString();
            }
            if (v1_1 == null) {
                v1_1 = "";
            }
            v2_1.a(v1_1);
        }
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(com.yunke.home.R$id.ed_nicknames));
        v0_2.setText(this.y);
        if (this.y.length() > 0) {
            v0_2.setSelection(this.y.length());
        }
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.dialog.s0(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new com.yunke.home.ui.dialog.t0(this, v0_2));
        return;
    }

    public final com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog S(com.yunke.home.ui.dialog.IgnoreBarrageNicknameDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.z = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_ignore_barrage_nickname;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
