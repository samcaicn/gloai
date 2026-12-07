package com.yunke.home.databinding;
public final class LayoutCoverAndTitleSettingBinding implements androidx.viewbinding.ViewBinding {
    public final com.kyleduo.switchbutton.SwitchButton btnCoverSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout clCover;
    public final androidx.appcompat.widget.AppCompatEditText etLiveTitle;
    public final androidx.appcompat.widget.AppCompatImageView ivCover;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCoverBase;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvUpdateCover;
    public final androidx.appcompat.widget.AppCompatTextView tvUpdateCoverAndTitle;

    private LayoutCoverAndTitleSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.kyleduo.switchbutton.SwitchButton p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.appcompat.widget.AppCompatEditText p4, androidx.appcompat.widget.AppCompatImageView p5, com.lihang.ShadowLayout p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.appcompat.widget.AppCompatTextView p8, androidx.appcompat.widget.AppCompatTextView p9)
    {
        this.rootView = p1;
        this.btnCoverSwitch = p2;
        this.clCover = p3;
        this.etLiveTitle = p4;
        this.ivCover = p5;
        this.slCoverBase = p6;
        this.tvLiveTitle = p7;
        this.tvUpdateCover = p8;
        this.tvUpdateCoverAndTitle = p9;
        return;
    }

    public static com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.home.R$id.btn_cover_switch;
        com.kyleduo.switchbutton.SwitchButton v4_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.et_live_title;
            androidx.appcompat.widget.AppCompatEditText v6_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v6_1 != null) {
                v0_0 = com.yunke.home.R$id.iv_cover;
                androidx.appcompat.widget.AppCompatImageView v7_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.home.R$id.sl_cover_base;
                    com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_live_title;
                        androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v9_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_update_cover;
                            androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v10_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_update_cover_and_title;
                                androidx.appcompat.widget.AppCompatTextView v11_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v11_1 != null) {
                                    return new com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p12), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_cover_and_title_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutCoverAndTitleSettingBinding.bind(v2_1);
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
