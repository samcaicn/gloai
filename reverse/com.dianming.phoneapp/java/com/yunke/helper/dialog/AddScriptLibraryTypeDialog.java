package com.yunke.helper.dialog;
public final class AddScriptLibraryTypeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int y = 8;
    private final boolean w;
    private com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener x;

    static AddScriptLibraryTypeDialog()
    {
        return;
    }

    public AddScriptLibraryTypeDialog(android.content.Context p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.w = p3;
        return;
    }

    public synthetic AddScriptLibraryTypeDialog(android.content.Context p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AddScriptLibraryTypeDialog.g0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AddScriptLibraryTypeDialog.h0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AddScriptLibraryTypeDialog.c0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AddScriptLibraryTypeDialog.f0(p0, p1);
        return;
    }

    public static synthetic void Z(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AddScriptLibraryTypeDialog.i0(p0, p1);
        return;
    }

    public static synthetic void a0(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AddScriptLibraryTypeDialog.d0(p0, p1);
        return;
    }

    public static synthetic void b0(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AddScriptLibraryTypeDialog.e0(p0, p1);
        return;
    }

    private static final void c0(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void d0(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener v1_1 = p0.x;
        if (v1_1 != null) {
            v1_1.f();
        }
        p0.t();
        return;
    }

    private static final void e0(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener v1_1 = p0.x;
        if (v1_1 != null) {
            v1_1.d();
        }
        p0.t();
        return;
    }

    private static final void f0(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener v1_1 = p0.x;
        if (v1_1 != null) {
            v1_1.b();
        }
        p0.t();
        return;
    }

    private static final void g0(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener v1_1 = p0.x;
        if (v1_1 != null) {
            v1_1.e();
        }
        p0.t();
        return;
    }

    private static final void h0(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener v1_1 = p0.x;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void i0(com.yunke.helper.dialog.AddScriptLibraryTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener v1_1 = p0.x;
        if (v1_1 != null) {
            v1_1.c();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        com.yunke.helper.dialog.g v1_14 = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362782));
        if (v1_14 != null) {
            int v2_13;
            if (!this.w) {
                v2_13 = 8;
            } else {
                v2_13 = 0;
            }
            v1_14.setVisibility(v2_13);
        }
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(new com.yunke.helper.dialog.a(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362679)).setOnClickListener(new com.yunke.helper.dialog.b(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362542)).setOnClickListener(new com.yunke.helper.dialog.c(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362731)).setOnClickListener(new com.yunke.helper.dialog.d(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362376)).setOnClickListener(new com.yunke.helper.dialog.e(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362741)).setOnClickListener(new com.yunke.helper.dialog.f(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362782));
        if (v0_2 != null) {
            v0_2.setOnClickListener(new com.yunke.helper.dialog.g(this));
        }
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559107;
    }

    public final com.yunke.helper.dialog.AddScriptLibraryTypeDialog j0(com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.x = p2;
        return this;
    }
}
