package com.yunke.material.dialog;
public final class IndividualMaterialMoreDialog extends com.lxj.xpopup.core.AttachPopupView {
    private com.yunke.material.dialog.IndividualMaterialMoreDialog$OnClickListener E;
    private boolean F;

    public IndividualMaterialMoreDialog(android.content.Context p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.F = p3;
        return;
    }

    public synthetic IndividualMaterialMoreDialog(android.content.Context p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void Z(com.yunke.material.dialog.IndividualMaterialMoreDialog p0, android.view.View p1)
    {
        com.yunke.material.dialog.IndividualMaterialMoreDialog.c0(p0, p1);
        return;
    }

    public static synthetic void a0(com.yunke.material.dialog.IndividualMaterialMoreDialog p0, android.view.View p1)
    {
        com.yunke.material.dialog.IndividualMaterialMoreDialog.b0(p0, p1);
        return;
    }

    private static final void b0(com.yunke.material.dialog.IndividualMaterialMoreDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.material.dialog.IndividualMaterialMoreDialog$OnClickListener v1_1 = p0.E;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void c0(com.yunke.material.dialog.IndividualMaterialMoreDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.material.dialog.IndividualMaterialMoreDialog$OnClickListener v1_1 = p0.E;
        if (v1_1 != null) {
            v1_1.onDelete();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        com.yunke.material.dialog.d v1_5;
        super.J();
        android.widget.LinearLayout v0_5 = ((android.widget.LinearLayout) this.findViewById(com.yunke.material.R$id.more_choose));
        if (!this.F) {
            v1_5 = 8;
        } else {
            v1_5 = 0;
        }
        v0_5.setVisibility(v1_5);
        v0_5.setOnClickListener(new com.yunke.material.dialog.c(this));
        ((android.widget.LinearLayout) this.findViewById(com.yunke.material.R$id.delete)).setOnClickListener(new com.yunke.material.dialog.d(this));
        return;
    }

    public final com.yunke.material.dialog.IndividualMaterialMoreDialog d0(com.yunke.material.dialog.IndividualMaterialMoreDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.E = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return com.yunke.material.R$layout.inidividual_more_dialog;
    }

    protected int getMaxWidth()
    {
        return -1;
    }

    protected int getPopupWidth()
    {
        return -1;
    }
}
