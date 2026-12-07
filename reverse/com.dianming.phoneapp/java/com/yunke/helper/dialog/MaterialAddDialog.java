package com.yunke.helper.dialog;
public final class MaterialAddDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int x = 8;
    private com.yunke.helper.dialog.MaterialAddDialog$OnClickListener w;

    static MaterialAddDialog()
    {
        return;
    }

    public MaterialAddDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.MaterialAddDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MaterialAddDialog.c0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.MaterialAddDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MaterialAddDialog.Z(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.MaterialAddDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MaterialAddDialog.b0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.MaterialAddDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MaterialAddDialog.a0(p0, p1);
        return;
    }

    private static final void Z(com.yunke.helper.dialog.MaterialAddDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void a0(com.yunke.helper.dialog.MaterialAddDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.MaterialAddDialog$OnClickListener v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.c();
        }
        p0.t();
        return;
    }

    private static final void b0(com.yunke.helper.dialog.MaterialAddDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.MaterialAddDialog$OnClickListener v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void c0(com.yunke.helper.dialog.MaterialAddDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.MaterialAddDialog$OnClickListener v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.b();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(new com.yunke.helper.dialog.l1(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362633)).setOnClickListener(new com.yunke.helper.dialog.m1(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362483)).setOnClickListener(new com.yunke.helper.dialog.n1(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362731)).setOnClickListener(new com.yunke.helper.dialog.o1(this));
        return;
    }

    public final com.yunke.helper.dialog.MaterialAddDialog d0(com.yunke.helper.dialog.MaterialAddDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559118;
    }
}
