package com.yunke.versioncontrol.databinding;
public final class ActivityMainBinding {
    public final com.yunke.versioncontrol.databinding.LayoutAppBinding layoutIdApp;
    public final com.yunke.versioncontrol.databinding.LayoutEmptyBinding layoutIdEmpty;
    public final com.yunke.versioncontrol.databinding.LayoutErrorBinding layoutIdError;
    public final com.yunke.versioncontrol.databinding.LayoutNotBoundBinding layoutIdNotBound;
    private final android.widget.RelativeLayout rootView;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout swipeRefreshLayout;
    public final com.yunke.versioncontrol.databinding.MainTitleBarBinding titleBar;

    private ActivityMainBinding(android.widget.RelativeLayout p1, com.yunke.versioncontrol.databinding.LayoutAppBinding p2, com.yunke.versioncontrol.databinding.LayoutEmptyBinding p3, com.yunke.versioncontrol.databinding.LayoutErrorBinding p4, com.yunke.versioncontrol.databinding.LayoutNotBoundBinding p5, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p6, com.yunke.versioncontrol.databinding.MainTitleBarBinding p7)
    {
        this.rootView = p1;
        this.layoutIdApp = p2;
        this.layoutIdEmpty = p3;
        this.layoutIdError = p4;
        this.layoutIdNotBound = p5;
        this.swipeRefreshLayout = p6;
        this.titleBar = p7;
        return;
    }

    public static com.yunke.versioncontrol.databinding.ActivityMainBinding bind(android.view.View p10)
    {
        int v0_0 = 2131231019;
        android.view.View v1_1 = o2.i.e(p10, 2131231019);
        if (v1_1 != null) {
            com.yunke.versioncontrol.databinding.LayoutAppBinding v4 = com.yunke.versioncontrol.databinding.LayoutAppBinding.bind(v1_1);
            v0_0 = 2131231020;
            android.view.View v1_6 = o2.i.e(p10, 2131231020);
            if (v1_6 != null) {
                com.yunke.versioncontrol.databinding.LayoutEmptyBinding v5 = com.yunke.versioncontrol.databinding.LayoutEmptyBinding.bind(v1_6);
                v0_0 = 2131231021;
                android.view.View v1_0 = o2.i.e(p10, 2131231021);
                if (v1_0 != null) {
                    com.yunke.versioncontrol.databinding.LayoutErrorBinding v6 = com.yunke.versioncontrol.databinding.LayoutErrorBinding.bind(v1_0);
                    v0_0 = 2131231022;
                    android.view.View v1_2 = o2.i.e(p10, 2131231022);
                    if (v1_2 != null) {
                        com.yunke.versioncontrol.databinding.LayoutNotBoundBinding v7 = com.yunke.versioncontrol.databinding.LayoutNotBoundBinding.bind(v1_2);
                        v0_0 = 2131231228;
                        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v8_1 = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) o2.i.e(p10, 2131231228));
                        if (v8_1 != null) {
                            v0_0 = 2131231267;
                            android.view.View v1_4 = o2.i.e(p10, 2131231267);
                            if (v1_4 != null) {
                                return new com.yunke.versioncontrol.databinding.ActivityMainBinding(((android.widget.RelativeLayout) p10), v4, v5, v6, v7, v8_1, com.yunke.versioncontrol.databinding.MainTitleBarBinding.bind(v1_4));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.ActivityMainBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.ActivityMainBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.ActivityMainBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.ActivityMainBinding v2_1 = p2.inflate(2131427359, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.ActivityMainBinding.bind(v2_1);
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
