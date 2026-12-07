package com.yunke.helper.ui.databinding;
public final class ItemLastMessageTextProviderBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMessage;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvEdit;
    public final android.widget.TextView tvFrom;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvMessageLast;
    public final android.widget.TextView tvPull;
    public final android.widget.TextView tvRegenerate;

    private ItemLastMessageTextProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clMessage = p2;
        this.tvEdit = p3;
        this.tvFrom = p4;
        this.tvMessage = p5;
        this.tvMessageLast = p6;
        this.tvPull = p7;
        this.tvRegenerate = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemLastMessageTextProviderBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362486;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362486));
        if (v4_1 != null) {
            v0_0 = 2131365296;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365296));
            if (v5_0 != null) {
                v0_0 = 2131365359;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365359));
                if (v6_1 != null) {
                    v0_0 = 2131365517;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365517));
                    if (v7_1 != null) {
                        v0_0 = 2131365535;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365535));
                        if (v8_1 != null) {
                            v0_0 = 2131365727;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365727));
                            if (v9_1 != null) {
                                v0_0 = 2131365759;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365759));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemLastMessageTextProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemLastMessageTextProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemLastMessageTextProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemLastMessageTextProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemLastMessageTextProviderBinding v2_1 = p2.inflate(2131559640, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemLastMessageTextProviderBinding.bind(v2_1);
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
