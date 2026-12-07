package com.yunke.helper.dialog;
public final class AnswerTypeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int z = 8;
    private com.yunke.helper.dialog.AnswerTypeDialog$OnClickListener w;
    private final String x;
    private final String y;

    static AnswerTypeDialog()
    {
        return;
    }

    public AnswerTypeDialog(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "leftText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rightText");
        super(p2);
        super.x = p3;
        super.y = p4;
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.AnswerTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AnswerTypeDialog.Z(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AnswerTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AnswerTypeDialog.a0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.AnswerTypeDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AnswerTypeDialog.Y(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.AnswerTypeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.AnswerTypeDialog$OnClickListener v2_1 = p1.w;
        if (v2_1 != null) {
            v2_1.a("1");
        }
        p1.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.AnswerTypeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.AnswerTypeDialog$OnClickListener v2_1 = p1.w;
        if (v2_1 != null) {
            v2_1.a("2");
        }
        p1.t();
        return;
    }

    private static final void a0(com.yunke.helper.dialog.AnswerTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        ((android.widget.TextView) this.findViewById(2131365468)).setText(this.x);
        ((android.widget.TextView) this.findViewById(2131365801)).setText(this.y);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362205)).setOnClickListener(new com.yunke.helper.dialog.q(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362207)).setOnClickListener(new com.yunke.helper.dialog.r(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.dialog.s(this));
        return;
    }

    public final com.yunke.helper.dialog.AnswerTypeDialog b0(com.yunke.helper.dialog.AnswerTypeDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559083;
    }
}
