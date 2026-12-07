package com.yunke.home.databinding;
public final class FragmentRouterEmptyBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout commonContainerId;
    private final android.widget.FrameLayout rootView;

    private FragmentRouterEmptyBinding(android.widget.FrameLayout p1, android.widget.FrameLayout p2)
    {
        this.rootView = p1;
        this.commonContainerId = p2;
        return;
    }

    public static com.yunke.home.databinding.FragmentRouterEmptyBinding bind(android.view.View p2)
    {
        NullPointerException v0_0 = com.yunke.base.R$id.common_container_id;
        String v1_2 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p2, v0_0));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
        } else {
            return new com.yunke.home.databinding.FragmentRouterEmptyBinding(((android.widget.FrameLayout) p2), v1_2);
        }
    }

    public static com.yunke.home.databinding.FragmentRouterEmptyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentRouterEmptyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentRouterEmptyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentRouterEmptyBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_router_empty, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentRouterEmptyBinding.bind(v2_1);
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
