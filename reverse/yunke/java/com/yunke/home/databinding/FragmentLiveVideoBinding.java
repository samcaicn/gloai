package com.yunke.home.databinding;
public final class FragmentLiveVideoBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatTextView btnBack;
    public final com.kyleduo.switchbutton.SwitchButton btnCoverSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout btnStartLive;
    public final androidx.appcompat.widget.AppCompatButton btnTimerStart;
    public final androidx.constraintlayout.widget.ConstraintLayout clCover;
    public final androidx.constraintlayout.widget.ConstraintLayout clLiveSetting;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvAddAudio;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvAddBGMusic;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvAddPaster;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvAddShopCar;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvDuration;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvLocal;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvRatioType;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvRemote;
    public final com.yunke.home.view.ChooseMaterialEnterView cmvSmartReply;
    public final androidx.appcompat.widget.AppCompatEditText etLiveTitle;
    public final androidx.appcompat.widget.AppCompatImageView ivCover;
    public final androidx.appcompat.widget.LinearLayoutCompat llLiveCameraTips;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCoverBase;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveActionTips;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveActionTipsContent;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveTitle;
    public final android.widget.TextView tvStart;
    public final androidx.appcompat.widget.AppCompatTextView tvUpdateCover;
    public final androidx.appcompat.widget.AppCompatTextView tvUpdateCoverAndTitle;
    public final androidx.media3.ui.PlayerView videoViewRecord;

    private FragmentLiveVideoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatTextView p2, com.kyleduo.switchbutton.SwitchButton p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.appcompat.widget.AppCompatButton p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.ConstraintLayout p7, com.yunke.home.view.ChooseMaterialEnterView p8, com.yunke.home.view.ChooseMaterialEnterView p9, com.yunke.home.view.ChooseMaterialEnterView p10, com.yunke.home.view.ChooseMaterialEnterView p11, com.yunke.home.view.ChooseMaterialEnterView p12, com.yunke.home.view.ChooseMaterialEnterView p13, com.yunke.home.view.ChooseMaterialEnterView p14, com.yunke.home.view.ChooseMaterialEnterView p15, com.yunke.home.view.ChooseMaterialEnterView p16, androidx.appcompat.widget.AppCompatEditText p17, androidx.appcompat.widget.AppCompatImageView p18, androidx.appcompat.widget.LinearLayoutCompat p19, com.lihang.ShadowLayout p20, androidx.appcompat.widget.AppCompatTextView p21, androidx.appcompat.widget.AppCompatTextView p22, androidx.appcompat.widget.AppCompatTextView p23, android.widget.TextView p24, androidx.appcompat.widget.AppCompatTextView p25, androidx.appcompat.widget.AppCompatTextView p26, androidx.media3.ui.PlayerView p27)
    {
        this.rootView = p1;
        this.btnBack = p2;
        this.btnCoverSwitch = p3;
        this.btnStartLive = p4;
        this.btnTimerStart = p5;
        this.clCover = p6;
        this.clLiveSetting = p7;
        this.cmvAddAudio = p8;
        this.cmvAddBGMusic = p9;
        this.cmvAddPaster = p10;
        this.cmvAddShopCar = p11;
        this.cmvDuration = p12;
        this.cmvLocal = p13;
        this.cmvRatioType = p14;
        this.cmvRemote = p15;
        this.cmvSmartReply = p16;
        this.etLiveTitle = p17;
        this.ivCover = p18;
        this.llLiveCameraTips = p19;
        this.slCoverBase = p20;
        this.tvLiveActionTips = p21;
        this.tvLiveActionTipsContent = p22;
        this.tvLiveTitle = p23;
        this.tvStart = p24;
        this.tvUpdateCover = p25;
        this.tvUpdateCoverAndTitle = p26;
        this.videoViewRecord = p27;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveVideoBinding bind(android.view.View p31)
    {
        int v1_0 = com.yunke.home.R$id.btnBack;
        androidx.appcompat.widget.AppCompatTextView v5_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.btn_cover_switch;
            com.kyleduo.switchbutton.SwitchButton v6_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.btnStartLive;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.btnTimerStart;
                    androidx.appcompat.widget.AppCompatButton v8_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.clCover;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.cl_live_setting;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.cmvAddAudio;
                                com.yunke.home.view.ChooseMaterialEnterView v11_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.cmvAddBGMusic;
                                    com.yunke.home.view.ChooseMaterialEnterView v12_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.cmvAddPaster;
                                        com.yunke.home.view.ChooseMaterialEnterView v13_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.cmvAddShopCar;
                                            com.yunke.home.view.ChooseMaterialEnterView v14_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.cmvDuration;
                                                com.yunke.home.view.ChooseMaterialEnterView v15_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.cmvLocal;
                                                    com.yunke.home.view.ChooseMaterialEnterView v16_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.cmvRatioType;
                                                        com.yunke.home.view.ChooseMaterialEnterView v17_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.cmvRemote;
                                                            com.yunke.home.view.ChooseMaterialEnterView v18_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.cmvSmartReply;
                                                                com.yunke.home.view.ChooseMaterialEnterView v19_1 = ((com.yunke.home.view.ChooseMaterialEnterView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.et_live_title;
                                                                    androidx.appcompat.widget.AppCompatEditText v20_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.iv_cover;
                                                                        androidx.appcompat.widget.AppCompatImageView v21_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.llLiveCameraTips;
                                                                            androidx.appcompat.widget.LinearLayoutCompat v22_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.sl_cover_base;
                                                                                com.lihang.ShadowLayout v23_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tvLiveActionTips;
                                                                                    androidx.appcompat.widget.AppCompatTextView v24_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tvLiveActionTipsContent;
                                                                                        androidx.appcompat.widget.AppCompatTextView v25_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tv_live_title;
                                                                                            androidx.appcompat.widget.AppCompatTextView v26_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tv_start;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.tv_update_cover;
                                                                                                    androidx.appcompat.widget.AppCompatTextView v28_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.tv_update_cover_and_title;
                                                                                                        androidx.appcompat.widget.AppCompatTextView v29_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.videoViewRecord;
                                                                                                            androidx.media3.ui.PlayerView v30_1 = ((androidx.media3.ui.PlayerView) androidx.viewbinding.ViewBindings.findChildViewById(p31, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                return new com.yunke.home.databinding.FragmentLiveVideoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p31), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p31.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentLiveVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveVideoBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_video, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveVideoBinding.bind(v2_1);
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
