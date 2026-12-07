package com.yunke.versioncontrol.databinding;
public final class ItemClockGooutBinding {
    public final android.widget.ImageView ivAdd;
    public final android.widget.ImageView ivDelete;
    private final android.widget.RelativeLayout rootView;

    private ItemClockGooutBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.ImageView p3)
    {
        this.rootView = p1;
        this.ivAdd = p2;
        this.ivDelete = p3;
        return;
    }

    public static com.yunke.versioncontrol.databinding.ItemClockGooutBinding bind(android.view.View p3)
    {
        com.yunke.versioncontrol.databinding.ItemClockGooutBinding v0_0 = 2131231007;
        String v1_2 = ((android.widget.ImageView) o2.i.e(p3, 2131231007));
        if (v1_2 != null) {
            v0_0 = 2131231008;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) o2.i.e(p3, 2131231008));
            if (v2_1 != null) {
                return new com.yunke.versioncontrol.databinding.ItemClockGooutBinding(((android.widget.RelativeLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.ItemClockGooutBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.ItemClockGooutBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.ItemClockGooutBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.ItemClockGooutBinding v2_1 = p2.inflate(2131427391, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.ItemClockGooutBinding.bind(v2_1);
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
