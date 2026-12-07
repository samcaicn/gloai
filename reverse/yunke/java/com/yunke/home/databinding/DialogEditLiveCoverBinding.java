package com.yunke.home.databinding;
public final class DialogEditLiveCoverBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnCommit;
    public final com.kyleduo.switchbutton.SwitchButton btnCoverSwitch;
    public final androidx.appcompat.widget.AppCompatEditText etLiveTitle;
    public final android.widget.ImageView ivClose;
    public final androidx.appcompat.widget.AppCompatImageView ivCover;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCoverBase;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveTitle;
    public final android.widget.TextView tvTips;
    public final android.widget.TextView tvTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvUpdateCover;

    private DialogEditLiveCoverBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, com.kyleduo.switchbutton.SwitchButton p3, androidx.appcompat.widget.AppCompatEditText p4, android.widget.ImageView p5, androidx.appcompat.widget.AppCompatImageView p6, com.lihang.ShadowLayout p7, androidx.appcompat.widget.AppCompatTextView p8, android.widget.TextView p9, android.widget.TextView p10, androidx.appcompat.widget.AppCompatTextView p11)
    {
        this.rootView = p1;
        this.btnCommit = p2;
        this.btnCoverSwitch = p3;
        this.etLiveTitle = p4;
        this.ivClose = p5;
        this.ivCover = p6;
        this.slCoverBase = p7;
        this.tvLiveTitle = p8;
        this.tvTips = p9;
        this.tvTitle = p10;
        this.tvUpdateCover = p11;
        return;
    }

    public static com.yunke.home.databinding.DialogEditLiveCoverBinding bind(android.view.View p14)
    {
        int v0_0 = com.yunke.home.R$id.btn_commit;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.btn_cover_switch;
            com.kyleduo.switchbutton.SwitchButton v5_0 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.et_live_title;
                androidx.appcompat.widget.AppCompatEditText v6_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.ivClose;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_cover;
                        androidx.appcompat.widget.AppCompatImageView v8_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.sl_cover_base;
                            com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_live_title;
                                androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tvTips;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tvTitle;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tv_update_cover;
                                            androidx.appcompat.widget.AppCompatTextView v13_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                            if (v13_1 != null) {
                                                return new com.yunke.home.databinding.DialogEditLiveCoverBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogEditLiveCoverBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogEditLiveCoverBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogEditLiveCoverBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogEditLiveCoverBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_edit_live_cover, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogEditLiveCoverBinding.bind(v2_1);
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
