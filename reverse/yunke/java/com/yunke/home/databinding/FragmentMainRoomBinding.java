package com.yunke.home.databinding;
public final class FragmentMainRoomBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final com.yunke.home.view.DownloadProgress downloadProgress;
    public final com.android.lib.base.widget.CircleImageView ivCover;
    public final com.android.lib.base.widget.CircleImageView ivCoverMask;
    public final android.widget.ImageView ivPreArrow;
    public final androidx.appcompat.widget.AppCompatImageView ivTask;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutLivingTask;
    public final com.lihang.ShadowLayout layoutPreLiveTask;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ImageView tvDesc;
    public final androidx.appcompat.widget.AppCompatTextView tvHourPoint;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveCorner;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveStop;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveTime;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvMinutePoint;
    public final androidx.appcompat.widget.AppCompatTextView tvPreLiveHour;
    public final androidx.appcompat.widget.AppCompatTextView tvPreLiveMinute;
    public final androidx.appcompat.widget.AppCompatTextView tvPreLiveSecond;
    public final androidx.appcompat.widget.AppCompatTextView tvPreLiveTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvPreLiveTitleDesc;
    public final android.widget.TextView tvTitleText;
    public final android.widget.TextView tvTitleTextHint;

    private FragmentMainRoomBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p3, com.android.lib.base.widget.SimpleMultiStateView p4, com.yunke.home.view.DownloadProgress p5, com.android.lib.base.widget.CircleImageView p6, com.android.lib.base.widget.CircleImageView p7, android.widget.ImageView p8, androidx.appcompat.widget.AppCompatImageView p9, androidx.constraintlayout.widget.ConstraintLayout p10, com.lihang.ShadowLayout p11, android.widget.ImageView p12, androidx.appcompat.widget.AppCompatTextView p13, androidx.appcompat.widget.AppCompatTextView p14, androidx.appcompat.widget.AppCompatTextView p15, androidx.appcompat.widget.AppCompatTextView p16, androidx.appcompat.widget.AppCompatTextView p17, androidx.appcompat.widget.AppCompatTextView p18, androidx.appcompat.widget.AppCompatTextView p19, androidx.appcompat.widget.AppCompatTextView p20, androidx.appcompat.widget.AppCompatTextView p21, androidx.appcompat.widget.AppCompatTextView p22, androidx.appcompat.widget.AppCompatTextView p23, android.widget.TextView p24, android.widget.TextView p25)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.baseRefreshLayout = p3;
        this.baseStateLayout = p4;
        this.downloadProgress = p5;
        this.ivCover = p6;
        this.ivCoverMask = p7;
        this.ivPreArrow = p8;
        this.ivTask = p9;
        this.layoutLivingTask = p10;
        this.layoutPreLiveTask = p11;
        this.tvDesc = p12;
        this.tvHourPoint = p13;
        this.tvLiveCorner = p14;
        this.tvLiveStop = p15;
        this.tvLiveTime = p16;
        this.tvLiveTitle = p17;
        this.tvMinutePoint = p18;
        this.tvPreLiveHour = p19;
        this.tvPreLiveMinute = p20;
        this.tvPreLiveSecond = p21;
        this.tvPreLiveTitle = p22;
        this.tvPreLiveTitleDesc = p23;
        this.tvTitleText = p24;
        this.tvTitleTextHint = p25;
        return;
    }

    public static com.yunke.home.databinding.FragmentMainRoomBinding bind(android.view.View p29)
    {
        int v1_0 = com.yunke.home.R$id.base_list_layout;
        androidx.recyclerview.widget.RecyclerView v5_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.base_refresh_layout;
            com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v6_1 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.base_state_layout;
                com.android.lib.base.widget.SimpleMultiStateView v7_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.download_progress;
                    com.yunke.home.view.DownloadProgress v8_1 = ((com.yunke.home.view.DownloadProgress) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.ivCover;
                        com.android.lib.base.widget.CircleImageView v9_1 = ((com.android.lib.base.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.ivCoverMask;
                            com.android.lib.base.widget.CircleImageView v10_1 = ((com.android.lib.base.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.iv_pre_arrow;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.ivTask;
                                    androidx.appcompat.widget.AppCompatImageView v12_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.layoutLivingTask;
                                        androidx.constraintlayout.widget.ConstraintLayout v13_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.layoutPreLiveTask;
                                            com.lihang.ShadowLayout v14_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvDesc;
                                                android.widget.ImageView v15_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvHourPoint;
                                                    androidx.appcompat.widget.AppCompatTextView v16_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvLiveCorner;
                                                        androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvLiveStop;
                                                            androidx.appcompat.widget.AppCompatTextView v18_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvLiveTime;
                                                                androidx.appcompat.widget.AppCompatTextView v19_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvLiveTitle;
                                                                    androidx.appcompat.widget.AppCompatTextView v20_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvMinutePoint;
                                                                        androidx.appcompat.widget.AppCompatTextView v21_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tvPreLiveHour;
                                                                            androidx.appcompat.widget.AppCompatTextView v22_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tvPreLiveMinute;
                                                                                androidx.appcompat.widget.AppCompatTextView v23_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tvPreLiveSecond;
                                                                                    androidx.appcompat.widget.AppCompatTextView v24_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tvPreLiveTitle;
                                                                                        androidx.appcompat.widget.AppCompatTextView v25_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tvPreLiveTitleDesc;
                                                                                            androidx.appcompat.widget.AppCompatTextView v26_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tv_title_text;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.tv_title_text_hint;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p29, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        return new com.yunke.home.databinding.FragmentMainRoomBinding(((androidx.constraintlayout.widget.ConstraintLayout) p29), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p29.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentMainRoomBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentMainRoomBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentMainRoomBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentMainRoomBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_main_room, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentMainRoomBinding.bind(v2_1);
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
