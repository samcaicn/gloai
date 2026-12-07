package com.yunke.versioncontrol.databinding;
public final class LayoutEmptyBinding {
    public final android.widget.ImageView imageView1;
    private final android.widget.LinearLayout rootView;

    private LayoutEmptyBinding(android.widget.LinearLayout p1, android.widget.ImageView p2)
    {
        this.rootView = p1;
        this.imageView1 = p2;
        return;
    }

    public static com.yunke.versioncontrol.databinding.LayoutEmptyBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.ImageView) o2.i.e(p2, 2131230988));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131230988)));
        } else {
            return new com.yunke.versioncontrol.databinding.LayoutEmptyBinding(((android.widget.LinearLayout) p2), v1_2);
        }
    }

    public static com.yunke.versioncontrol.databinding.LayoutEmptyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.LayoutEmptyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.LayoutEmptyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.LayoutEmptyBinding v2_1 = p2.inflate(2131427394, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.LayoutEmptyBinding.bind(v2_1);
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
