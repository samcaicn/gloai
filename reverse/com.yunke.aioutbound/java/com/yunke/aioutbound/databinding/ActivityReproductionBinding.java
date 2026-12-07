package com.yunke.aioutbound.databinding;
public final class ActivityReproductionBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btConfirm;
    public final android.widget.Button btPlay;
    public final android.widget.Button btSelect;
    public final android.widget.Button btSubmit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvRecord;
    public final android.widget.TextView tvTips;

    private ActivityReproductionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.Button p3, android.widget.Button p4, android.widget.Button p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.btConfirm = p2;
        this.btPlay = p3;
        this.btSelect = p4;
        this.btSubmit = p5;
        this.tvContent = p6;
        this.tvRecord = p7;
        this.tvTips = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityReproductionBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.btConfirm;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.btPlay;
            android.widget.Button v5_0 = ((android.widget.Button) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.btSelect;
                android.widget.Button v6_1 = ((android.widget.Button) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.btSubmit;
                    android.widget.Button v7_1 = ((android.widget.Button) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvContent;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvRecord;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvTips;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ActivityReproductionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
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

    public static com.yunke.aioutbound.databinding.ActivityReproductionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityReproductionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityReproductionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityReproductionBinding v2_1 = p2.inflate(ap3.activity_reproduction, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityReproductionBinding.bind(v2_1);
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
