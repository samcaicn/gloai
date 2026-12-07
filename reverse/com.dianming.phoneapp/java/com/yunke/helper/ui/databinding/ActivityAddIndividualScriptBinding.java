package com.yunke.helper.ui.databinding;
public final class ActivityAddIndividualScriptBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAdd;
    public final androidx.constraintlayout.widget.ConstraintLayout clNotVipAdd;
    public final androidx.constraintlayout.widget.Group groupKey;
    public final androidx.constraintlayout.widget.Group groupLabel;
    public final android.view.View labelLine;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddCount;
    public final android.widget.TextView tvAddLeft;
    public final com.lihang.ShadowLayout tvBtn;
    public final android.widget.TextView tvKey;
    public final android.widget.TextView tvKeyLeft;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvLeft;
    public final android.view.View viewLine;

    private ActivityAddIndividualScriptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.Group p4, androidx.constraintlayout.widget.Group p5, android.view.View p6, androidx.recyclerview.widget.RecyclerView p7, com.hjq.bar.TitleBar p8, android.widget.TextView p9, android.widget.TextView p10, com.lihang.ShadowLayout p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.view.View p16)
    {
        this.rootView = p1;
        this.clAdd = p2;
        this.clNotVipAdd = p3;
        this.groupKey = p4;
        this.groupLabel = p5;
        this.labelLine = p6;
        this.rv = p7;
        this.titleBar = p8;
        this.tvAddCount = p9;
        this.tvAddLeft = p10;
        this.tvBtn = p11;
        this.tvKey = p12;
        this.tvKeyLeft = p13;
        this.tvLabel = p14;
        this.tvLeft = p15;
        this.viewLine = p16;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding bind(android.view.View p20)
    {
        int v1_0 = 2131362203;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362203));
        if (v5_1 != null) {
            v1_0 = 2131362520;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362520));
            if (v6_1 != null) {
                v1_0 = 2131363283;
                androidx.constraintlayout.widget.Group v7_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363283));
                if (v7_1 != null) {
                    v1_0 = 2131363284;
                    androidx.constraintlayout.widget.Group v8_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363284));
                    if (v8_1 != null) {
                        v1_0 = 2131363865;
                        android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363865);
                        if (v9 != null) {
                            v1_0 = 2131364389;
                            androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364389));
                            if (v10_1 != null) {
                                v1_0 = 2131364887;
                                com.hjq.bar.TitleBar v11_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364887));
                                if (v11_1 != null) {
                                    v1_0 = 2131364972;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364972));
                                    if (v12_1 != null) {
                                        v1_0 = 2131364986;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364986));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365102;
                                            com.lihang.ShadowLayout v14_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365102));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365437;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365437));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365438;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365438));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131365446;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365446));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131365468;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365468));
                                                            if (v18_1 != null) {
                                                                v1_0 = 2131366316;
                                                                android.view.View v19 = androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131366316);
                                                                if (v19 != null) {
                                                                    return new com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p20), v5_1, v6_1, v7_1, v8_1, v9, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding v2_1 = p2.inflate(2131558454, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding.bind(v2_1);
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
