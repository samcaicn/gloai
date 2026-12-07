package com.yunke.aioutbound.databinding;
public final class ViewClueExpandCardBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClueExpandArrow;
    public final android.widget.ImageView ivClueExpandIcon;
    public final android.widget.LinearLayout llClueExpandContent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvClueExpandDescCompany;
    public final android.widget.TextView tvClueExpandDescTask;
    public final android.widget.TextView tvClueExpandPermission;
    public final android.widget.TextView tvClueExpandTitle;

    private ViewClueExpandCardBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ivClueExpandArrow = p2;
        this.ivClueExpandIcon = p3;
        this.llClueExpandContent = p4;
        this.tvClueExpandDescCompany = p5;
        this.tvClueExpandDescTask = p6;
        this.tvClueExpandPermission = p7;
        this.tvClueExpandTitle = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewClueExpandCardBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.ivClueExpandArrow;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.ivClueExpandIcon;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.llClueExpandContent;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.tvClueExpandDescCompany;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvClueExpandDescTask;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvClueExpandPermission;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvClueExpandTitle;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ViewClueExpandCardBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewClueExpandCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewClueExpandCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewClueExpandCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewClueExpandCardBinding v2_1 = p2.inflate(ap3.view_clue_expand_card, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewClueExpandCardBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
