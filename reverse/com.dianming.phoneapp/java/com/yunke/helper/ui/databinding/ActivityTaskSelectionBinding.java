package com.yunke.helper.ui.databinding;
public final class ActivityTaskSelectionBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbAll;
    public final android.widget.CheckBox cbLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout clAll;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final android.widget.EditText editLabel;
    public final android.widget.ImageView ivRight;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slEditLabel;
    public final com.lihang.ShadowLayout slLabel;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAll;
    public final com.lihang.ShadowLayout tvBtn;
    public final android.widget.TextView tvLabel;
    public final android.widget.TextView tvLabelText;
    public final android.view.View viewLine;

    private ActivityTaskSelectionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, android.widget.CheckBox p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.EditText p6, android.widget.ImageView p7, com.lihang.ShadowLayout p8, com.lihang.ShadowLayout p9, com.hjq.bar.TitleBar p10, android.widget.TextView p11, com.lihang.ShadowLayout p12, android.widget.TextView p13, android.widget.TextView p14, android.view.View p15)
    {
        this.rootView = p1;
        this.cbAll = p2;
        this.cbLabel = p3;
        this.clAll = p4;
        this.clLabel = p5;
        this.editLabel = p6;
        this.ivRight = p7;
        this.slEditLabel = p8;
        this.slLabel = p9;
        this.titleBar = p10;
        this.tvAll = p11;
        this.tvBtn = p12;
        this.tvLabel = p13;
        this.tvLabelText = p14;
        this.viewLine = p15;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding bind(android.view.View p19)
    {
        int v1_0 = 2131362043;
        android.widget.CheckBox v5_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362043));
        if (v5_1 != null) {
            v1_0 = 2131362049;
            android.widget.CheckBox v6_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362049));
            if (v6_1 != null) {
                v1_0 = 2131362243;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362243));
                if (v7_1 != null) {
                    v1_0 = 2131362451;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362451));
                    if (v8_1 != null) {
                        v1_0 = 2131362971;
                        android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362971));
                        if (v9_1 != null) {
                            v1_0 = 2131363727;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363727));
                            if (v10_1 != null) {
                                v1_0 = 2131364600;
                                com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364600));
                                if (v11_1 != null) {
                                    v1_0 = 2131364612;
                                    com.lihang.ShadowLayout v12_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364612));
                                    if (v12_1 != null) {
                                        v1_0 = 2131364887;
                                        com.hjq.bar.TitleBar v13_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131364887));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365037;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365037));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365102;
                                                com.lihang.ShadowLayout v15_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365102));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365446;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365446));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131365455;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365455));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131366316;
                                                            android.view.View v18 = androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131366316);
                                                            if (v18 != null) {
                                                                return new com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18);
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

    public static com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding v2_1 = p2.inflate(2131558676, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityTaskSelectionBinding.bind(v2_1);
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
