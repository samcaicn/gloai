package com.yunke.aioutbound.databinding;
public final class LayoutCustomTabBarBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCustomer;
    public final android.widget.ImageView ivDial;
    public final android.widget.ImageView ivMine;
    public final android.widget.ImageView ivScript;
    private final android.widget.LinearLayout rootView;
    public final android.widget.FrameLayout tabAi;
    public final android.widget.LinearLayout tabBarBg;
    public final android.widget.LinearLayout tabCustomer;
    public final android.widget.LinearLayout tabDial;
    public final android.widget.LinearLayout tabMine;
    public final android.widget.LinearLayout tabScript;
    public final android.widget.TextView tvAi;
    public final android.widget.TextView tvCustomer;
    public final android.widget.TextView tvDial;
    public final android.widget.TextView tvMine;
    public final android.widget.TextView tvScript;

    private LayoutCustomTabBarBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.FrameLayout p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.LinearLayout p9, android.widget.LinearLayout p10, android.widget.LinearLayout p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16)
    {
        this.rootView = p1;
        this.ivCustomer = p2;
        this.ivDial = p3;
        this.ivMine = p4;
        this.ivScript = p5;
        this.tabAi = p6;
        this.tabBarBg = p7;
        this.tabCustomer = p8;
        this.tabDial = p9;
        this.tabMine = p10;
        this.tabScript = p11;
        this.tvAi = p12;
        this.tvCustomer = p13;
        this.tvDial = p14;
        this.tvMine = p15;
        this.tvScript = p16;
        return;
    }

    public static com.yunke.aioutbound.databinding.LayoutCustomTabBarBinding bind(android.view.View p20)
    {
        int v1_0 = jo3.iv_customer;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) ww4.a(v1_0, p20));
        if (v5_1 != null) {
            v1_0 = jo3.iv_dial;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v1_0, p20));
            if (v6_1 != null) {
                v1_0 = jo3.iv_mine;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v1_0, p20));
                if (v7_1 != null) {
                    v1_0 = jo3.iv_script;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) ww4.a(v1_0, p20));
                    if (v8_1 != null) {
                        v1_0 = jo3.tab_ai;
                        android.widget.FrameLayout v9_1 = ((android.widget.FrameLayout) ww4.a(v1_0, p20));
                        if (v9_1 != null) {
                            v1_0 = jo3.tab_customer;
                            android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                            if (v11_1 != null) {
                                v1_0 = jo3.tab_dial;
                                android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                                if (v12_1 != null) {
                                    v1_0 = jo3.tab_mine;
                                    android.widget.LinearLayout v13_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                                    if (v13_1 != null) {
                                        v1_0 = jo3.tab_script;
                                        android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p20));
                                        if (v14_1 != null) {
                                            v1_0 = jo3.tv_ai;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                            if (v15_1 != null) {
                                                v1_0 = jo3.tv_customer;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                if (v16_1 != null) {
                                                    v1_0 = jo3.tv_dial;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                    if (v17_1 != null) {
                                                        v1_0 = jo3.tv_mine;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                        if (v18_1 != null) {
                                                            v1_0 = jo3.tv_script;
                                                            android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                            if (v19_1 != null) {
                                                                return new com.yunke.aioutbound.databinding.LayoutCustomTabBarBinding(((android.widget.LinearLayout) p20), v5_1, v6_1, v7_1, v8_1, v9_1, ((android.widget.LinearLayout) p20), v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1);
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
        mv4.b("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.LayoutCustomTabBarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.LayoutCustomTabBarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.LayoutCustomTabBarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.LayoutCustomTabBarBinding v2_1 = p2.inflate(ap3.layout_custom_tab_bar, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.LayoutCustomTabBarBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
