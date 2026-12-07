package com.yunke.lib_common.databinding;
public final class PagerNavigatorLayoutBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout indicatorContainer;
    private final android.widget.HorizontalScrollView rootView;
    public final android.widget.HorizontalScrollView scrollView;
    public final android.widget.LinearLayout titleContainer;

    private PagerNavigatorLayoutBinding(android.widget.HorizontalScrollView p1, android.widget.LinearLayout p2, android.widget.HorizontalScrollView p3, android.widget.LinearLayout p4)
    {
        this.rootView = p1;
        this.indicatorContainer = p2;
        this.scrollView = p3;
        this.titleContainer = p4;
        return;
    }

    public static com.yunke.lib_common.databinding.PagerNavigatorLayoutBinding bind(android.view.View p4)
    {
        int v0_0 = com.yunke.lib_common.R$id.indicator_container;
        android.widget.LinearLayout v1_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = com.yunke.lib_common.R$id.title_container;
            android.widget.LinearLayout v3_0 = ((android.widget.LinearLayout) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.lib_common.databinding.PagerNavigatorLayoutBinding(((android.widget.HorizontalScrollView) p4), v1_1, ((android.widget.HorizontalScrollView) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.lib_common.databinding.PagerNavigatorLayoutBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.lib_common.databinding.PagerNavigatorLayoutBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.lib_common.databinding.PagerNavigatorLayoutBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.lib_common.databinding.PagerNavigatorLayoutBinding v2_1 = p2.inflate(com.yunke.lib_common.R$layout.pager_navigator_layout, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.lib_common.databinding.PagerNavigatorLayoutBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.HorizontalScrollView getRoot()
    {
        return this.rootView;
    }
}
