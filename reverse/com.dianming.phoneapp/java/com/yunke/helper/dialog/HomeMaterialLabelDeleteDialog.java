package com.yunke.helper.dialog;
public final class HomeMaterialLabelDeleteDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int A = 8;
    private com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog$OnClickListener y;
    private final String z;

    static HomeMaterialLabelDeleteDialog()
    {
        return;
    }

    public HomeMaterialLabelDeleteDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.z = p3;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog.Y(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog.Z(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog$OnClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((com.lihang.ShadowLayout) this.findViewById(2131364624)).setOnClickListener(new com.yunke.helper.dialog.r0(this));
        ((com.lihang.ShadowLayout) this.findViewById(2131364584)).setOnClickListener(new com.yunke.helper.dialog.s0(this));
        ((android.widget.TextView) this.findViewById(2131365207)).setText(this.z);
        return;
    }

    public final com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog a0(com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559105;
    }

    protected int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    protected int getMaxWidth()
    {
        return -1;
    }
}
