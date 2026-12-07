package com.yunke.home.databinding;
public final class ItemLiveTaskBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBase;
    public final com.yunke.home.view.DownloadProgress downlaodProgress;
    public final android.widget.ImageView ivType;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLiveTime;
    public final android.widget.TextView tvLiveTimeName;
    public final android.widget.TextView tvLiveTimeNameFlag;
    public final android.widget.TextView tvLiveTypeName;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvRemoteTask;
    public final android.widget.TextView tvStartTask;
    public final android.widget.TextView tvTime;
    public final android.view.View vLine;

    private ItemLiveTaskBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.home.view.DownloadProgress p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.view.View p13)
    {
        this.rootView = p1;
        this.clBase = p2;
        this.downlaodProgress = p3;
        this.ivType = p4;
        this.tvLiveTime = p5;
        this.tvLiveTimeName = p6;
        this.tvLiveTimeNameFlag = p7;
        this.tvLiveTypeName = p8;
        this.tvName = p9;
        this.tvRemoteTask = p10;
        this.tvStartTask = p11;
        this.tvTime = p12;
        this.vLine = p13;
        return;
    }

    public static com.yunke.home.databinding.ItemLiveTaskBinding bind(android.view.View p17)
    {
        int v1_0 = com.yunke.home.R$id.cl_base;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.downlaod_progress;
            com.yunke.home.view.DownloadProgress v6_1 = ((com.yunke.home.view.DownloadProgress) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.iv_type;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.tv_live_time;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.tv_live_time_name;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.tv_live_time_name_flag;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.tv_live_type_name;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.tv_name;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_remote_task;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_start_task;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_time;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.v_line;
                                                    android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0);
                                                    if (v16 != null) {
                                                        return new com.yunke.home.databinding.ItemLiveTaskBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ItemLiveTaskBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemLiveTaskBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemLiveTaskBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemLiveTaskBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_live_task, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemLiveTaskBinding.bind(v2_1);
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
