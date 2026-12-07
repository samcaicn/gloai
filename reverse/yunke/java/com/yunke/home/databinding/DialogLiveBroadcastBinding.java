package com.yunke.home.databinding;
public final class DialogLiveBroadcastBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clDialog;
    public final android.widget.ImageView ivTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvRemind;

    private DialogLiveBroadcastBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, com.lihang.ShadowLayout p4, com.lihang.ShadowLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clDialog = p2;
        this.ivTitle = p3;
        this.slCancel = p4;
        this.slOk = p5;
        this.tvCancel = p6;
        this.tvConfirm = p7;
        this.tvMessage = p8;
        this.tvRemind = p9;
        return;
    }

    public static com.yunke.home.databinding.DialogLiveBroadcastBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.home.R$id.cl_dialog;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_title;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.sl_cancel;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.sl_ok;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_cancel;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_confirm;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_message;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_remind;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.home.databinding.DialogLiveBroadcastBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogLiveBroadcastBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogLiveBroadcastBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogLiveBroadcastBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogLiveBroadcastBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_live_broadcast, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogLiveBroadcastBinding.bind(v2_1);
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
