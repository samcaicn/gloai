package com.yunke.helper.ui.databinding;
public final class FragmentHomeTaskBinding implements androidx.viewbinding.ViewBinding {
    public final com.haibin.calendarview.CalendarLayout calendarLayout;
    public final com.haibin.calendarview.CalendarView calendarView;
    public final androidx.constraintlayout.widget.ConstraintLayout clCount;
    public final androidx.constraintlayout.widget.ConstraintLayout clLeftTask;
    public final androidx.constraintlayout.widget.ConstraintLayout clRightTask;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivAdd;
    public final com.yunke.common.widget.CircleImageView ivHead;
    public final android.widget.ImageView ivSwitch;
    public final android.widget.RelativeLayout rl;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.RelativeLayout rvCan;
    public final androidx.recyclerview.widget.RecyclerView rvTask;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout srlTask;
    public final com.yunke.view.YunkeNumberTextView tvAccumulateCount;
    public final android.widget.TextView tvAccumulateText;
    public final com.yunke.view.YunkeNumberTextView tvCurrentCount;
    public final android.widget.TextView tvCurrentText;
    public final android.widget.TextView tvData;
    public final android.widget.TextView tvTitle;
    public final android.view.View viewCountLine;

    private FragmentHomeTaskBinding(android.widget.RelativeLayout p1, com.haibin.calendarview.CalendarLayout p2, com.haibin.calendarview.CalendarView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.ImageView p8, com.yunke.common.widget.CircleImageView p9, android.widget.ImageView p10, android.widget.RelativeLayout p11, android.widget.RelativeLayout p12, androidx.recyclerview.widget.RecyclerView p13, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p14, com.yunke.view.YunkeNumberTextView p15, android.widget.TextView p16, com.yunke.view.YunkeNumberTextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.view.View p21)
    {
        this.rootView = p1;
        this.calendarLayout = p2;
        this.calendarView = p3;
        this.clCount = p4;
        this.clLeftTask = p5;
        this.clRightTask = p6;
        this.clTitle = p7;
        this.ivAdd = p8;
        this.ivHead = p9;
        this.ivSwitch = p10;
        this.rl = p11;
        this.rvCan = p12;
        this.rvTask = p13;
        this.srlTask = p14;
        this.tvAccumulateCount = p15;
        this.tvAccumulateText = p16;
        this.tvCurrentCount = p17;
        this.tvCurrentText = p18;
        this.tvData = p19;
        this.tvTitle = p20;
        this.viewCountLine = p21;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentHomeTaskBinding bind(android.view.View p25)
    {
        int v1_0 = 2131362031;
        com.haibin.calendarview.CalendarLayout v5_1 = ((com.haibin.calendarview.CalendarLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131362031));
        if (v5_1 != null) {
            v1_0 = 2131362032;
            com.haibin.calendarview.CalendarView v6_1 = ((com.haibin.calendarview.CalendarView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131362032));
            if (v6_1 != null) {
                v1_0 = 2131362331;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131362331));
                if (v7_1 != null) {
                    v1_0 = 2131362462;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131362462));
                    if (v8_1 != null) {
                        v1_0 = 2131362596;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131362596));
                        if (v9_1 != null) {
                            v1_0 = 2131362703;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131362703));
                            if (v10_1 != null) {
                                v1_0 = 2131363422;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131363422));
                                if (v11_1 != null) {
                                    v1_0 = 2131363571;
                                    com.yunke.common.widget.CircleImageView v12_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131363571));
                                    if (v12_1 != null) {
                                        v1_0 = 2131363773;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131363773));
                                        if (v13_1 != null) {
                                            v1_0 = 2131364347;
                                            android.widget.RelativeLayout v14_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131364347));
                                            if (v14_1 != null) {
                                                v1_0 = 2131364397;
                                                android.widget.RelativeLayout v15_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131364397));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131364432;
                                                    androidx.recyclerview.widget.RecyclerView v16_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131364432));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131364705;
                                                        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v17_1 = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131364705));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131364964;
                                                            com.yunke.view.YunkeNumberTextView v18_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131364964));
                                                            if (v18_1 != null) {
                                                                v1_0 = 2131364965;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131364965));
                                                                if (v19_1 != null) {
                                                                    v1_0 = 2131365255;
                                                                    com.yunke.view.YunkeNumberTextView v20_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131365255));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = 2131365257;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131365257));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = 2131365266;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131365266));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = 2131366050;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131366050));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = 2131366308;
                                                                                    android.view.View v24 = androidx.viewbinding.ViewBindings.findChildViewById(p25, 2131366308);
                                                                                    if (v24 != null) {
                                                                                        return new com.yunke.helper.ui.databinding.FragmentHomeTaskBinding(((android.widget.RelativeLayout) p25), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p25.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentHomeTaskBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentHomeTaskBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentHomeTaskBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentHomeTaskBinding v2_1 = p2.inflate(2131559196, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentHomeTaskBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
