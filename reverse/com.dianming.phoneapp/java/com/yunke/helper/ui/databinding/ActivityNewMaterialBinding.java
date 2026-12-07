package com.yunke.helper.ui.databinding;
public final class ActivityNewMaterialBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText edit;
    public final androidx.constraintlayout.widget.Group groupLabel;
    public final android.view.View labelLine;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvGrid;
    public final com.lihang.ShadowLayout slClear;
    public final com.lihang.ShadowLayout slTalk;
    public final com.hjq.bar.TitleBar titleBar;
    public final com.lihang.ShadowLayout tvBtn;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvLeft;
    public final android.view.View viewLine;

    private ActivityNewMaterialBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.constraintlayout.widget.Group p3, android.view.View p4, androidx.recyclerview.widget.RecyclerView p5, com.lihang.ShadowLayout p6, com.lihang.ShadowLayout p7, com.hjq.bar.TitleBar p8, com.lihang.ShadowLayout p9, android.widget.TextView p10, android.widget.TextView p11, android.view.View p12)
    {
        this.rootView = p1;
        this.edit = p2;
        this.groupLabel = p3;
        this.labelLine = p4;
        this.rvGrid = p5;
        this.slClear = p6;
        this.slTalk = p7;
        this.titleBar = p8;
        this.tvBtn = p9;
        this.tvLabel = p10;
        this.tvLeft = p11;
        this.viewLine = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityNewMaterialBinding bind(android.view.View p15)
    {
        int v0_0 = 2131362946;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362946));
        if (v4_1 != null) {
            v0_0 = 2131363284;
            androidx.constraintlayout.widget.Group v5_0 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363284));
            if (v5_0 != null) {
                v0_0 = 2131363865;
                android.view.View v6 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363865);
                if (v6 != null) {
                    v0_0 = 2131364407;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364407));
                    if (v7_1 != null) {
                        v0_0 = 2131364585;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364585));
                        if (v8_1 != null) {
                            v0_0 = 2131364648;
                            com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364648));
                            if (v9_1 != null) {
                                v0_0 = 2131364887;
                                com.hjq.bar.TitleBar v10_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364887));
                                if (v10_1 != null) {
                                    v0_0 = 2131365102;
                                    com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365102));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365446;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365446));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365468;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365468));
                                            if (v13_1 != null) {
                                                v0_0 = 2131366316;
                                                android.view.View v14 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131366316);
                                                if (v14 != null) {
                                                    return new com.yunke.helper.ui.databinding.ActivityNewMaterialBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityNewMaterialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityNewMaterialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityNewMaterialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityNewMaterialBinding v2_1 = p2.inflate(2131558617, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityNewMaterialBinding.bind(v2_1);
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
