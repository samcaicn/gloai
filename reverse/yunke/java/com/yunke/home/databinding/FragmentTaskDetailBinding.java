package com.yunke.home.databinding;
public final class FragmentTaskDetailBinding implements androidx.viewbinding.ViewBinding {
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final androidx.cardview.widget.CardView cardBasicInfo;
    public final androidx.cardview.widget.CardView cardConfigInfo;
    public final androidx.cardview.widget.CardView cardMaterialInfo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvAudio;
    public final androidx.recyclerview.widget.RecyclerView rvBackVideo;
    public final androidx.recyclerview.widget.RecyclerView rvFrontVideo;
    public final androidx.recyclerview.widget.RecyclerView rvMusicAudio;
    public final androidx.core.widget.NestedScrollView scrollView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvBasicTitle;
    public final android.widget.TextView tvConfigTitle;
    public final android.widget.TextView tvDuration;
    public final android.widget.TextView tvDurationLabel;
    public final android.widget.TextView tvEndTime;
    public final android.widget.TextView tvEndTimeLabel;
    public final android.widget.TextView tvLiveRadio;
    public final android.widget.TextView tvLiveRadioLabel;
    public final android.widget.TextView tvMaterialTitle;
    public final android.widget.TextView tvPlatform;
    public final android.widget.TextView tvPlatformLabel;
    public final android.widget.TextView tvStartTime;
    public final android.widget.TextView tvStartTimeLabel;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvStatusLabel;
    public final android.widget.TextView tvTaskName;
    public final android.widget.TextView tvTaskNameLabel;
    public final android.widget.TextView tvTaskType;
    public final android.widget.TextView tvTaskTypeLabel;

    private FragmentTaskDetailBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.android.lib.base.widget.SimpleMultiStateView p2, androidx.cardview.widget.CardView p3, androidx.cardview.widget.CardView p4, androidx.cardview.widget.CardView p5, androidx.recyclerview.widget.RecyclerView p6, androidx.recyclerview.widget.RecyclerView p7, androidx.recyclerview.widget.RecyclerView p8, androidx.recyclerview.widget.RecyclerView p9, androidx.core.widget.NestedScrollView p10, com.hjq.bar.TitleBar p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.widget.TextView p29, android.widget.TextView p30)
    {
        this.rootView = p1;
        this.baseStateLayout = p2;
        this.cardBasicInfo = p3;
        this.cardConfigInfo = p4;
        this.cardMaterialInfo = p5;
        this.rvAudio = p6;
        this.rvBackVideo = p7;
        this.rvFrontVideo = p8;
        this.rvMusicAudio = p9;
        this.scrollView = p10;
        this.titleBar = p11;
        this.tvBasicTitle = p12;
        this.tvConfigTitle = p13;
        this.tvDuration = p14;
        this.tvDurationLabel = p15;
        this.tvEndTime = p16;
        this.tvEndTimeLabel = p17;
        this.tvLiveRadio = p18;
        this.tvLiveRadioLabel = p19;
        this.tvMaterialTitle = p20;
        this.tvPlatform = p21;
        this.tvPlatformLabel = p22;
        this.tvStartTime = p23;
        this.tvStartTimeLabel = p24;
        this.tvStatus = p25;
        this.tvStatusLabel = p26;
        this.tvTaskName = p27;
        this.tvTaskNameLabel = p28;
        this.tvTaskType = p29;
        this.tvTaskTypeLabel = p30;
        return;
    }

    public static com.yunke.home.databinding.FragmentTaskDetailBinding bind(android.view.View p34)
    {
        int v1_0 = com.yunke.home.R$id.base_state_layout;
        com.android.lib.base.widget.SimpleMultiStateView v5_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cardBasicInfo;
            androidx.cardview.widget.CardView v6_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cardConfigInfo;
                androidx.cardview.widget.CardView v7_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.cardMaterialInfo;
                    androidx.cardview.widget.CardView v8_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.rvAudio;
                        androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.rvBackVideo;
                            androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.rvFrontVideo;
                                androidx.recyclerview.widget.RecyclerView v11_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.rvMusicAudio;
                                    androidx.recyclerview.widget.RecyclerView v12_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.scrollView;
                                        androidx.core.widget.NestedScrollView v13_1 = ((androidx.core.widget.NestedScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.titleBar;
                                            com.hjq.bar.TitleBar v14_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvBasicTitle;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvConfigTitle;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvDuration;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvDurationLabel;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvEndTime;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvEndTimeLabel;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvLiveRadio;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tvLiveRadioLabel;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tvMaterialTitle;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tvPlatform;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tvPlatformLabel;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tvStartTime;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tvStartTimeLabel;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.tvStatus;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.tvStatusLabel;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.tvTaskName;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.home.R$id.tvTaskNameLabel;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.home.R$id.tvTaskType;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.home.R$id.tvTaskTypeLabel;
                                                                                                                        android.widget.TextView v33_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            return new com.yunke.home.databinding.FragmentTaskDetailBinding(((androidx.constraintlayout.widget.ConstraintLayout) p34), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p34.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentTaskDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentTaskDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentTaskDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentTaskDetailBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_task_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentTaskDetailBinding.bind(v2_1);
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
