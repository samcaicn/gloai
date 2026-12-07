package com.yunke.helper.ui.databinding;
public final class ActivityNewTaskWechatLabelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkboxAll;
    public final androidx.constraintlayout.widget.ConstraintLayout clAll;
    public final android.widget.EditText edit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.lihang.ShadowLayout slSearch;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvUpdate;

    private ActivityNewTaskWechatLabelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, androidx.recyclerview.widget.RecyclerView p5, com.lihang.ShadowLayout p6, com.hjq.bar.TitleBar p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.checkboxAll = p2;
        this.clAll = p3;
        this.edit = p4;
        this.rv = p5;
        this.slSearch = p6;
        this.titleBar = p7;
        this.tvBtn = p8;
        this.tvCount = p9;
        this.tvName = p10;
        this.tvUpdate = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362079;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362079));
        if (v4_1 != null) {
            v0_0 = 2131362243;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362243));
            if (v5_0 != null) {
                v0_0 = 2131362946;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362946));
                if (v6_1 != null) {
                    v0_0 = 2131364389;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364389));
                    if (v7_1 != null) {
                        v0_0 = 2131364640;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364640));
                        if (v8_1 != null) {
                            v0_0 = 2131364887;
                            com.hjq.bar.TitleBar v9_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364887));
                            if (v9_1 != null) {
                                v0_0 = 2131365102;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365102));
                                if (v10_1 != null) {
                                    v0_0 = 2131365225;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365225));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365595;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365595));
                                        if (v12_1 != null) {
                                            v0_0 = 2131366106;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366106));
                                            if (v13_1 != null) {
                                                return new com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding v2_1 = p2.inflate(2131558620, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding.bind(v2_1);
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
