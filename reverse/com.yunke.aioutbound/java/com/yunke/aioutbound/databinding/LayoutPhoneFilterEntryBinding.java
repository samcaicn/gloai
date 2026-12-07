package com.yunke.aioutbound.databinding;
public final class LayoutPhoneFilterEntryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout filterEntryLayout;
    public final android.widget.HorizontalScrollView hsvFilterTags;
    public final android.widget.ImageView ivFilterIcon;
    public final android.widget.ImageView ivFilterNext;
    public final android.widget.LinearLayout llFilterContent;
    public final android.widget.LinearLayout llFilterTags;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvFilterEmpty;
    public final android.widget.TextView tvFilterTitle;

    private LayoutPhoneFilterEntryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.HorizontalScrollView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.filterEntryLayout = p2;
        this.hsvFilterTags = p3;
        this.ivFilterIcon = p4;
        this.ivFilterNext = p5;
        this.llFilterContent = p6;
        this.llFilterTags = p7;
        this.tvFilterEmpty = p8;
        this.tvFilterTitle = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding bind(android.view.View p10)
    {
        com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding v0_0 = jo3.hsvFilterTags;
        android.widget.HorizontalScrollView v3_1 = ((android.widget.HorizontalScrollView) ww4.a(v0_0, p10));
        if (v3_1 != null) {
            v0_0 = jo3.ivFilterIcon;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p10));
            if (v4_1 != null) {
                v0_0 = jo3.ivFilterNext;
                android.widget.ImageView v5_1 = ((android.widget.ImageView) ww4.a(v0_0, p10));
                if (v5_1 != null) {
                    v0_0 = jo3.llFilterContent;
                    android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
                    if (v6_1 != null) {
                        v0_0 = jo3.llFilterTags;
                        android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
                        if (v7_1 != null) {
                            v0_0 = jo3.tvFilterEmpty;
                            android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v8_1 != null) {
                                v0_0 = jo3.tvFilterTitle;
                                android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                                if (v9_1 != null) {
                                    return new com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), ((androidx.constraintlayout.widget.ConstraintLayout) p10), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding v2_1 = p2.inflate(ap3.layout_phone_filter_entry, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding.bind(v2_1);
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
