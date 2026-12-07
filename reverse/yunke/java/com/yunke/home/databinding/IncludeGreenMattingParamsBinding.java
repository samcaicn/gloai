package com.yunke.home.databinding;
public final class IncludeGreenMattingParamsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivGreenMattingLevelTip;
    public final android.widget.ImageView ivGreenMaxThresholdTip;
    public final android.widget.ImageView ivGreenMinThresholdTip;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final android.widget.SeekBar seekBarGreenMattingLevel;
    public final android.widget.SeekBar seekBarGreenMaxThreshold;
    public final android.widget.SeekBar seekBarGreenMinThreshold;
    public final android.widget.TextView tvGreenMattingLevelValue;
    public final android.widget.TextView tvGreenMaxThresholdValue;
    public final android.widget.TextView tvGreenMinThresholdValue;
    public final android.widget.TextView tvResetGreenMattingParams;

    private IncludeGreenMattingParamsBinding(androidx.appcompat.widget.LinearLayoutCompat p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.SeekBar p5, android.widget.SeekBar p6, android.widget.SeekBar p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.ivGreenMattingLevelTip = p2;
        this.ivGreenMaxThresholdTip = p3;
        this.ivGreenMinThresholdTip = p4;
        this.seekBarGreenMattingLevel = p5;
        this.seekBarGreenMaxThreshold = p6;
        this.seekBarGreenMinThreshold = p7;
        this.tvGreenMattingLevelValue = p8;
        this.tvGreenMaxThresholdValue = p9;
        this.tvGreenMinThresholdValue = p10;
        this.tvResetGreenMattingParams = p11;
        return;
    }

    public static com.yunke.home.databinding.IncludeGreenMattingParamsBinding bind(android.view.View p14)
    {
        int v0_0 = com.yunke.home.R$id.ivGreenMattingLevelTip;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivGreenMaxThresholdTip;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.ivGreenMinThresholdTip;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.seekBarGreenMattingLevel;
                    android.widget.SeekBar v7_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.seekBarGreenMaxThreshold;
                        android.widget.SeekBar v8_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.seekBarGreenMinThreshold;
                            android.widget.SeekBar v9_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvGreenMattingLevelValue;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tvGreenMaxThresholdValue;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tvGreenMinThresholdValue;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tvResetGreenMattingParams;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                            if (v13_1 != null) {
                                                return new com.yunke.home.databinding.IncludeGreenMattingParamsBinding(((androidx.appcompat.widget.LinearLayoutCompat) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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

    public static com.yunke.home.databinding.IncludeGreenMattingParamsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.IncludeGreenMattingParamsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.IncludeGreenMattingParamsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.IncludeGreenMattingParamsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.include_green_matting_params, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.IncludeGreenMattingParamsBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.LinearLayoutCompat getRoot()
    {
        return this.rootView;
    }
}
