package com.yunke.helper.dialog.loading;
public final class PushLoadingDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z;
    private final String y;

    static PushLoadingDialog()
    {
        return;
    }

    public PushLoadingDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.y = p3;
        return;
    }

    protected void J()
    {
        super.J();
        android.widget.TextView v0_7 = ((android.widget.ProgressBar) this.findViewById(2131364261));
        android.graphics.PorterDuff$Mode v1_2 = v0_7.getProgressDrawable();
        if (v1_2 == null) {
            android.widget.TextView v0_1 = v0_7.getIndeterminateDrawable();
            if (v0_1 != null) {
                v0_1.setColorFilter(-1, android.graphics.PorterDuff$Mode.SRC_IN);
            }
        } else {
            v1_2.setColorFilter(-1, android.graphics.PorterDuff$Mode.SRC_IN);
        }
        ((android.widget.TextView) this.findViewById(2131365517)).setText(this.y);
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559127;
    }
}
