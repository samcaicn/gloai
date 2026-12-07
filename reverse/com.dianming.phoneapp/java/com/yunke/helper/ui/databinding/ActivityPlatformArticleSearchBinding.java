package com.yunke.helper.ui.databinding;
public final class ActivityPlatformArticleSearchBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etSearch;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvArticleSearch;
    public final android.widget.TextView titleBar;
    public final android.widget.TextView tvCancel;

    private ActivityPlatformArticleSearchBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.etSearch = p2;
        this.rvArticleSearch = p3;
        this.titleBar = p4;
        this.tvCancel = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363104;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363104));
        if (v4_1 != null) {
            v0_0 = 2131364394;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364394));
            if (v5_0 != null) {
                v0_0 = 2131364887;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364887));
                if (v6_1 != null) {
                    v0_0 = 2131365114;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365114));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding v2_1 = p2.inflate(2131558628, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding.bind(v2_1);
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
