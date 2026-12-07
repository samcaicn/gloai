package com.yunke.helper.ui.databinding;
public final class ViewTitleBarBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivLeft;
    public final android.widget.ImageView ivRight;
    public final android.widget.RelativeLayout rlLeft;
    public final android.widget.RelativeLayout rlRightIvContainer;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvRight;
    public final android.widget.TextView tvTitle;
    public final android.widget.RelativeLayout uiRelativeLayout;

    private ViewTitleBarBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.RelativeLayout p4, android.widget.RelativeLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.RelativeLayout p8)
    {
        this.rootView = p1;
        this.ivLeft = p2;
        this.ivRight = p3;
        this.rlLeft = p4;
        this.rlRightIvContainer = p5;
        this.tvRight = p6;
        this.tvTitle = p7;
        this.uiRelativeLayout = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTitleBarBinding bind(android.view.View p11)
    {
        int v0_0 = 2131363612;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363612));
        if (v4_1 != null) {
            v0_0 = 2131363727;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363727));
            if (v5_0 != null) {
                v0_0 = 2131364360;
                android.widget.RelativeLayout v6_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364360));
                if (v6_1 != null) {
                    v0_0 = 2131364369;
                    android.widget.RelativeLayout v7_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364369));
                    if (v7_1 != null) {
                        v0_0 = 2131365801;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365801));
                        if (v8_1 != null) {
                            v0_0 = 2131366050;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ViewTitleBarBinding(((android.widget.RelativeLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, ((android.widget.RelativeLayout) p11));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewTitleBarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewTitleBarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewTitleBarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewTitleBarBinding v2_1 = p2.inflate(2131560488, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewTitleBarBinding.bind(v2_1);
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
