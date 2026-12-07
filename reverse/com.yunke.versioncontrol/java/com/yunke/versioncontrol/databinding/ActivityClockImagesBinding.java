package com.yunke.versioncontrol.databinding;
public final class ActivityClockImagesBinding {
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvDelete;
    public final android.widget.TextView tvPosition;
    public final androidx.viewpager.widget.ViewPager vpClock;

    private ActivityClockImagesBinding(android.widget.RelativeLayout p1, android.widget.TextView p2, android.widget.TextView p3, androidx.viewpager.widget.ViewPager p4)
    {
        this.rootView = p1;
        this.tvDelete = p2;
        this.tvPosition = p3;
        this.vpClock = p4;
        return;
    }

    public static com.yunke.versioncontrol.databinding.ActivityClockImagesBinding bind(android.view.View p4)
    {
        com.yunke.versioncontrol.databinding.ActivityClockImagesBinding v0_0 = 2131231298;
        String v1_2 = ((android.widget.TextView) o2.i.e(p4, 2131231298));
        if (v1_2 != null) {
            v0_0 = 2131231323;
            android.widget.TextView v2_1 = ((android.widget.TextView) o2.i.e(p4, 2131231323));
            if (v2_1 != null) {
                v0_0 = 2131231364;
                androidx.viewpager.widget.ViewPager v3_1 = ((androidx.viewpager.widget.ViewPager) o2.i.e(p4, 2131231364));
                if (v3_1 != null) {
                    return new com.yunke.versioncontrol.databinding.ActivityClockImagesBinding(((android.widget.RelativeLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.ActivityClockImagesBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.ActivityClockImagesBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.ActivityClockImagesBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.ActivityClockImagesBinding v2_1 = p2.inflate(2131427357, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.ActivityClockImagesBinding.bind(v2_1);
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
