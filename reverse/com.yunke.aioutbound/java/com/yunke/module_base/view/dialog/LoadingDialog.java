package com.yunke.module_base.view.dialog;
public final class LoadingDialog extends oa {
    private android.widget.TextView loadingTv;

    public LoadingDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.transparentDialog);
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        this.setCanceledOnTouchOutside(1);
        super.onCreate(p2);
        this.setContentView(com.yunke.module_base.R$layout.dialog_loading);
        this.loadingTv = ((android.widget.TextView) this.findViewById(com.yunke.module_base.R$id.loading_tv));
        return;
    }

    public final void onDismiss()
    {
        if (this.isShowing()) {
            this.dismiss();
        }
        return;
    }

    public final com.yunke.module_base.view.dialog.LoadingDialog onShow()
    {
        if (!this.isShowing()) {
            if (this.getContext() != null) {
                this.show();
            } else {
                return 0;
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.LoadingDialog setText(String p2)
    {
        if (p2 != null) {
            android.widget.TextView v0 = this.loadingTv;
            if (v0 != null) {
                v0.setText(p2);
            }
        }
        return this;
    }
}
