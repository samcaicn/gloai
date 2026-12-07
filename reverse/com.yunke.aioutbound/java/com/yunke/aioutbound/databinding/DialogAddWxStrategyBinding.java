package com.yunke.aioutbound.databinding;
public final class DialogAddWxStrategyBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout contentLayout;
    public final android.widget.ImageView ivCheckAlternate;
    public final android.widget.ImageView ivCheckRotate;
    public final android.widget.ImageView ivCheckStopAtLimit;
    public final android.widget.LinearLayout optionAlternate;
    public final android.widget.LinearLayout optionRotate;
    public final android.widget.LinearLayout optionStopAtLimit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDescAlternate;
    public final android.widget.TextView tvDescRotate;
    public final android.widget.TextView tvDescStopAtLimit;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvTitleAlternate;
    public final android.widget.TextView tvTitleRotate;
    public final android.widget.TextView tvTitleStopAtLimit;

    private DialogAddWxStrategyBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.contentLayout = p2;
        this.ivCheckAlternate = p3;
        this.ivCheckRotate = p4;
        this.ivCheckStopAtLimit = p5;
        this.optionAlternate = p6;
        this.optionRotate = p7;
        this.optionStopAtLimit = p8;
        this.tvDescAlternate = p9;
        this.tvDescRotate = p10;
        this.tvDescStopAtLimit = p11;
        this.tvTitle = p12;
        this.tvTitleAlternate = p13;
        this.tvTitleRotate = p14;
        this.tvTitleStopAtLimit = p15;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding bind(android.view.View p19)
    {
        int v1_0 = jo3.contentLayout;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p19));
        if (v5_1 != null) {
            v1_0 = jo3.ivCheckAlternate;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v1_0, p19));
            if (v6_1 != null) {
                v1_0 = jo3.ivCheckRotate;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v1_0, p19));
                if (v7_1 != null) {
                    v1_0 = jo3.ivCheckStopAtLimit;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) ww4.a(v1_0, p19));
                    if (v8_1 != null) {
                        v1_0 = jo3.optionAlternate;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p19));
                        if (v9_1 != null) {
                            v1_0 = jo3.optionRotate;
                            android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p19));
                            if (v10_1 != null) {
                                v1_0 = jo3.optionStopAtLimit;
                                android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p19));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tvDescAlternate;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvDescRotate;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvDescStopAtLimit;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvTitle;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvTitleAlternate;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tvTitleRotate;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.tvTitleStopAtLimit;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p19));
                                                            if (v18_1 != null) {
                                                                return new com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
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
        mv4.b("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding v2_1 = p2.inflate(ap3.dialog_add_wx_strategy, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogAddWxStrategyBinding.bind(v2_1);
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
