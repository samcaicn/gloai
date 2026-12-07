package com.yunke.versioncontrol.databinding;
public final class LayoutLoadingBinding {
    private final android.widget.LinearLayout rootView;

    private LayoutLoadingBinding(android.widget.LinearLayout p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.versioncontrol.databinding.LayoutLoadingBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.versioncontrol.databinding.LayoutLoadingBinding(((android.widget.LinearLayout) p1));
        }
    }

    public static com.yunke.versioncontrol.databinding.LayoutLoadingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.LayoutLoadingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.LayoutLoadingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.LayoutLoadingBinding v2_1 = p2.inflate(2131427396, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.LayoutLoadingBinding.bind(v2_1);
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
