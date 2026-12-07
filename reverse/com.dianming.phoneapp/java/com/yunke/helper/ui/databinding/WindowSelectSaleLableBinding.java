package com.yunke.helper.ui.databinding;
public final class WindowSelectSaleLableBinding implements androidx.viewbinding.ViewBinding {
    public final com.liuguangqiang.swipeback.SwipeBackLayout container;
    public final android.widget.FrameLayout flContainer;
    public final android.widget.LinearLayout llAllContainer;
    public final android.widget.RelativeLayout rlOverlay;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.ScrollView sv;

    private WindowSelectSaleLableBinding(android.widget.RelativeLayout p1, com.liuguangqiang.swipeback.SwipeBackLayout p2, android.widget.FrameLayout p3, android.widget.LinearLayout p4, android.widget.RelativeLayout p5, android.widget.ScrollView p6)
    {
        this.rootView = p1;
        this.container = p2;
        this.flContainer = p3;
        this.llAllContainer = p4;
        this.rlOverlay = p5;
        this.sv = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowSelectSaleLableBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362831;
        com.liuguangqiang.swipeback.SwipeBackLayout v4_1 = ((com.liuguangqiang.swipeback.SwipeBackLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362831));
        if (v4_1 != null) {
            v0_0 = 2131363202;
            android.widget.FrameLayout v5_0 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363202));
            if (v5_0 != null) {
                v0_0 = 2131363933;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363933));
                if (v6_1 != null) {
                    v0_0 = 2131364363;
                    android.widget.RelativeLayout v7_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364363));
                    if (v7_1 != null) {
                        v0_0 = 2131364731;
                        android.widget.ScrollView v8_1 = ((android.widget.ScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364731));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.WindowSelectSaleLableBinding(((android.widget.RelativeLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowSelectSaleLableBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowSelectSaleLableBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowSelectSaleLableBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowSelectSaleLableBinding v2_1 = p2.inflate(2131560552, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowSelectSaleLableBinding.bind(v2_1);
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
