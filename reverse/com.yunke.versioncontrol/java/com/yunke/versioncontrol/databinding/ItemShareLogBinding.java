package com.yunke.versioncontrol.databinding;
public final class ItemShareLogBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvLogName;
    public final android.widget.TextView tvLogSize;
    public final android.widget.TextView tvLogTime;

    private ItemShareLogBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.tvLogName = p2;
        this.tvLogSize = p3;
        this.tvLogTime = p4;
        return;
    }

    public static com.yunke.versioncontrol.databinding.ItemShareLogBinding bind(android.view.View p4)
    {
        com.yunke.versioncontrol.databinding.ItemShareLogBinding v0_0 = 2131231314;
        String v1_2 = ((android.widget.TextView) o2.i.e(p4, 2131231314));
        if (v1_2 != null) {
            v0_0 = 2131231315;
            android.widget.TextView v2_1 = ((android.widget.TextView) o2.i.e(p4, 2131231315));
            if (v2_1 != null) {
                v0_0 = 2131231316;
                android.widget.TextView v3_1 = ((android.widget.TextView) o2.i.e(p4, 2131231316));
                if (v3_1 != null) {
                    return new com.yunke.versioncontrol.databinding.ItemShareLogBinding(((android.widget.LinearLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.ItemShareLogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.ItemShareLogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.ItemShareLogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.ItemShareLogBinding v2_1 = p2.inflate(2131427392, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.ItemShareLogBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
