package com.yunke.aioutbound.view.window;
public final class UploadDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public g32 a;
    public g32 b;

    public UploadDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public final void initData()
    {
        this.setCancelable(0);
        this.setCanceledOnTouchOutside(0);
        os4 v1_6 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) this.getMViewBinding());
        if (v1_6 != null) {
            os4 v1_7 = v1_6.progressBar;
            if (v1_7 != null) {
                v1_7.setEnabled(0);
            }
        }
        os4 v1_1 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) this.getMViewBinding());
        if (v1_1 != null) {
            os4 v1_2 = v1_1.btRetry;
            if (v1_2 != null) {
                v1_2.setOnClickListener(new os4(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogUploadBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.btCancel;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new os4(this, 1));
            }
        }
        return;
    }
}
