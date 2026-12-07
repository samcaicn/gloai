package com.yunke.helper.dialog;
public final class TaskSelectTypeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int x = 8;
    private com.yunke.helper.dialog.TaskSelectTypeDialog$OnClickListener w;

    static TaskSelectTypeDialog()
    {
        return;
    }

    public TaskSelectTypeDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.TaskSelectTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.TaskSelectTypeDialog.a0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.TaskSelectTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.TaskSelectTypeDialog.Z(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.TaskSelectTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.TaskSelectTypeDialog.Y(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.TaskSelectTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.TaskSelectTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.TaskSelectTypeDialog$OnClickListener v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void a0(com.yunke.helper.dialog.TaskSelectTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.TaskSelectTypeDialog$OnClickListener v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.b();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.ImageView) this.findViewById(2131363490)).setOnClickListener(new com.yunke.helper.dialog.g3(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362394)).setOnClickListener(new com.yunke.helper.dialog.h3(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362401)).setOnClickListener(new com.yunke.helper.dialog.i3(this));
        return;
    }

    public final com.yunke.helper.dialog.TaskSelectTypeDialog b0(com.yunke.helper.dialog.TaskSelectTypeDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559141;
    }
}
