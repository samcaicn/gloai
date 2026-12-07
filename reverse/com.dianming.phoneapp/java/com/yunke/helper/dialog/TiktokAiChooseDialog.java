package com.yunke.helper.dialog;
public final class TiktokAiChooseDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int z = 8;
    private com.yunke.helper.dialog.TiktokAiChooseDialog$OnClickListener w;
    private int x;
    private boolean y;

    static TiktokAiChooseDialog()
    {
        return;
    }

    public TiktokAiChooseDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.TiktokAiChooseDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.TiktokAiChooseDialog.X(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.TiktokAiChooseDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.TiktokAiChooseDialog.Y(p0, p1);
        return;
    }

    private static final void X(com.yunke.helper.dialog.TiktokAiChooseDialog p1, android.view.View p2)
    {
        int v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p1.x != 0) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        p1.x = v2_2;
        com.yunke.helper.dialog.TiktokAiChooseDialog$OnClickListener v0 = p1.w;
        if (v0 != null) {
            v0.a(v2_2);
        }
        p1.t();
        return;
    }

    private static final void Y(com.yunke.helper.dialog.TiktokAiChooseDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.TiktokAiChooseDialog$OnClickListener v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.b();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        int v2_1;
        com.yunke.helper.dialog.k3 v1_3 = this.findViewById(2131364472);
        if (this.x == 0) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        ((com.kyleduo.switchbutton.SwitchButton) v1_3).setChecked(v2_1);
        ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364472)).setOnClickListener(new com.yunke.helper.dialog.j3(this));
        ((android.widget.ImageView) this.findViewById(2131363490)).setOnClickListener(new com.yunke.helper.dialog.k3(this));
        return;
    }

    public final com.yunke.helper.dialog.TiktokAiChooseDialog Z(com.yunke.helper.dialog.TiktokAiChooseDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public final com.yunke.helper.dialog.TiktokAiChooseDialog a0(int p1)
    {
        this.x = p1;
        return this;
    }

    public final boolean getChooseType()
    {
        return this.y;
    }

    protected int getImplLayoutId()
    {
        return 2131559142;
    }

    public final int getType()
    {
        return this.x;
    }

    public final void setChooseType(boolean p1)
    {
        this.y = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.x = p1;
        return;
    }
}
