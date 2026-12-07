package com.yunke.lib_common.databinding;
public final class PagerNavigatorLayoutNoScrollBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout indicatorContainer;
    private final android.widget.FrameLayout rootView;
    public final android.widget.LinearLayout titleContainer;

    private PagerNavigatorLayoutNoScrollBinding(android.widget.FrameLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3)
    {
        this.rootView = p1;
        this.indicatorContainer = p2;
        this.titleContainer = p3;
        return;
    }

    public static com.yunke.lib_common.databinding.PagerNavigatorLayoutNoScrollBinding bind(android.view.View p3)
    {
        com.yunke.lib_common.databinding.PagerNavigatorLayoutNoScrollBinding v0_0 = com.yunke.lib_common.R$id.indicator_container;
        android.widget.LinearLayout v1_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = com.yunke.lib_common.R$id.title_container;
            android.widget.LinearLayout v2_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.lib_common.databinding.PagerNavigatorLayoutNoScrollBinding(((android.widget.FrameLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.lib_common.databinding.PagerNavigatorLayoutNoScrollBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.lib_common.databinding.PagerNavigatorLayoutNoScrollBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.lib_common.databinding.PagerNavigatorLayoutNoScrollBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.lib_common.databinding.PagerNavigatorLayoutNoScrollBinding v2_1 = p2.inflate(com.yunke.lib_common.R$layout.pager_navigator_layout_no_scroll, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.lib_common.databinding.PagerNavigatorLayoutNoScrollBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
