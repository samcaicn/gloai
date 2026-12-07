package com.yunke.versioncontrol.databinding;
public final class LayoutErrorBinding {
    public final android.widget.ImageView imageView1;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvErrorTip;

    private LayoutErrorBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.imageView1 = p2;
        this.tvErrorTip = p3;
        return;
    }

    public static com.yunke.versioncontrol.databinding.LayoutErrorBinding bind(android.view.View p3)
    {
        com.yunke.versioncontrol.databinding.LayoutErrorBinding v0_0 = 2131230988;
        String v1_2 = ((android.widget.ImageView) o2.i.e(p3, 2131230988));
        if (v1_2 != null) {
            v0_0 = 2131231304;
            android.widget.TextView v2_1 = ((android.widget.TextView) o2.i.e(p3, 2131231304));
            if (v2_1 != null) {
                return new com.yunke.versioncontrol.databinding.LayoutErrorBinding(((android.widget.LinearLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.LayoutErrorBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.LayoutErrorBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.LayoutErrorBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.LayoutErrorBinding v2_1 = p2.inflate(2131427395, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.LayoutErrorBinding.bind(v2_1);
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
