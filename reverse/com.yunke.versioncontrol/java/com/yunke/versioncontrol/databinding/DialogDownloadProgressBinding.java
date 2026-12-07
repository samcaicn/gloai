package com.yunke.versioncontrol.databinding;
public final class DialogDownloadProgressBinding {
    public final android.widget.TextView btnProgressCancel;
    public final android.widget.ProgressBar pb;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDownloadTitle;
    public final android.widget.TextView tvProgress;

    private DialogDownloadProgressBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.ProgressBar p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.btnProgressCancel = p2;
        this.pb = p3;
        this.tvDownloadTitle = p4;
        this.tvProgress = p5;
        return;
    }

    public static com.yunke.versioncontrol.databinding.DialogDownloadProgressBinding bind(android.view.View p8)
    {
        int v0_0 = 2131230837;
        android.widget.TextView v4_1 = ((android.widget.TextView) o2.i.e(p8, 2131230837));
        if (v4_1 != null) {
            v0_0 = 2131231110;
            android.widget.ProgressBar v5_0 = ((android.widget.ProgressBar) o2.i.e(p8, 2131231110));
            if (v5_0 != null) {
                v0_0 = 2131231302;
                android.widget.TextView v6_1 = ((android.widget.TextView) o2.i.e(p8, 2131231302));
                if (v6_1 != null) {
                    v0_0 = 2131231324;
                    android.widget.TextView v7_1 = ((android.widget.TextView) o2.i.e(p8, 2131231324));
                    if (v7_1 != null) {
                        return new com.yunke.versioncontrol.databinding.DialogDownloadProgressBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.DialogDownloadProgressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.DialogDownloadProgressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.DialogDownloadProgressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.DialogDownloadProgressBinding v2_1 = p2.inflate(2131427381, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.DialogDownloadProgressBinding.bind(v2_1);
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
