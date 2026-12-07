package com.yunke.aioutbound.databinding;
public final class ActivityAreaSelectBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnConfirm;
    public final android.widget.ImageButton ibBack;
    public final android.widget.LinearLayout llArea;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvCity;
    public final androidx.recyclerview.widget.RecyclerView rvDistrict;
    public final androidx.recyclerview.widget.RecyclerView rvProvince;
    public final android.widget.TextView tvTitle;

    private ActivityAreaSelectBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.ImageButton p3, android.widget.LinearLayout p4, androidx.recyclerview.widget.RecyclerView p5, androidx.recyclerview.widget.RecyclerView p6, androidx.recyclerview.widget.RecyclerView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.btnConfirm = p2;
        this.ibBack = p3;
        this.llArea = p4;
        this.rvCity = p5;
        this.rvDistrict = p6;
        this.rvProvince = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityAreaSelectBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.btnConfirm;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.ibBack;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.llArea;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.rvCity;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.rvDistrict;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.rvProvince;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvTitle;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ActivityAreaSelectBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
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

    public static com.yunke.aioutbound.databinding.ActivityAreaSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityAreaSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityAreaSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityAreaSelectBinding v2_1 = p2.inflate(ap3.activity_area_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityAreaSelectBinding.bind(v2_1);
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
