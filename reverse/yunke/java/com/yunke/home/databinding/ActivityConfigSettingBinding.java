package com.yunke.home.databinding;
public final class ActivityConfigSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.appcompat.widget.AppCompatEditText etBGMusicVolume;
    public final androidx.appcompat.widget.AppCompatEditText etDYVerifyTimeout;
    public final androidx.appcompat.widget.AppCompatEditText etGoodChangeDelay;
    public final androidx.appcompat.widget.AppCompatEditText etGreenLevel;
    public final androidx.appcompat.widget.AppCompatEditText etGreenMaxValue;
    public final androidx.appcompat.widget.AppCompatEditText etGreenMinvALUE;
    public final androidx.appcompat.widget.AppCompatEditText etMainChannelVolume;
    public final androidx.appcompat.widget.AppCompatEditText etMicVolume;
    public final android.widget.LinearLayout llEnableLiveProbe;
    public final android.widget.LinearLayout llEnableResolutionHook;
    private final android.widget.LinearLayout rootView;
    public final com.kyleduo.switchbutton.SwitchButton switchDyTestLive;
    public final com.kyleduo.switchbutton.SwitchButton switchEnableDirectPlayMode;
    public final com.kyleduo.switchbutton.SwitchButton switchEnableEnhance;
    public final com.kyleduo.switchbutton.SwitchButton switchEnableLiveProbe;
    public final com.kyleduo.switchbutton.SwitchButton switchEnableResolutionHook;
    public final com.kyleduo.switchbutton.SwitchButton switchEnableUsePortraitorFirst;
    public final androidx.appcompat.widget.Toolbar titleBar;
    public final android.widget.TextView tvAdd;

    private ActivityConfigSettingBinding(android.widget.LinearLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.appcompat.widget.AppCompatEditText p3, androidx.appcompat.widget.AppCompatEditText p4, androidx.appcompat.widget.AppCompatEditText p5, androidx.appcompat.widget.AppCompatEditText p6, androidx.appcompat.widget.AppCompatEditText p7, androidx.appcompat.widget.AppCompatEditText p8, androidx.appcompat.widget.AppCompatEditText p9, androidx.appcompat.widget.AppCompatEditText p10, android.widget.LinearLayout p11, android.widget.LinearLayout p12, com.kyleduo.switchbutton.SwitchButton p13, com.kyleduo.switchbutton.SwitchButton p14, com.kyleduo.switchbutton.SwitchButton p15, com.kyleduo.switchbutton.SwitchButton p16, com.kyleduo.switchbutton.SwitchButton p17, com.kyleduo.switchbutton.SwitchButton p18, androidx.appcompat.widget.Toolbar p19, android.widget.TextView p20)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.etBGMusicVolume = p3;
        this.etDYVerifyTimeout = p4;
        this.etGoodChangeDelay = p5;
        this.etGreenLevel = p6;
        this.etGreenMaxValue = p7;
        this.etGreenMinvALUE = p8;
        this.etMainChannelVolume = p9;
        this.etMicVolume = p10;
        this.llEnableLiveProbe = p11;
        this.llEnableResolutionHook = p12;
        this.switchDyTestLive = p13;
        this.switchEnableDirectPlayMode = p14;
        this.switchEnableEnhance = p15;
        this.switchEnableLiveProbe = p16;
        this.switchEnableResolutionHook = p17;
        this.switchEnableUsePortraitorFirst = p18;
        this.titleBar = p19;
        this.tvAdd = p20;
        return;
    }

    public static com.yunke.home.databinding.ActivityConfigSettingBinding bind(android.view.View p24)
    {
        int v1_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.etBGMusicVolume;
            androidx.appcompat.widget.AppCompatEditText v6_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.etDYVerifyTimeout;
                androidx.appcompat.widget.AppCompatEditText v7_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.etGoodChangeDelay;
                    androidx.appcompat.widget.AppCompatEditText v8_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.etGreenLevel;
                        androidx.appcompat.widget.AppCompatEditText v9_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.etGreenMaxValue;
                            androidx.appcompat.widget.AppCompatEditText v10_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.etGreenMinvALUE;
                                androidx.appcompat.widget.AppCompatEditText v11_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.etMainChannelVolume;
                                    androidx.appcompat.widget.AppCompatEditText v12_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.etMicVolume;
                                        androidx.appcompat.widget.AppCompatEditText v13_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.llEnableLiveProbe;
                                            android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.llEnableResolutionHook;
                                                android.widget.LinearLayout v15_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.switchDyTestLive;
                                                    com.kyleduo.switchbutton.SwitchButton v16_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.switchEnableDirectPlayMode;
                                                        com.kyleduo.switchbutton.SwitchButton v17_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.switchEnableEnhance;
                                                            com.kyleduo.switchbutton.SwitchButton v18_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.switchEnableLiveProbe;
                                                                com.kyleduo.switchbutton.SwitchButton v19_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.switchEnableResolutionHook;
                                                                    com.kyleduo.switchbutton.SwitchButton v20_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.switchEnableUsePortraitorFirst;
                                                                        com.kyleduo.switchbutton.SwitchButton v21_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.title_bar;
                                                                            androidx.appcompat.widget.Toolbar v22_1 = ((androidx.appcompat.widget.Toolbar) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tv_add;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    return new com.yunke.home.databinding.ActivityConfigSettingBinding(((android.widget.LinearLayout) p24), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1);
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
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p24.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ActivityConfigSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityConfigSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityConfigSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityConfigSettingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_config_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityConfigSettingBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
