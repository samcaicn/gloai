package com.yunke.home.databinding;
public final class DialogUpgradeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clDialog;
    public final android.widget.ImageView ivTitle;
    public final android.widget.ProgressBar pbDownload;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final android.widget.TextView tvDownloadProgress;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvRemind;
    public final android.widget.TextView tvUpgrade;

    private DialogUpgradeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ProgressBar p4, com.lihang.ShadowLayout p5, com.lihang.ShadowLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.clDialog = p2;
        this.ivTitle = p3;
        this.pbDownload = p4;
        this.slCancel = p5;
        this.slOk = p6;
        this.tvDownloadProgress = p7;
        this.tvMessage = p8;
        this.tvRemind = p9;
        this.tvUpgrade = p10;
        return;
    }

    public static com.yunke.home.databinding.DialogUpgradeBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.cl_dialog;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_title;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.pb_download;
                android.widget.ProgressBar v6_1 = ((android.widget.ProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.sl_cancel;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.sl_ok;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_download_progress;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_message;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_remind;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_upgrade;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                        if (v12_1 != null) {
                                            return new com.yunke.home.databinding.DialogUpgradeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogUpgradeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogUpgradeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogUpgradeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogUpgradeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_upgrade, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogUpgradeBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
