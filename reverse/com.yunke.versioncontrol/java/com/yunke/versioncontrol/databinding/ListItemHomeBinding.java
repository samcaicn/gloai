package com.yunke.versioncontrol.databinding;
public final class ListItemHomeBinding {
    public final android.widget.FrameLayout flDownload;
    public final android.widget.RelativeLayout itemRoot;
    public final com.makeramen.roundedimageview.RoundedImageView ivIcon;
    public final android.widget.LinearLayout llDownload;
    public final android.widget.RelativeLayout rlTitle;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvInstallVersion;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvServerVersion;
    public final android.widget.TextView tvsDownload;

    private ListItemHomeBinding(android.widget.RelativeLayout p1, android.widget.FrameLayout p2, android.widget.RelativeLayout p3, com.makeramen.roundedimageview.RoundedImageView p4, android.widget.LinearLayout p5, android.widget.RelativeLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.flDownload = p2;
        this.itemRoot = p3;
        this.ivIcon = p4;
        this.llDownload = p5;
        this.rlTitle = p6;
        this.tvDesc = p7;
        this.tvInstallVersion = p8;
        this.tvName = p9;
        this.tvServerVersion = p10;
        this.tvsDownload = p11;
        return;
    }

    public static com.yunke.versioncontrol.databinding.ListItemHomeBinding bind(android.view.View p14)
    {
        int v0_0 = 2131230956;
        android.widget.FrameLayout v4_1 = ((android.widget.FrameLayout) o2.i.e(p14, 2131230956));
        if (v4_1 != null) {
            v0_0 = 2131231009;
            com.makeramen.roundedimageview.RoundedImageView v6_1 = ((com.makeramen.roundedimageview.RoundedImageView) o2.i.e(p14, 2131231009));
            if (v6_1 != null) {
                v0_0 = 2131231033;
                android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) o2.i.e(p14, 2131231033));
                if (v7_1 != null) {
                    v0_0 = 2131231151;
                    android.widget.RelativeLayout v8_1 = ((android.widget.RelativeLayout) o2.i.e(p14, 2131231151));
                    if (v8_1 != null) {
                        v0_0 = 2131231299;
                        android.widget.TextView v9_1 = ((android.widget.TextView) o2.i.e(p14, 2131231299));
                        if (v9_1 != null) {
                            v0_0 = 2131231306;
                            android.widget.TextView v10_1 = ((android.widget.TextView) o2.i.e(p14, 2131231306));
                            if (v10_1 != null) {
                                v0_0 = 2131231319;
                                android.widget.TextView v11_1 = ((android.widget.TextView) o2.i.e(p14, 2131231319));
                                if (v11_1 != null) {
                                    v0_0 = 2131231328;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) o2.i.e(p14, 2131231328));
                                    if (v12_1 != null) {
                                        v0_0 = 2131231342;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) o2.i.e(p14, 2131231342));
                                        if (v13_1 != null) {
                                            return new com.yunke.versioncontrol.databinding.ListItemHomeBinding(((android.widget.RelativeLayout) p14), v4_1, ((android.widget.RelativeLayout) p14), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.ListItemHomeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.ListItemHomeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.ListItemHomeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.ListItemHomeBinding v2_1 = p2.inflate(2131427399, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.ListItemHomeBinding.bind(v2_1);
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
