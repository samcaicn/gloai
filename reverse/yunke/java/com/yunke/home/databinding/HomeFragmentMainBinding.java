package com.yunke.home.databinding;
public final class HomeFragmentMainBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout commonContainerId;
    private final android.widget.FrameLayout rootView;

    private HomeFragmentMainBinding(android.widget.FrameLayout p1, android.widget.FrameLayout p2)
    {
        this.rootView = p1;
        this.commonContainerId = p2;
        return;
    }

    public static com.yunke.home.databinding.HomeFragmentMainBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.home.databinding.HomeFragmentMainBinding(((android.widget.FrameLayout) p1), ((android.widget.FrameLayout) p1));
        }
    }

    public static com.yunke.home.databinding.HomeFragmentMainBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.HomeFragmentMainBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.HomeFragmentMainBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.HomeFragmentMainBinding v2_1 = p2.inflate(com.yunke.home.R$layout.home_fragment_main, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.HomeFragmentMainBinding.bind(v2_1);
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
