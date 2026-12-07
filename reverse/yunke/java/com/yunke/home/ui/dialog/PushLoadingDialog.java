package com.yunke.home.ui.dialog;
public final class PushLoadingDialog extends com.lxj.xpopup.core.CenterPopupView {
    public final String y;

    public PushLoadingDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.y = p3;
        return;
    }

    public void D()
    {
        super.D();
        android.widget.TextView v0_7 = ((android.widget.ProgressBar) this.findViewById(com.yunke.home.R$id.progress_bar));
        android.graphics.PorterDuff$Mode v1_1 = v0_7.getProgressDrawable();
        if (v1_1 == null) {
            android.widget.TextView v0_1 = v0_7.getIndeterminateDrawable();
            if (v0_1 != null) {
                v0_1.setColorFilter(-1, android.graphics.PorterDuff$Mode.SRC_IN);
            }
        } else {
            v1_1.setColorFilter(-1, android.graphics.PorterDuff$Mode.SRC_IN);
        }
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_message)).setText(this.y);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_push_progress;
    }
}
