package com.yunke.base.widget;
public final class CommonLoadingDialog extends androidx.appcompat.app.AppCompatDialog {
    public android.widget.TextView a;

    public CommonLoadingDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, com.yunke.base.R$style.Translate_Dialog);
        super.setContentView(com.yunke.base.R$layout.common_dialog_loading);
        super.b();
        return;
    }

    public final void b()
    {
        this.a = ((android.widget.TextView) this.findViewById(com.yunke.base.R$id.tvMessage));
        return;
    }

    public final void setMessage(CharSequence p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            android.widget.TextView v1_1 = this.a;
            if (v1_1 != null) {
                v1_1.setText(p2);
            }
        }
        return;
    }
}
