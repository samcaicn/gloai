package com.yunke.helper.ui.databinding;
public final class WindowTaskOpenActivityBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView ivTaskStatus;
    private final android.widget.RelativeLayout rootView;

    private WindowTaskOpenActivityBinding(android.widget.RelativeLayout p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.ivTaskStatus = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowTaskOpenActivityBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131363787));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131363787)));
        } else {
            return new com.yunke.helper.ui.databinding.WindowTaskOpenActivityBinding(((android.widget.RelativeLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.WindowTaskOpenActivityBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowTaskOpenActivityBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowTaskOpenActivityBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowTaskOpenActivityBinding v2_1 = p2.inflate(2131560559, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowTaskOpenActivityBinding.bind(v2_1);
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
