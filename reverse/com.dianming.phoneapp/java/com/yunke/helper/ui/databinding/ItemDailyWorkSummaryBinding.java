package com.yunke.helper.ui.databinding;
public final class ItemDailyWorkSummaryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clLeftAll;
    public final androidx.constraintlayout.widget.ConstraintLayout clTopAllView;
    public final android.widget.ImageView ivDot;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slDailyContent;
    public final android.widget.TextView tvPrivateMsgDetail;
    public final android.widget.TextView tvPrivateMsgTotal;
    public final android.widget.TextView tvTaskDetail;
    public final android.widget.TextView tvTaskTotal;

    private ItemDailyWorkSummaryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, com.lihang.ShadowLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clLeftAll = p2;
        this.clTopAllView = p3;
        this.ivDot = p4;
        this.slDailyContent = p5;
        this.tvPrivateMsgDetail = p6;
        this.tvPrivateMsgTotal = p7;
        this.tvTaskDetail = p8;
        this.tvTaskTotal = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemDailyWorkSummaryBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362461;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362461));
        if (v4_1 != null) {
            v0_0 = 2131362718;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362718));
            if (v5_0 != null) {
                v0_0 = 2131363537;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363537));
                if (v6_1 != null) {
                    v0_0 = 2131364592;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364592));
                    if (v7_1 != null) {
                        v0_0 = 2131364937;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364937));
                        if (v8_1 != null) {
                            v0_0 = 2131364938;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364938));
                            if (v9_1 != null) {
                                v0_0 = 2131364941;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364941));
                                if (v10_1 != null) {
                                    v0_0 = 2131364942;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364942));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ItemDailyWorkSummaryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemDailyWorkSummaryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemDailyWorkSummaryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemDailyWorkSummaryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemDailyWorkSummaryBinding v2_1 = p2.inflate(2131559580, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemDailyWorkSummaryBinding.bind(v2_1);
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
