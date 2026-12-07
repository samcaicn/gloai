package com.yunke.helper.ui.databinding;
public final class ActivityMaterialLabelAddBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Group groupLabel;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slSave;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvLabelTitle;
    public final android.widget.EditText tvName;
    public final android.widget.TextView tvNameTitle;
    public final android.view.View viewLine;
    public final android.view.View viewLine2;

    private ActivityMaterialLabelAddBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Group p2, com.lihang.ShadowLayout p3, com.hjq.bar.TitleBar p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.EditText p7, android.widget.TextView p8, android.view.View p9, android.view.View p10)
    {
        this.rootView = p1;
        this.groupLabel = p2;
        this.slSave = p3;
        this.titleBar = p4;
        this.tvLabel = p5;
        this.tvLabelTitle = p6;
        this.tvName = p7;
        this.tvNameTitle = p8;
        this.viewLine = p9;
        this.viewLine2 = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding bind(android.view.View p13)
    {
        int v0_0 = 2131363284;
        androidx.constraintlayout.widget.Group v4_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363284));
        if (v4_1 != null) {
            v0_0 = 2131364636;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364636));
            if (v5_0 != null) {
                v0_0 = 2131364887;
                com.hjq.bar.TitleBar v6_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364887));
                if (v6_1 != null) {
                    v0_0 = 2131365446;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365446));
                    if (v7_1 != null) {
                        v0_0 = 2131365456;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365456));
                        if (v8_1 != null) {
                            v0_0 = 2131365595;
                            android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365595));
                            if (v9_1 != null) {
                                v0_0 = 2131365602;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365602));
                                if (v10_1 != null) {
                                    v0_0 = 2131366316;
                                    android.view.View v11 = androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366316);
                                    if (v11 != null) {
                                        v0_0 = 2131366324;
                                        android.view.View v12 = androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366324);
                                        if (v12 != null) {
                                            return new com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11, v12);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding v2_1 = p2.inflate(2131558606, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityMaterialLabelAddBinding.bind(v2_1);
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
