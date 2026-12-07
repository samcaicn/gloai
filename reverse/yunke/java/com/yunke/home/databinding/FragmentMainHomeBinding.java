package com.yunke.home.databinding;
public final class FragmentMainHomeBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.home.view.DownloadProgress downloadProgress;
    public final com.android.lib.base.widget.CircleImageView ivCover;
    public final com.android.lib.base.widget.CircleImageView ivCoverMask;
    public final android.widget.ImageView ivPreArrow;
    public final androidx.appcompat.widget.AppCompatImageView ivTask;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutLivingTask;
    public final com.lihang.ShadowLayout layoutPreLiveTask;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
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

    private FragmentMainHomeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.home.view.DownloadProgress p2, com.android.lib.base.widget.CircleImageView p3, com.android.lib.base.widget.CircleImageView p4, android.widget.ImageView p5, androidx.appcompat.widget.AppCompatImageView p6, androidx.constraintlayout.widget.ConstraintLayout p7, com.lihang.ShadowLayout p8, androidx.recyclerview.widget.RecyclerView p9, android.widget.ImageView p10, androidx.appcompat.widget.AppCompatTextView p11, androidx.appcompat.widget.AppCompatTextView p12, androidx.appcompat.widget.AppCompatTextView p13, androidx.appcompat.widget.AppCompatTextView p14, androidx.appcompat.widget.AppCompatTextView p15, androidx.appcompat.widget.AppCompatTextView p16, androidx.appcompat.widget.AppCompatTextView p17, androidx.appcompat.widget.AppCompatTextView p18, androidx.appcompat.widget.AppCompatTextView p19, androidx.appcompat.widget.AppCompatTextView p20, androidx.appcompat.widget.AppCompatTextView p21, android.widget.TextView p22, android.widget.TextView p23)
    {
        this.rootView = p1;
        this.downloadProgress = p2;
        this.ivCover = p3;
        this.ivCoverMask = p4;
        this.ivPreArrow = p5;
        this.ivTask = p6;
        this.layoutLivingTask = p7;
        this.layoutPreLiveTask = p8;
        this.rv = p9;
        this.tvDesc = p10;
        this.tvHourPoint = p11;
        this.tvLiveCorner = p12;
        this.tvLiveStop = p13;
        this.tvLiveTime = p14;
        this.tvLiveTitle = p15;
        this.tvMinutePoint = p16;
        this.tvPreLiveHour = p17;
        this.tvPreLiveMinute = p18;
        this.tvPreLiveSecond = p19;
        this.tvPreLiveTitle = p20;
        this.tvPreLiveTitleDesc = p21;
        this.tvTitleText = p22;
        this.tvTitleTextHint = p23;
        return;
    }

    public static com.yunke.home.databinding.FragmentMainHomeBinding bind(android.view.View p27)
    {
        int v1_0 = com.yunke.home.R$id.download_progress;
        com.yunke.home.view.DownloadProgress v5_1 = ((com.yunke.home.view.DownloadProgress) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.ivCover;
            com.android.lib.base.widget.CircleImageView v6_1 = ((com.android.lib.base.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.ivCoverMask;
                com.android.lib.base.widget.CircleImageView v7_1 = ((com.android.lib.base.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.iv_pre_arrow;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.ivTask;
                        androidx.appcompat.widget.AppCompatImageView v9_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.layoutLivingTask;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.layoutPreLiveTask;
                                com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.rv;
                                    androidx.recyclerview.widget.RecyclerView v12_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tvDesc;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tvHourPoint;
                                            androidx.appcompat.widget.AppCompatTextView v14_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvLiveCorner;
                                                androidx.appcompat.widget.AppCompatTextView v15_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvLiveStop;
                                                    androidx.appcompat.widget.AppCompatTextView v16_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvLiveTime;
                                                        androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvLiveTitle;
                                                            androidx.appcompat.widget.AppCompatTextView v18_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvMinutePoint;
                                                                androidx.appcompat.widget.AppCompatTextView v19_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvPreLiveHour;
                                                                    androidx.appcompat.widget.AppCompatTextView v20_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvPreLiveMinute;
                                                                        androidx.appcompat.widget.AppCompatTextView v21_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tvPreLiveSecond;
                                                                            androidx.appcompat.widget.AppCompatTextView v22_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tvPreLiveTitle;
                                                                                androidx.appcompat.widget.AppCompatTextView v23_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tvPreLiveTitleDesc;
                                                                                    androidx.appcompat.widget.AppCompatTextView v24_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tv_title_text;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tv_title_text_hint;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                return new com.yunke.home.databinding.FragmentMainHomeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p27), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p27.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentMainHomeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentMainHomeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentMainHomeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentMainHomeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_main_home, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentMainHomeBinding.bind(v2_1);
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
