package com.yunke.aioutbound.databinding;
public final class DialogTakeoverTimeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView addTime;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.Switch mOverSwitch;
    public final android.widget.Switch mSwitch;
    public final android.widget.LinearLayout nullLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout rvLayout;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvHolidays;
    public final android.widget.TextView tvTakeOver;
    public final android.widget.TextView tvTitle;

    private DialogTakeoverTimeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.Switch p4, android.widget.Switch p5, android.widget.LinearLayout p6, androidx.recyclerview.widget.RecyclerView p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.addTime = p2;
        this.contentLayout = p3;
        this.mOverSwitch = p4;
        this.mSwitch = p5;
        this.nullLayout = p6;
        this.recyclerView = p7;
        this.rvLayout = p8;
        this.tvConfirm = p9;
        this.tvHolidays = p10;
        this.tvTakeOver = p11;
        this.tvTitle = p12;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding bind(android.view.View p15)
    {
        int v0_0 = jo3.addTime;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
        if (v4_1 != null) {
            v0_0 = jo3.contentLayout;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p15));
            if (v5_0 != null) {
                v0_0 = jo3.mOverSwitch;
                android.widget.Switch v6_1 = ((android.widget.Switch) ww4.a(v0_0, p15));
                if (v6_1 != null) {
                    v0_0 = jo3.mSwitch;
                    android.widget.Switch v7_1 = ((android.widget.Switch) ww4.a(v0_0, p15));
                    if (v7_1 != null) {
                        v0_0 = jo3.nullLayout;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
                        if (v8_1 != null) {
                            v0_0 = jo3.recyclerView;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p15));
                            if (v9_1 != null) {
                                v0_0 = jo3.rvLayout;
                                androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p15));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvConfirm;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvHolidays;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tvTakeOver;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                            if (v13_1 != null) {
                                                v0_0 = jo3.tvTitle;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                                if (v14_1 != null) {
                                                    return new com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding v2_1 = p2.inflate(ap3.dialog_takeover_time, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding.bind(v2_1);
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
