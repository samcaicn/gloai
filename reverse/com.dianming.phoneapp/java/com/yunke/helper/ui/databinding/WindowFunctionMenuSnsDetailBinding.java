package com.yunke.helper.ui.databinding;
public final class WindowFunctionMenuSnsDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llAutoComment;
    public final android.widget.LinearLayout llAutoPraise;
    public final android.widget.LinearLayout llDetail;
    public final android.widget.RelativeLayout rlContainer;
    private final android.widget.RelativeLayout rootView;

    private WindowFunctionMenuSnsDetailBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, android.widget.RelativeLayout p5)
    {
        this.rootView = p1;
        this.llAutoComment = p2;
        this.llAutoPraise = p3;
        this.llDetail = p4;
        this.rlContainer = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuSnsDetailBinding bind(android.view.View p8)
    {
        int v0_0 = 2131363935;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363935));
        if (v4_1 != null) {
            v0_0 = 2131363937;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363937));
            if (v5_0 != null) {
                v0_0 = 2131363959;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363959));
                if (v6_1 != null) {
                    v0_0 = 2131364356;
                    android.widget.RelativeLayout v7_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364356));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.WindowFunctionMenuSnsDetailBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuSnsDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowFunctionMenuSnsDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowFunctionMenuSnsDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowFunctionMenuSnsDetailBinding v2_1 = p2.inflate(2131560535, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowFunctionMenuSnsDetailBinding.bind(v2_1);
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
