package com.yunke.home.databinding;
public final class FragmentScriptComposeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnAddGoods;
    public final android.widget.TextView btnAddScriptAi;
    public final android.widget.TextView btnAddScriptManual;
    public final android.widget.LinearLayout btnScriptActions;
    public final androidx.constraintlayout.widget.Guideline guideline;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvGoods;
    public final androidx.recyclerview.widget.RecyclerView rvScripts;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvLeftTitle;
    public final android.widget.TextView tvRightTitle;
    public final android.widget.TextView tvScriptPlaceholder;

    private FragmentScriptComposeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.LinearLayout p5, androidx.constraintlayout.widget.Guideline p6, androidx.recyclerview.widget.RecyclerView p7, androidx.recyclerview.widget.RecyclerView p8, com.hjq.bar.TitleBar p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.btnAddGoods = p2;
        this.btnAddScriptAi = p3;
        this.btnAddScriptManual = p4;
        this.btnScriptActions = p5;
        this.guideline = p6;
        this.rvGoods = p7;
        this.rvScripts = p8;
        this.titleBar = p9;
        this.tvLeftTitle = p10;
        this.tvRightTitle = p11;
        this.tvScriptPlaceholder = p12;
        return;
    }

    public static com.yunke.home.databinding.FragmentScriptComposeBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.home.R$id.btn_add_goods;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.btn_add_script_ai;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.btn_add_script_manual;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.btn_script_actions;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.guideline;
                        androidx.constraintlayout.widget.Guideline v8_1 = ((androidx.constraintlayout.widget.Guideline) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.rv_goods;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.rv_scripts;
                                androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.title_bar;
                                    com.hjq.bar.TitleBar v11_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_left_title;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tv_right_title;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v13_1 != null) {
                                                v0_0 = com.yunke.home.R$id.tv_script_placeholder;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v14_1 != null) {
                                                    return new com.yunke.home.databinding.FragmentScriptComposeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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

    public static com.yunke.home.databinding.FragmentScriptComposeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentScriptComposeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentScriptComposeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentScriptComposeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_script_compose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentScriptComposeBinding.bind(v2_1);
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
