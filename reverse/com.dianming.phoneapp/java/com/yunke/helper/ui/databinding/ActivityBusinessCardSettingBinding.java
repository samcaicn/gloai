package com.yunke.helper.ui.databinding;
public final class ActivityBusinessCardSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAdd;
    public final androidx.constraintlayout.widget.ConstraintLayout clNotVipAdd;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvBusinessCards;
    public final androidx.core.widget.NestedScrollView scrollView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddCount;
    public final android.widget.TextView tvAddEndNumber;
    public final android.widget.TextView tvAddLeft;
    public final android.widget.TextView tvSave;

    private ActivityBusinessCardSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.recyclerview.widget.RecyclerView p4, androidx.core.widget.NestedScrollView p5, com.hjq.bar.TitleBar p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.clAdd = p2;
        this.clNotVipAdd = p3;
        this.rvBusinessCards = p4;
        this.scrollView = p5;
        this.titleBar = p6;
        this.tvAddCount = p7;
        this.tvAddEndNumber = p8;
        this.tvAddLeft = p9;
        this.tvSave = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362203;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362203));
        if (v4_1 != null) {
            v0_0 = 2131362520;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362520));
            if (v5_0 != null) {
                v0_0 = 2131364396;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364396));
                if (v6_1 != null) {
                    v0_0 = 2131364510;
                    androidx.core.widget.NestedScrollView v7_1 = ((androidx.core.widget.NestedScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364510));
                    if (v7_1 != null) {
                        v0_0 = 2131364887;
                        com.hjq.bar.TitleBar v8_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364887));
                        if (v8_1 != null) {
                            v0_0 = 2131364972;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364972));
                            if (v9_1 != null) {
                                v0_0 = 2131364974;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364974));
                                if (v10_1 != null) {
                                    v0_0 = 2131364986;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364986));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365816;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365816));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding v2_1 = p2.inflate(2131558523, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityBusinessCardSettingBinding.bind(v2_1);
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
