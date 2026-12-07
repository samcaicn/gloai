package com.yunke.material.dialog;
public final class IndividualMaterialDeleteDialog extends com.lxj.xpopup.core.CenterPopupView {
    private com.yunke.material.dialog.IndividualMaterialDeleteDialog$OnClickListener y;

    public IndividualMaterialDeleteDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void W(com.yunke.material.dialog.IndividualMaterialDeleteDialog p0, android.view.View p1)
    {
        com.yunke.material.dialog.IndividualMaterialDeleteDialog.Z(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.material.dialog.IndividualMaterialDeleteDialog p0, android.view.View p1)
    {
        com.yunke.material.dialog.IndividualMaterialDeleteDialog.Y(p0, p1);
        return;
    }

    private static final void Y(com.yunke.material.dialog.IndividualMaterialDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void Z(com.yunke.material.dialog.IndividualMaterialDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.material.dialog.IndividualMaterialDeleteDialog$OnClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.onClick();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(com.yunke.material.R$id.tv_cancel)).setOnClickListener(new com.yunke.material.dialog.a(this));
        ((android.widget.TextView) this.findViewById(com.yunke.material.R$id.tv_confirm)).setOnClickListener(new com.yunke.material.dialog.b(this));
        return;
    }

    public final com.yunke.material.dialog.IndividualMaterialDeleteDialog a0(com.yunke.material.dialog.IndividualMaterialDeleteDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return com.yunke.material.R$layout.delete_dialog_ios;
    }

    protected int getMaxWidth()
    {
        return -1;
    }
}
