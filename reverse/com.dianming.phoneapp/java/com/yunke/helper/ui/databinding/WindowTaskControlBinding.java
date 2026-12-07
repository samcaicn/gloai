package com.yunke.helper.ui.databinding;
public final class WindowTaskControlBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivTaskStatus;
    private final android.widget.RelativeLayout rootView;

    private WindowTaskControlBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2)
    {
        this.rootView = p1;
        this.ivTaskStatus = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowTaskControlBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131363787));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131363787)));
        } else {
            return new com.yunke.helper.ui.databinding.WindowTaskControlBinding(((android.widget.RelativeLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.WindowTaskControlBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowTaskControlBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowTaskControlBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowTaskControlBinding v2_1 = p2.inflate(2131560556, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowTaskControlBinding.bind(v2_1);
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
