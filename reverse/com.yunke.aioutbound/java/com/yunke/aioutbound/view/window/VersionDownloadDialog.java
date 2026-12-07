package com.yunke.aioutbound.view.window;
public final class VersionDownloadDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static com.yunke.aioutbound.view.window.VersionDownloadDialog b;
    public kotlin.jvm.functions.Function0 a;

    public VersionDownloadDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        return;
    }

    public final void c(int p3)
    {
        String v3_3 = kotlin.ranges.RangesKt.coerceIn(p3, 0, 100);
        StringBuilder v0_4 = ((com.yunke.aioutbound.databinding.DialogVersionDownloadBinding) this.getMViewBinding());
        if (v0_4 != null) {
            StringBuilder v0_5 = v0_4.progressBar;
            if (v0_5 != null) {
                v0_5.setProgress(v3_3);
            }
        }
        android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.DialogVersionDownloadBinding) this.getMViewBinding());
        if (v2_2 != null) {
            android.widget.TextView v2_3 = v2_2.tvPercent;
            if (v2_3 != null) {
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append(v3_3);
                v0_2.append("%");
                v2_3.setText(v0_2.toString());
            }
        }
        return;
    }

    public final void initData()
    {
        this.setCancelable(1);
        this.setCanceledOnTouchOutside(0);
        android.widget.TextView v1_4 = this.getWindow();
        if (v1_4 != null) {
            v1_4.setDimAmount(0);
        }
        this.setOnDismissListener(new dx(this, 11));
        android.widget.TextView v1_2 = ((com.yunke.aioutbound.databinding.DialogVersionDownloadBinding) this.getMViewBinding());
        if (v1_2 != null) {
            android.widget.TextView v1_3 = v1_2.tvCancel;
            if (v1_3 != null) {
                v1_3.setOnClickListener(new ro4(this, 4));
            }
        }
        this.c(0);
        return;
    }

    public final void onBackPressed()
    {
        boolean v0_0 = this.a;
        this.a = 0;
        if (v0_0) {
            v0_0.invoke();
        }
        if (this.isShowing()) {
            this.dismiss();
        }
        return;
    }
}
