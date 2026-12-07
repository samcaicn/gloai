package com.yunke.helper.ui.databinding;
public final class ActivityPosterSquareBinding implements androidx.viewbinding.ViewBinding {
    public final com.google.android.material.appbar.AppBarLayout appbarPoster;
    public final androidx.constraintlayout.widget.ConstraintLayout clMore;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView mainBackdrop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvPosterSquare;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvMore;

    private ActivityPosterSquareBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.google.android.material.appbar.AppBarLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, androidx.recyclerview.widget.RecyclerView p6, com.yunke.view.TitlebarUI p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.appbarPoster = p2;
        this.clMore = p3;
        this.clTitle = p4;
        this.mainBackdrop = p5;
        this.rvPosterSquare = p6;
        this.titleBar = p7;
        this.tvMore = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityPosterSquareBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361916;
        com.google.android.material.appbar.AppBarLayout v4_1 = ((com.google.android.material.appbar.AppBarLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361916));
        if (v4_1 != null) {
            v0_0 = 2131362500;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362500));
            if (v5_0 != null) {
                v0_0 = 2131362703;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362703));
                if (v6_1 != null) {
                    v0_0 = 2131364065;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364065));
                    if (v7_1 != null) {
                        v0_0 = 2131364421;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364421));
                        if (v8_1 != null) {
                            v0_0 = 2131364887;
                            com.yunke.view.TitlebarUI v9_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364887));
                            if (v9_1 != null) {
                                v0_0 = 2131365572;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365572));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityPosterSquareBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityPosterSquareBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityPosterSquareBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityPosterSquareBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityPosterSquareBinding v2_1 = p2.inflate(2131558634, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityPosterSquareBinding.bind(v2_1);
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
