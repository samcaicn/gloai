package com.yunke.versioncontrol.databinding;
public final class ActivityAutoUpdateBinding {
    public final android.widget.ImageView imgUpdating;
    public final com.yunke.versioncontrol.widget.YunkeListView listviewSystemApp;
    public final android.widget.LinearLayout rlUpdating;
    private final android.widget.RelativeLayout rootView;
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout swipeRefreshLayout;
    public final com.yunke.versioncontrol.databinding.TitleBarBinding titleBar;
    public final android.widget.TextView tvUpdateApp;
    public final android.widget.TextView tvUpdateAppTip;
    public final android.widget.TextView tvUpdating;

    private ActivityAutoUpdateBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, com.yunke.versioncontrol.widget.YunkeListView p3, android.widget.LinearLayout p4, androidx.swiperefreshlayout.widget.SwipeRefreshLayout p5, com.yunke.versioncontrol.databinding.TitleBarBinding p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.imgUpdating = p2;
        this.listviewSystemApp = p3;
        this.rlUpdating = p4;
        this.swipeRefreshLayout = p5;
        this.titleBar = p6;
        this.tvUpdateApp = p7;
        this.tvUpdateAppTip = p8;
        this.tvUpdating = p9;
        return;
    }

    public static com.yunke.versioncontrol.databinding.ActivityAutoUpdateBinding bind(android.view.View p12)
    {
        int v0_0 = 2131230991;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) o2.i.e(p12, 2131230991));
        if (v4_1 != null) {
            v0_0 = 2131231032;
            com.yunke.versioncontrol.widget.YunkeListView v5_0 = ((com.yunke.versioncontrol.widget.YunkeListView) o2.i.e(p12, 2131231032));
            if (v5_0 != null) {
                v0_0 = 2131231153;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) o2.i.e(p12, 2131231153));
                if (v6_1 != null) {
                    v0_0 = 2131231228;
                    androidx.swiperefreshlayout.widget.SwipeRefreshLayout v7_1 = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) o2.i.e(p12, 2131231228));
                    if (v7_1 != null) {
                        v0_0 = 2131231267;
                        android.view.View v1_3 = o2.i.e(p12, 2131231267);
                        if (v1_3 != null) {
                            com.yunke.versioncontrol.databinding.TitleBarBinding v8 = com.yunke.versioncontrol.databinding.TitleBarBinding.bind(v1_3);
                            v0_0 = 2131231339;
                            android.widget.TextView v9_1 = ((android.widget.TextView) o2.i.e(p12, 2131231339));
                            if (v9_1 != null) {
                                v0_0 = 2131231340;
                                android.widget.TextView v10_1 = ((android.widget.TextView) o2.i.e(p12, 2131231340));
                                if (v10_1 != null) {
                                    v0_0 = 2131231341;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) o2.i.e(p12, 2131231341));
                                    if (v11_1 != null) {
                                        return new com.yunke.versioncontrol.databinding.ActivityAutoUpdateBinding(((android.widget.RelativeLayout) p12), v4_1, v5_0, v6_1, v7_1, v8, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.ActivityAutoUpdateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.ActivityAutoUpdateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.ActivityAutoUpdateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.ActivityAutoUpdateBinding v2_1 = p2.inflate(2131427356, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.ActivityAutoUpdateBinding.bind(v2_1);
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
