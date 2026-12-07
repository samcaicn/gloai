package com.yunke.helper.ui.databinding;
public final class ActivityNewMaterialGroupBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAdd;
    public final androidx.constraintlayout.widget.ConstraintLayout clNotVipAdd;
    public final androidx.constraintlayout.widget.Group groupLabel;
    public final android.view.View labelLine;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.lihang.ShadowLayout slVip;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddCount;
    public final android.widget.TextView tvAddLeft;
    public final com.lihang.ShadowLayout tvBtn;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvLeft;
    public final android.widget.TextView tvVipAdd;
    public final android.view.View viewLine;

    private ActivityNewMaterialGroupBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.Group p4, android.view.View p5, androidx.recyclerview.widget.RecyclerView p6, com.lihang.ShadowLayout p7, com.hjq.bar.TitleBar p8, android.widget.TextView p9, android.widget.TextView p10, com.lihang.ShadowLayout p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.view.View p15)
    {
        this.rootView = p1;
        this.clAdd = p2;
        this.clNotVipAdd = p3;
        this.groupLabel = p4;
        this.labelLine = p5;
        this.rv = p6;
        this.slVip = p7;
        this.titleBar = p8;
        this.tvAddCount = p9;
        this.tvAddLeft = p10;
        this.tvBtn = p11;
        this.tvLabel = p12;
        this.tvLeft = p13;
        this.tvVipAdd = p14;
        this.viewLine = p15;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding bind(android.view.View p19)
    {
        int v1_0 = 2131362203;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362203));
        if (v5_1 != null) {
            v1_0 = 2131362520;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362520));
            if (v6_1 != null) {
                v1_0 = 2131363284;
                androidx.constraintlayout.widget.Group v7_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363284));
                if (v7_1 != null) {
                    v1_0 = 2131363865;
                    android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363865);
                    if (v8 != null) {
                        v1_0 = 2131364389;
                        androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364389));
                        if (v9_1 != null) {
                            v1_0 = 2131364659;
                            com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364659));
                            if (v10_1 != null) {
                                v1_0 = 2131364887;
                                com.hjq.bar.TitleBar v11_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364887));
                                if (v11_1 != null) {
                                    v1_0 = 2131364972;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364972));
                                    if (v12_1 != null) {
                                        v1_0 = 2131364986;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364986));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365102;
                                            com.lihang.ShadowLayout v14_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365102));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365446;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365446));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365468;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365468));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131366122;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366122));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131366316;
                                                            android.view.View v18 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366316);
                                                            if (v18 != null) {
                                                                return new com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding v2_1 = p2.inflate(2131558618, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding.bind(v2_1);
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
