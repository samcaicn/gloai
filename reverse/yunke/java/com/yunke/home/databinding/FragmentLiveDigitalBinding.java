package com.yunke.home.databinding;
public final class FragmentLiveDigitalBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatTextView btnBack;
    public final com.kyleduo.switchbutton.SwitchButton btnCoverSwitch;
    public final android.widget.TextView btnExitFullScreen;
    public final androidx.constraintlayout.widget.ConstraintLayout btnStartLive;
    public final android.widget.TextView btnSwitchLayer;
    public final androidx.appcompat.widget.AppCompatButton btnTimerStart;
    public final android.widget.TextView btnToggleMatting;
    public final androidx.constraintlayout.widget.ConstraintLayout clCover;
    public final androidx.appcompat.widget.LinearLayoutCompat clLayerToolbar;
    public final androidx.constraintlayout.widget.ConstraintLayout clLiveSetting;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvAddBGMusic;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvAddPaster;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvAddShopCar;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvDuration;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvRemote;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvSmartReply;
    public final com.lansosdk.box.LSOLayerDisplayView displayView;
    public final androidx.appcompat.widget.AppCompatEditText etLiveTitle;
    public final androidx.appcompat.widget.AppCompatImageView ivCover;
    public final androidx.appcompat.widget.LinearLayoutCompat llLiveCameraTips;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCoverBase;
    public final com.yunke.home.view.YKLayerTouchView touchView;
    public final androidx.appcompat.widget.AppCompatTextView tvDesc;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveActionTips;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveActionTipsContent;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveTitle;
    public final android.widget.TextView tvStart;
    public final androidx.appcompat.widget.AppCompatTextView tvUpdateCover;
    public final androidx.appcompat.widget.AppCompatTextView tvUpdateCoverAndTitle;
    public final android.view.View viewMask;

    private FragmentLiveDigitalBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatTextView p2, com.kyleduo.switchbutton.SwitchButton p3, android.widget.TextView p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.TextView p6, androidx.appcompat.widget.AppCompatButton p7, android.widget.TextView p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.appcompat.widget.LinearLayoutCompat p10, androidx.constraintlayout.widget.ConstraintLayout p11, com.yunke.home.view.ChooseMaterialEnterView p12, com.yunke.home.view.ChooseMaterialEnterView p13, com.yunke.home.view.ChooseMaterialEnterView p14, com.yunke.home.view.ChooseMaterialEnterView p15, com.yunke.home.view.ChooseMaterialEnterView p16, com.yunke.home.view.ChooseMaterialEnterView p17, com.lansosdk.box.LSOLayerDisplayView p18, androidx.appcompat.widget.AppCompatEditText p19, androidx.appcompat.widget.AppCompatImageView p20, androidx.appcompat.widget.LinearLayoutCompat p21, com.lihang.ShadowLayout p22, com.yunke.home.view.YKLayerTouchView p23, androidx.appcompat.widget.AppCompatTextView p24, androidx.appcompat.widget.AppCompatTextView p25, androidx.appcompat.widget.AppCompatTextView p26, androidx.appcompat.widget.AppCompatTextView p27, android.widget.TextView p28, androidx.appcompat.widget.AppCompatTextView p29, androidx.appcompat.widget.AppCompatTextView p30, android.view.View p31)
    {
        this.rootView = p1;
        this.btnBack = p2;
        this.btnCoverSwitch = p3;
        this.btnExitFullScreen = p4;
        this.btnStartLive = p5;
        this.btnSwitchLayer = p6;
        this.btnTimerStart = p7;
        this.btnToggleMatting = p8;
        this.clCover = p9;
        this.clLayerToolbar = p10;
        this.clLiveSetting = p11;
        this.cmvAddBGMusic = p12;
        this.cmvAddPaster = p13;
        this.cmvAddShopCar = p14;
        this.cmvDuration = p15;
        this.cmvRemote = p16;
        this.cmvSmartReply = p17;
        this.displayView = p18;
        this.etLiveTitle = p19;
        this.ivCover = p20;
        this.llLiveCameraTips = p21;
        this.slCoverBase = p22;
        this.touchView = p23;
        this.tvDesc = p24;
        this.tvLiveActionTips = p25;
        this.tvLiveActionTipsContent = p26;
        this.tvLiveTitle = p27;
        this.tvStart = p28;
        this.tvUpdateCover = p29;
        this.tvUpdateCoverAndTitle = p30;
        this.viewMask = p31;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveDigitalBinding bind(android.view.View p35)
    {
        int v1_0 = com.yunke.home.R$id.btnBack;
        androidx.appcompat.widget.AppCompatTextView v5_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.btn_cover_switch;
            com.kyleduo.switchbutton.SwitchButton v6_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.btnExitFullScreen;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.btnStartLive;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.btnSwitchLayer;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.btnTimerStart;
                            androidx.appcompat.widget.AppCompatButton v10_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.btnToggleMatting;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.clCover;
                                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.clLayerToolbar;
                                        androidx.appcompat.widget.LinearLayoutCompat v13_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.cl_live_setting;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.cmvAddBGMusic;
                                                com.yunke.home.view.ChooseMaterialEnterView v15_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.cmvAddPaster;
                                                    com.yunke.home.view.ChooseMaterialEnterView v16_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.cmvAddShopCar;
                                                        com.yunke.home.view.ChooseMaterialEnterView v17_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.cmvDuration;
                                                            com.yunke.home.view.ChooseMaterialEnterView v18_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.cmvRemote;
                                                                com.yunke.home.view.ChooseMaterialEnterView v19_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.cmvSmartReply;
                                                                    com.yunke.home.view.ChooseMaterialEnterView v20_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.displayView;
                                                                        com.lansosdk.box.LSOLayerDisplayView v21_1 = ((com.lansosdk.box.LSOLayerDisplayView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.et_live_title;
                                                                            androidx.appcompat.widget.AppCompatEditText v22_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.iv_cover;
                                                                                androidx.appcompat.widget.AppCompatImageView v23_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.llLiveCameraTips;
                                                                                    androidx.appcompat.widget.LinearLayoutCompat v24_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.sl_cover_base;
                                                                                        com.lihang.ShadowLayout v25_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.touchView;
                                                                                            com.yunke.home.view.YKLayerTouchView v26_1 = ((com.yunke.home.view.YKLayerTouchView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tvDesc;
                                                                                                androidx.appcompat.widget.AppCompatTextView v27_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.tvLiveActionTips;
                                                                                                    androidx.appcompat.widget.AppCompatTextView v28_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.tvLiveActionTipsContent;
                                                                                                        androidx.appcompat.widget.AppCompatTextView v29_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.tv_live_title;
                                                                                                            androidx.appcompat.widget.AppCompatTextView v30_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.home.R$id.tv_start;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.home.R$id.tv_update_cover;
                                                                                                                    androidx.appcompat.widget.AppCompatTextView v32_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.home.R$id.tv_update_cover_and_title;
                                                                                                                        androidx.appcompat.widget.AppCompatTextView v33_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = com.yunke.home.R$id.viewMask;
                                                                                                                            android.view.View v34 = androidx.viewbinding.ViewBindings.findChildViewById(p35, v1_0);
                                                                                                                            if (v34 != null) {
                                                                                                                                return new com.yunke.home.databinding.FragmentLiveDigitalBinding(((androidx.constraintlayout.widget.ConstraintLayout) p35), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p35.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentLiveDigitalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveDigitalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveDigitalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveDigitalBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_digital, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveDigitalBinding.bind(v2_1);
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
