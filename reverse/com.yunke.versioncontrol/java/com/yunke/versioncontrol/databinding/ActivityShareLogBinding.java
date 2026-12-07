package com.yunke.versioncontrol.databinding;
public final class ActivityShareLogBinding {
    public final android.widget.LinearLayout emptyView;
    public final android.widget.ListView lvLogFiles;
    private final android.widget.RelativeLayout rootView;
    public final com.yunke.versioncontrol.databinding.TitleBarBinding titleBar;

    private ActivityShareLogBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, android.widget.ListView p3, com.yunke.versioncontrol.databinding.TitleBarBinding p4)
    {
        this.rootView = p1;
        this.emptyView = p2;
        this.lvLogFiles = p3;
        this.titleBar = p4;
        return;
    }

    public static com.yunke.versioncontrol.databinding.ActivityShareLogBinding bind(android.view.View p4)
    {
        com.yunke.versioncontrol.databinding.TitleBarBinding v0_0 = 2131230929;
        String v1_2 = ((android.widget.LinearLayout) o2.i.e(p4, 2131230929));
        if (v1_2 != null) {
            v0_0 = 2131231039;
            android.widget.ListView v2_1 = ((android.widget.ListView) o2.i.e(p4, 2131231039));
            if (v2_1 != null) {
                v0_0 = 2131231267;
                com.yunke.versioncontrol.databinding.ActivityShareLogBinding v3_0 = o2.i.e(p4, 2131231267);
                if (v3_0 != null) {
                    return new com.yunke.versioncontrol.databinding.ActivityShareLogBinding(((android.widget.RelativeLayout) p4), v1_2, v2_1, com.yunke.versioncontrol.databinding.TitleBarBinding.bind(v3_0));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.ActivityShareLogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.ActivityShareLogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.ActivityShareLogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.ActivityShareLogBinding v2_1 = p2.inflate(2131427361, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.ActivityShareLogBinding.bind(v2_1);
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
