package com.yunke.helper.ui.databinding;
public final class ActivityTaskDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final com.google.android.material.appbar.AppBarLayout appBarLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout clTaskStart;
    public final android.widget.ImageView ivTaskStatus;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTaskDetails;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvTaskStart;
    public final android.widget.TextView tvTaskStatus;

    private ActivityTaskDetailsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.google.android.material.appbar.AppBarLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, androidx.recyclerview.widget.RecyclerView p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.appBarLayout = p2;
        this.clTaskStart = p3;
        this.ivTaskStatus = p4;
        this.rvTaskDetails = p5;
        this.titlebar = p6;
        this.tvTaskStart = p7;
        this.tvTaskStatus = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361914;
        com.google.android.material.appbar.AppBarLayout v4_1 = ((com.google.android.material.appbar.AppBarLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361914));
        if (v4_1 != null) {
            v0_0 = 2131362674;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362674));
            if (v5_0 != null) {
                v0_0 = 2131363787;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363787));
                if (v6_1 != null) {
                    v0_0 = 2131364433;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364433));
                    if (v7_1 != null) {
                        v0_0 = 2131364893;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364893));
                        if (v8_1 != null) {
                            v0_0 = 2131365984;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365984));
                            if (v9_1 != null) {
                                v0_0 = 2131365985;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365985));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding v2_1 = p2.inflate(2131558671, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding.bind(v2_1);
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
