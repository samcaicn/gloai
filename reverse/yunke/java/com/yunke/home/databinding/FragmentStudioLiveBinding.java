package com.yunke.home.databinding;
public final class FragmentStudioLiveBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatTextView btnBack;
    public final android.widget.TextView btnSave;
    public final androidx.constraintlayout.widget.ConstraintLayout btnStartLive;
    public final androidx.appcompat.widget.AppCompatButton btnTimerStart;
    public final com.lansosdk.box.LSOLayerDisplayView displayView;
    public final android.widget.ImageView ivToolsClearScreen;
    public final android.widget.ImageView ivToolsMic;
    public final android.widget.ImageView ivToolsPlatform;
    public final android.widget.ImageView ivToolsShowSafeArea;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutLayerList;
    public final android.widget.TextView layoutSafeAreaLeft;
    public final android.widget.TextView layoutSafeAreaRight;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutToolsClearScreen;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutToolsLeft;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutToolsLeft2;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutToolsLeft3;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutToolsMic;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutToolsRight;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutToolsRight2;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutToolsShowSafeArea;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvLayerList;
    public final com.yunke.home.view.LiveLayerTouchView touchView;
    public final android.widget.TextView tvCanvasRatio;
    public final android.widget.TextView tvLayerListTitle;
    public final android.widget.TextView tvStart;
    public final com.yunke.home.view.ToolButtonWithBadge tvToolsAudio;
    public final com.yunke.home.view.ToolButtonWithBadge tvToolsBackground;
    public final android.widget.TextView tvToolsClearScreen;
    public final android.widget.TextView tvToolsComponent;
    public final com.yunke.home.view.ToolButtonWithBadge tvToolsDuration;
    public final com.yunke.home.view.ToolButtonWithBadge tvToolsMakeMoney;
    public final android.widget.TextView tvToolsMic;
    public final com.yunke.home.view.ToolButtonWithBadge tvToolsMusic;
    public final android.widget.TextView tvToolsPlatform;
    public final com.yunke.home.view.ToolButtonWithBadge tvToolsRatio;
    public final com.yunke.home.view.ToolButtonWithBadge tvToolsReply;
    public final com.yunke.home.view.ToolButtonWithBadge tvToolsScript;
    public final android.widget.TextView tvToolsShowSafeArea;
    public final android.view.View viewAudioLine;

    private FragmentStudioLiveBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatTextView p2, android.widget.TextView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.appcompat.widget.AppCompatButton p5, com.lansosdk.box.LSOLayerDisplayView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, androidx.constraintlayout.widget.ConstraintLayout p11, android.widget.TextView p12, android.widget.TextView p13, androidx.appcompat.widget.LinearLayoutCompat p14, androidx.appcompat.widget.LinearLayoutCompat p15, androidx.appcompat.widget.LinearLayoutCompat p16, androidx.appcompat.widget.LinearLayoutCompat p17, androidx.appcompat.widget.LinearLayoutCompat p18, androidx.appcompat.widget.LinearLayoutCompat p19, androidx.appcompat.widget.LinearLayoutCompat p20, androidx.appcompat.widget.LinearLayoutCompat p21, androidx.recyclerview.widget.RecyclerView p22, com.yunke.home.view.LiveLayerTouchView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, com.yunke.home.view.ToolButtonWithBadge p27, com.yunke.home.view.ToolButtonWithBadge p28, android.widget.TextView p29, android.widget.TextView p30, com.yunke.home.view.ToolButtonWithBadge p31, com.yunke.home.view.ToolButtonWithBadge p32, android.widget.TextView p33, com.yunke.home.view.ToolButtonWithBadge p34, android.widget.TextView p35, com.yunke.home.view.ToolButtonWithBadge p36, com.yunke.home.view.ToolButtonWithBadge p37, com.yunke.home.view.ToolButtonWithBadge p38, android.widget.TextView p39, android.view.View p40)
    {
        this.rootView = p1;
        this.btnBack = p2;
        this.btnSave = p3;
        this.btnStartLive = p4;
        this.btnTimerStart = p5;
        this.displayView = p6;
        this.ivToolsClearScreen = p7;
        this.ivToolsMic = p8;
        this.ivToolsPlatform = p9;
        this.ivToolsShowSafeArea = p10;
        this.layoutLayerList = p11;
        this.layoutSafeAreaLeft = p12;
        this.layoutSafeAreaRight = p13;
        this.layoutToolsClearScreen = p14;
        this.layoutToolsLeft = p15;
        this.layoutToolsLeft2 = p16;
        this.layoutToolsLeft3 = p17;
        this.layoutToolsMic = p18;
        this.layoutToolsRight = p19;
        this.layoutToolsRight2 = p20;
        this.layoutToolsShowSafeArea = p21;
        this.rvLayerList = p22;
        this.touchView = p23;
        this.tvCanvasRatio = p24;
        this.tvLayerListTitle = p25;
        this.tvStart = p26;
        this.tvToolsAudio = p27;
        this.tvToolsBackground = p28;
        this.tvToolsClearScreen = p29;
        this.tvToolsComponent = p30;
        this.tvToolsDuration = p31;
        this.tvToolsMakeMoney = p32;
        this.tvToolsMic = p33;
        this.tvToolsMusic = p34;
        this.tvToolsPlatform = p35;
        this.tvToolsRatio = p36;
        this.tvToolsReply = p37;
        this.tvToolsScript = p38;
        this.tvToolsShowSafeArea = p39;
        this.viewAudioLine = p40;
        return;
    }

    public static com.yunke.home.databinding.FragmentStudioLiveBinding bind(android.view.View p44)
    {
        int v1_0 = com.yunke.home.R$id.btnBack;
        androidx.appcompat.widget.AppCompatTextView v5_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.btnSave;
            android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.btnStartLive;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.btnTimerStart;
                    androidx.appcompat.widget.AppCompatButton v8_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.displayView;
                        com.lansosdk.box.LSOLayerDisplayView v9_1 = ((com.lansosdk.box.LSOLayerDisplayView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.ivToolsClearScreen;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.ivToolsMic;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.ivToolsPlatform;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.ivToolsShowSafeArea;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.layoutLayerList;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.layoutSafeAreaLeft;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.layoutSafeAreaRight;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.layoutToolsClearScreen;
                                                        androidx.appcompat.widget.LinearLayoutCompat v17_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.layoutToolsLeft;
                                                            androidx.appcompat.widget.LinearLayoutCompat v18_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.layoutToolsLeft2;
                                                                androidx.appcompat.widget.LinearLayoutCompat v19_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.layoutToolsLeft3;
                                                                    androidx.appcompat.widget.LinearLayoutCompat v20_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.layoutToolsMic;
                                                                        androidx.appcompat.widget.LinearLayoutCompat v21_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.layoutToolsRight;
                                                                            androidx.appcompat.widget.LinearLayoutCompat v22_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.layoutToolsRight2;
                                                                                androidx.appcompat.widget.LinearLayoutCompat v23_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.layoutToolsShowSafeArea;
                                                                                    androidx.appcompat.widget.LinearLayoutCompat v24_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.rv_layer_list;
                                                                                        androidx.recyclerview.widget.RecyclerView v25_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.touchView;
                                                                                            com.yunke.home.view.LiveLayerTouchView v26_1 = ((com.yunke.home.view.LiveLayerTouchView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tvCanvasRatio;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.tvLayerListTitle;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.tv_start;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.tvToolsAudio;
                                                                                                            com.yunke.home.view.ToolButtonWithBadge v30_1 = ((com.yunke.home.view.ToolButtonWithBadge) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.home.R$id.tvToolsBackground;
                                                                                                                com.yunke.home.view.ToolButtonWithBadge v31_1 = ((com.yunke.home.view.ToolButtonWithBadge) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.home.R$id.tvToolsClearScreen;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.home.R$id.tvToolsComponent;
                                                                                                                        android.widget.TextView v33_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = com.yunke.home.R$id.tvToolsDuration;
                                                                                                                            com.yunke.home.view.ToolButtonWithBadge v34_1 = ((com.yunke.home.view.ToolButtonWithBadge) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = com.yunke.home.R$id.tvToolsMakeMoney;
                                                                                                                                com.yunke.home.view.ToolButtonWithBadge v35_1 = ((com.yunke.home.view.ToolButtonWithBadge) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = com.yunke.home.R$id.tvToolsMic;
                                                                                                                                    android.widget.TextView v36_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        v1_0 = com.yunke.home.R$id.tvToolsMusic;
                                                                                                                                        com.yunke.home.view.ToolButtonWithBadge v37_1 = ((com.yunke.home.view.ToolButtonWithBadge) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                        if (v37_1 != null) {
                                                                                                                                            v1_0 = com.yunke.home.R$id.tvToolsPlatform;
                                                                                                                                            android.widget.TextView v38_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                            if (v38_1 != null) {
                                                                                                                                                v1_0 = com.yunke.home.R$id.tvToolsRatio;
                                                                                                                                                com.yunke.home.view.ToolButtonWithBadge v39_1 = ((com.yunke.home.view.ToolButtonWithBadge) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                                if (v39_1 != null) {
                                                                                                                                                    v1_0 = com.yunke.home.R$id.tvToolsReply;
                                                                                                                                                    com.yunke.home.view.ToolButtonWithBadge v40_1 = ((com.yunke.home.view.ToolButtonWithBadge) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                                    if (v40_1 != null) {
                                                                                                                                                        v1_0 = com.yunke.home.R$id.tvToolsScript;
                                                                                                                                                        com.yunke.home.view.ToolButtonWithBadge v41_1 = ((com.yunke.home.view.ToolButtonWithBadge) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                                        if (v41_1 != null) {
                                                                                                                                                            v1_0 = com.yunke.home.R$id.tvToolsShowSafeArea;
                                                                                                                                                            android.widget.TextView v42_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                                            if (v42_1 != null) {
                                                                                                                                                                v1_0 = com.yunke.home.R$id.viewAudioLine;
                                                                                                                                                                android.view.View v43 = androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0);
                                                                                                                                                                if (v43 != null) {
                                                                                                                                                                    return new com.yunke.home.databinding.FragmentStudioLiveBinding(((androidx.constraintlayout.widget.ConstraintLayout) p44), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43);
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
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p44.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentStudioLiveBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentStudioLiveBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentStudioLiveBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentStudioLiveBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_studio_live, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentStudioLiveBinding.bind(v2_1);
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
