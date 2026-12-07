package com.yunke.module_call.databinding;
public final class WindowAiTaskBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout callingLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageButton ibClose;
    public final android.widget.ImageView ivCalling;
    public final android.widget.ImageView ivNull;
    public final android.widget.ImageView ivTaskStatus;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.LinearLayout statisticsLayout;
    public final android.widget.FrameLayout taskLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout taskNullView;
    public final androidx.constraintlayout.widget.ConstraintLayout taskView;
    public final android.widget.TextView tvCallNum;
    public final android.widget.TextView tvCallNumLa;
    public final android.widget.TextView tvCalling;
    public final android.widget.TextView tvCallingDetail;
    public final android.widget.TextView tvOpen;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvScriptName;
    public final android.widget.TextView tvTaskDetail;
    public final android.widget.TextView tvTaskName;
    public final android.widget.TextView tvTaskNew;
    public final android.widget.TextView tvTaskNum;
    public final android.widget.TextView tvTaskNumLa;
    public final android.widget.TextView tvTitle;

    private WindowAiTaskBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageButton p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, androidx.recyclerview.widget.RecyclerView p8, androidx.constraintlayout.widget.ConstraintLayout p9, android.widget.LinearLayout p10, android.widget.FrameLayout p11, androidx.constraintlayout.widget.ConstraintLayout p12, androidx.constraintlayout.widget.ConstraintLayout p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26)
    {
        this.rootView_ = p1;
        this.callingLayout = p2;
        this.contentLayout = p3;
        this.ibClose = p4;
        this.ivCalling = p5;
        this.ivNull = p6;
        this.ivTaskStatus = p7;
        this.recyclerView = p8;
        this.rootView = p9;
        this.statisticsLayout = p10;
        this.taskLayout = p11;
        this.taskNullView = p12;
        this.taskView = p13;
        this.tvCallNum = p14;
        this.tvCallNumLa = p15;
        this.tvCalling = p16;
        this.tvCallingDetail = p17;
        this.tvOpen = p18;
        this.tvRemark = p19;
        this.tvScriptName = p20;
        this.tvTaskDetail = p21;
        this.tvTaskName = p22;
        this.tvTaskNew = p23;
        this.tvTaskNum = p24;
        this.tvTaskNumLa = p25;
        this.tvTitle = p26;
        return;
    }

    public static com.yunke.module_call.databinding.WindowAiTaskBinding bind(android.view.View p30)
    {
        int v1_0 = com.yunke.module_call.R$id.callingLayout;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p30));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.contentLayout;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p30));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.ibClose;
                android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v1_0, p30));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_call.R$id.ivCalling;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) ww4.a(v1_0, p30));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.ivNull;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) ww4.a(v1_0, p30));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.ivTaskStatus;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) ww4.a(v1_0, p30));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.recyclerView;
                                androidx.recyclerview.widget.RecyclerView v11_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p30));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_call.R$id.statisticsLayout;
                                    android.widget.LinearLayout v13_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p30));
                                    if (v13_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.taskLayout;
                                        android.widget.FrameLayout v14_1 = ((android.widget.FrameLayout) ww4.a(v1_0, p30));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.taskNullView;
                                            androidx.constraintlayout.widget.ConstraintLayout v15_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p30));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.taskView;
                                                androidx.constraintlayout.widget.ConstraintLayout v16_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p30));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.tvCallNum;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.module_call.R$id.tvCallNumLa;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.module_call.R$id.tvCalling;
                                                            android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.module_call.R$id.tvCallingDetail;
                                                                android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                if (v20_1 != null) {
                                                                    v1_0 = com.yunke.module_call.R$id.tvOpen;
                                                                    android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                    if (v21_1 != null) {
                                                                        v1_0 = com.yunke.module_call.R$id.tvRemark;
                                                                        android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                        if (v22_1 != null) {
                                                                            v1_0 = com.yunke.module_call.R$id.tvScriptName;
                                                                            android.widget.TextView v23_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                            if (v23_1 != null) {
                                                                                v1_0 = com.yunke.module_call.R$id.tvTaskDetail;
                                                                                android.widget.TextView v24_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                                if (v24_1 != null) {
                                                                                    v1_0 = com.yunke.module_call.R$id.tvTaskName;
                                                                                    android.widget.TextView v25_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                                    if (v25_1 != null) {
                                                                                        v1_0 = com.yunke.module_call.R$id.tvTaskNew;
                                                                                        android.widget.TextView v26_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                                        if (v26_1 != null) {
                                                                                            v1_0 = com.yunke.module_call.R$id.tvTaskNum;
                                                                                            android.widget.TextView v27_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                                            if (v27_1 != null) {
                                                                                                v1_0 = com.yunke.module_call.R$id.tvTaskNumLa;
                                                                                                android.widget.TextView v28_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                                                if (v28_1 != null) {
                                                                                                    v1_0 = com.yunke.module_call.R$id.tvTitle;
                                                                                                    android.widget.TextView v29_1 = ((android.widget.TextView) ww4.a(v1_0, p30));
                                                                                                    if (v29_1 != null) {
                                                                                                        return new com.yunke.module_call.databinding.WindowAiTaskBinding(((androidx.constraintlayout.widget.ConstraintLayout) p30), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, ((androidx.constraintlayout.widget.ConstraintLayout) p30), v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1);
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
        mv4.b("Missing required view with ID: ".concat(p30.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.WindowAiTaskBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowAiTaskBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowAiTaskBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowAiTaskBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_ai_task, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowAiTaskBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
