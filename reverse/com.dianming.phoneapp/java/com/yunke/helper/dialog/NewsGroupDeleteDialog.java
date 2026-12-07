package com.yunke.helper.dialog;
public final class NewsGroupDeleteDialog extends com.lxj.xpopup.core.AttachPopupView {
    public static final int G = 8;
    private final boolean E;
    private com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener F;

    static NewsGroupDeleteDialog()
    {
        return;
    }

    public NewsGroupDeleteDialog(android.content.Context p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.E = p3;
        return;
    }

    public synthetic NewsGroupDeleteDialog(android.content.Context p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void Z(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.NewsGroupDeleteDialog.h0(p0, p1);
        return;
    }

    public static synthetic void a0(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.NewsGroupDeleteDialog.f0(p0, p1);
        return;
    }

    public static synthetic void b0(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.NewsGroupDeleteDialog.e0(p0, p1);
        return;
    }

    public static synthetic void c0(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.NewsGroupDeleteDialog.i0(p0, p1);
        return;
    }

    public static synthetic void d0(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.NewsGroupDeleteDialog.g0(p0, p1);
        return;
    }

    private static final void e0(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void f0(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener v1_1 = p0.F;
        if (v1_1 != null) {
            v1_1.onDelete();
        }
        p0.t();
        return;
    }

    private static final void g0(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener v1_1 = p0.F;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void h0(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener v1_1 = p0.F;
        if (v1_1 != null) {
            v1_1.c();
        }
        p0.t();
        return;
    }

    private static final void i0(com.yunke.helper.dialog.NewsGroupDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener v1_1 = p0.F;
        if (v1_1 != null) {
            v1_1.b();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        com.yunke.helper.dialog.a2 v0_4 = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362279));
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362348));
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362716));
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362355));
        androidx.constraintlayout.widget.ConstraintLayout v4_2 = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362365));
        com.yunke.helper.dialog.w1 v5_1 = this.findViewById(2131366310);
        if ((v4_2 != null) && (v5_1 != null)) {
            int v6_1;
            if (!this.E) {
                v6_1 = 8;
            } else {
                v6_1 = 0;
            }
            v4_2.setVisibility(v6_1);
            v5_1.setVisibility(v6_1);
        }
        if (v0_4 != null) {
            v0_4.setOnClickListener(new com.yunke.helper.dialog.w1(this));
        }
        if (v1_2 != null) {
            v1_2.setOnClickListener(new com.yunke.helper.dialog.x1(this));
        }
        if (v2_1 != null) {
            v2_1.setOnClickListener(new com.yunke.helper.dialog.y1(this));
        }
        if (v3_2 != null) {
            v3_2.setOnClickListener(new com.yunke.helper.dialog.z1(this));
        }
        if (v4_2 != null) {
            v4_2.setOnClickListener(new com.yunke.helper.dialog.a2(this));
        }
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559122;
    }

    public final com.yunke.helper.dialog.NewsGroupDeleteDialog j0(com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.F = p2;
        return this;
    }
}
