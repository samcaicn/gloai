package com.yunke.versioncontrol.databinding;
public final class LayoutLoadingMoreBinding {
    public final android.widget.LinearLayout llLoadingMore;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView textView1;
    public final android.widget.TextView tvLoadError;

    private LayoutLoadingMoreBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.llLoadingMore = p2;
        this.textView1 = p3;
        this.tvLoadError = p4;
        return;
    }

    public static com.yunke.versioncontrol.databinding.LayoutLoadingMoreBinding bind(android.view.View p4)
    {
        com.yunke.versioncontrol.databinding.LayoutLoadingMoreBinding v0_0 = 2131231034;
        String v1_2 = ((android.widget.LinearLayout) o2.i.e(p4, 2131231034));
        if (v1_2 != null) {
            v0_0 = 2131231255;
            android.widget.TextView v2_1 = ((android.widget.TextView) o2.i.e(p4, 2131231255));
            if (v2_1 != null) {
                v0_0 = 2131231313;
                android.widget.TextView v3_1 = ((android.widget.TextView) o2.i.e(p4, 2131231313));
                if (v3_1 != null) {
                    return new com.yunke.versioncontrol.databinding.LayoutLoadingMoreBinding(((android.widget.LinearLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.LayoutLoadingMoreBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.LayoutLoadingMoreBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.LayoutLoadingMoreBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.LayoutLoadingMoreBinding v2_1 = p2.inflate(2131427397, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.LayoutLoadingMoreBinding.bind(v2_1);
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
