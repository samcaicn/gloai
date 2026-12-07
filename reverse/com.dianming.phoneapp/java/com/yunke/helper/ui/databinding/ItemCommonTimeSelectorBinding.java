package com.yunke.helper.ui.databinding;
public final class ItemCommonTimeSelectorBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTopShowTime;
    public final android.widget.LinearLayout clTotalAllBg;
    public final android.widget.FrameLayout flTimeContent;
    public final android.widget.ImageView ivCollapse;
    public final androidx.constraintlayout.widget.ConstraintLayout llBottomCollapse;
    public final androidx.constraintlayout.widget.ConstraintLayout llTopHeader;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCollapseText;
    public final android.widget.TextView tvCurrentTime;
    public final android.widget.TextView tvNext;
    public final android.widget.TextView tvPrev;
    public final android.widget.TextView tvStatisticsDeadline;

    private ItemCommonTimeSelectorBinding(android.widget.LinearLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, android.widget.FrameLayout p4, android.widget.ImageView p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.clTopShowTime = p2;
        this.clTotalAllBg = p3;
        this.flTimeContent = p4;
        this.ivCollapse = p5;
        this.llBottomCollapse = p6;
        this.llTopHeader = p7;
        this.tvCollapseText = p8;
        this.tvCurrentTime = p9;
        this.tvNext = p10;
        this.tvPrev = p11;
        this.tvStatisticsDeadline = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding bind(android.view.View p15)
    {
        int v0_0 = 2131362725;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362725));
        if (v4_1 != null) {
            v0_0 = 2131363204;
            android.widget.FrameLayout v6_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363204));
            if (v6_1 != null) {
                v0_0 = 2131363492;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363492));
                if (v7_1 != null) {
                    v0_0 = 2131363942;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363942));
                    if (v8_1 != null) {
                        v0_0 = 2131364022;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364022));
                        if (v9_1 != null) {
                            v0_0 = 2131365145;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365145));
                            if (v10_1 != null) {
                                v0_0 = 2131365258;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365258));
                                if (v11_1 != null) {
                                    v0_0 = 2131365607;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365607));
                                    if (v12_1 != null) {
                                        v0_0 = 2131365707;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365707));
                                        if (v13_1 != null) {
                                            v0_0 = 2131365943;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365943));
                                            if (v14_1 != null) {
                                                return new com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding(((android.widget.LinearLayout) p15), v4_1, ((android.widget.LinearLayout) p15), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding v2_1 = p2.inflate(2131559572, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding.bind(v2_1);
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
