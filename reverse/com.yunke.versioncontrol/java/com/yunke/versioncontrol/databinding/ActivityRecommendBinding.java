package com.yunke.versioncontrol.databinding;
public final class ActivityRecommendBinding {
    public final com.yunke.versioncontrol.widget.YunkeListView listviewCenterApp;
    private final android.widget.RelativeLayout rootView;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout swipeRefreshLayout;
    public final com.yunke.versioncontrol.databinding.TitleBarBinding titleBar;

    private ActivityRecommendBinding(android.widget.RelativeLayout p1, com.yunke.versioncontrol.widget.YunkeListView p2, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p3, com.yunke.versioncontrol.databinding.TitleBarBinding p4)
    {
        this.rootView = p1;
        this.listviewCenterApp = p2;
        this.swipeRefreshLayout = p3;
        this.titleBar = p4;
        return;
    }

    public static com.yunke.versioncontrol.databinding.ActivityRecommendBinding bind(android.view.View p4)
    {
        com.yunke.versioncontrol.databinding.TitleBarBinding v0_0 = 2131231031;
        String v1_2 = ((com.yunke.versioncontrol.widget.YunkeListView) o2.i.e(p4, 2131231031));
        if (v1_2 != null) {
            v0_0 = 2131231228;
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout v2_1 = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) o2.i.e(p4, 2131231228));
            if (v2_1 != null) {
                v0_0 = 2131231267;
                com.yunke.versioncontrol.databinding.ActivityRecommendBinding v3_0 = o2.i.e(p4, 2131231267);
                if (v3_0 != null) {
                    return new com.yunke.versioncontrol.databinding.ActivityRecommendBinding(((android.widget.RelativeLayout) p4), v1_2, v2_1, com.yunke.versioncontrol.databinding.TitleBarBinding.bind(v3_0));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.ActivityRecommendBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.ActivityRecommendBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.ActivityRecommendBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.ActivityRecommendBinding v2_1 = p2.inflate(2131427360, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.ActivityRecommendBinding.bind(v2_1);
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
